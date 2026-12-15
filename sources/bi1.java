// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bi1 implements rf9 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ KeyEvent.Callback d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ bi1(fi1 fi1Var, Context context, long j, yxb yxbVar, sbb sbbVar) {
        this.d = fi1Var;
        this.c = context;
        this.b = j;
        this.e = yxbVar;
        this.f = sbbVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x01cf, code lost:
    
        if (r14.user_id < 0) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0105  */
    @Override // rf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(int i, View view) {
        long j;
        String str;
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        TLObject tLObject = null;
        switch (this.a) {
            case 0:
                fi1 fi1Var = (fi1) this.d;
                Context context = this.c;
                long j2 = this.b;
                yxb yxbVar = (yxb) this.e;
                sbb sbbVar = (sbb) this.f;
                if (view instanceof q35) {
                    q35 q35Var = (q35) view;
                    TL_stories.Boost boost = q35Var.getBoost();
                    boolean z = boost.giveaway;
                    if (!z || boost.stars <= 0) {
                        boolean z2 = boost.gift;
                        if (z2 || z) {
                            j = -1;
                            break;
                        } else {
                            j = -1;
                        }
                        if (!boost.unclaimed) {
                            if (z && boost.user_id == j) {
                                l31 l31Var = new l31(sbbVar.getParentActivity(), sbbVar.getResourceProvider());
                                l31Var.g(R.raw.chats_infotip, 36, 36, new String[0]);
                                l31Var.b.setText(hi6.M0(2131753290, null));
                                l31Var.b.setSingleLine(false);
                                l31Var.b.setMaxLines(2);
                                e41.g(sbbVar, l31Var, 2750).j();
                            } else if (!z2 && !z) {
                                sbbVar.presentFragment(ProfileActivity.b3(q35Var.getDialogId()));
                            }
                        }
                        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = new TLRPC.TL_payments_checkedGiftCode();
                        tL_payments_checkedGiftCode.giveaway_msg_id = boost.giveaway_msg_id;
                        tL_payments_checkedGiftCode.to_id = boost.user_id;
                        tL_payments_checkedGiftCode.from_id = lj7.s1(dlc.t0).y1(-fi1Var.J.id);
                        int i2 = boost.date;
                        tL_payments_checkedGiftCode.date = i2;
                        tL_payments_checkedGiftCode.via_giveaway = boost.giveaway;
                        int i3 = boost.expires - i2;
                        tL_payments_checkedGiftCode.days = i3 / 86400;
                        tL_payments_checkedGiftCode.months = (i3 / 30) / 86400;
                        if (boost.unclaimed) {
                            tL_payments_checkedGiftCode.to_id = j;
                            tL_payments_checkedGiftCode.flags = -1;
                        } else {
                            tL_payments_checkedGiftCode.boost = boost;
                        }
                        new l05(sbbVar, tL_payments_checkedGiftCode, boost.used_gift_slug).show();
                    } else {
                        j9b.j1(context, fi1Var.b, j2, boost, yxbVar);
                    }
                }
                if (view instanceof wub) {
                    mo0.y0(sbbVar, yxbVar, j2, null);
                }
                if (view instanceof t35) {
                    mo0.y0(sbbVar, yxbVar, j2, ((t35) view).getPrepaidGiveaway());
                }
                if (((ei1) fi1Var.y.get(i)).a == 9) {
                    fi1Var.c(Boolean.valueOf(fi1Var.E == 1));
                    break;
                }
                break;
            default:
                wz5 wz5Var = (wz5) this.d;
                long j3 = this.b;
                e eVar = (e) this.e;
                to6 to6Var = (to6) this.f;
                Context context2 = this.c;
                ig9 adapter = wz5Var.j1.getAdapter();
                sz5 sz5Var = wz5Var.M1;
                if (adapter == sz5Var) {
                    int size = sz5Var.c.size();
                    int size2 = wz5Var.M1.e.e.size();
                    int size3 = wz5Var.M1.e.d.size();
                    int i4 = i - 1;
                    if (i4 >= 0 && i4 < size) {
                        tLObject = (TLObject) wz5Var.M1.c.get(i4);
                    } else if (i4 >= size && i4 < size3 + size) {
                        tLObject = (TLObject) wz5Var.M1.e.d.get(i4 - size);
                    } else if (i4 > size + size3 && i4 <= size2 + size + size3) {
                        tLObject = (TLObject) wz5Var.M1.e.e.get(((i4 - size) - size3) - 1);
                    }
                    if (wz5Var.c2 != null) {
                        bm.w1(wz5Var.r1.L);
                    }
                } else if (i == wz5Var.N1) {
                    TLRPC.Chat M0 = lj7.s1(wz5Var.a).M0(Long.valueOf(j3));
                    TLRPC.ChatFull N0 = lj7.s1(wz5Var.a).N0(j3);
                    if (M0 != null) {
                        String K = bf2.K(M0, false);
                        if (!TextUtils.isEmpty(K)) {
                            str = d37.o(lj7.s1(wz5Var.a).P2, "/", K, new StringBuilder("https://"));
                            if (str == null) {
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", str));
                                wz5Var.dismiss();
                                m41.j(eVar).j();
                            }
                        }
                    }
                    if (N0 == null || (tL_chatInviteExported = N0.exported_invite) == null) {
                        if (!wz5Var.o2) {
                            wz5Var.o2 = true;
                            TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
                            tL_messages_exportChatInvite.legacy_revoke_permanent = true;
                            tL_messages_exportChatInvite.peer = lj7.s1(wz5Var.a).j1(-wz5Var.l2);
                            ConnectionsManager.getInstance(wz5Var.a).sendRequest(tL_messages_exportChatInvite, new r75(wz5Var, (byte) 5));
                        }
                        str = null;
                    } else {
                        str = tL_chatInviteExported.link;
                    }
                    if (str == null) {
                    }
                } else if (i >= wz5Var.O1 && i < wz5Var.P1) {
                    tLObject = ((pz5) wz5Var.l1).E(i);
                }
                if (tLObject != null) {
                    long j4 = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
                    if (to6Var == null || to6Var.h(j4) < 0) {
                        if (j4 != 0) {
                            if (wz5Var.V1.h(j4) >= 0) {
                                ij5 ij5Var = (ij5) wz5Var.V1.f(j4);
                                wz5Var.V1.l(j4);
                                wz5Var.K1.b(ij5Var);
                            } else {
                                ij5 ij5Var2 = new ij5(context2, tLObject);
                                ij5Var2.setOnClickListener(wz5Var.h2);
                                wz5Var.V1.k(j4, ij5Var2);
                                wz5Var.K1.a(ij5Var2, true);
                            }
                        }
                        wz5Var.I0(true);
                        bm.Y3(wz5Var.j1);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ bi1(wz5 wz5Var, long j, e eVar, to6 to6Var, Context context) {
        this.d = wz5Var;
        this.b = j;
        this.e = eVar;
        this.f = to6Var;
        this.c = context;
    }
}
