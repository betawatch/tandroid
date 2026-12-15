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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bi1 implements uf9 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ KeyEvent.Callback d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ bi1(fi1 fi1Var, Context context, long j, cyb cybVar, vbb vbbVar) {
        this.d = fi1Var;
        this.c = context;
        this.b = j;
        this.e = cybVar;
        this.f = vbbVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x01cf, code lost:
    
        if (r14.user_id < 0) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0105  */
    @Override // uf9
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
                cyb cybVar = (cyb) this.e;
                vbb vbbVar = (vbb) this.f;
                if (view instanceof t35) {
                    t35 t35Var = (t35) view;
                    TL_stories.Boost boost = t35Var.getBoost();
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
                                l31 l31Var = new l31(vbbVar.getParentActivity(), vbbVar.getResourceProvider());
                                l31Var.g(R.raw.chats_infotip, 36, 36, new String[0]);
                                l31Var.b.setText(ki6.M0(2131753290, null));
                                l31Var.b.setSingleLine(false);
                                l31Var.b.setMaxLines(2);
                                e41.g(vbbVar, l31Var, 2750).j();
                            } else if (!z2 && !z) {
                                vbbVar.presentFragment(ProfileActivity.b3(t35Var.getDialogId()));
                            }
                        }
                        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = new TLRPC.TL_payments_checkedGiftCode();
                        tL_payments_checkedGiftCode.giveaway_msg_id = boost.giveaway_msg_id;
                        tL_payments_checkedGiftCode.to_id = boost.user_id;
                        tL_payments_checkedGiftCode.from_id = oj7.s1(ilc.t0).y1(-fi1Var.J.id);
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
                        new o05(vbbVar, tL_payments_checkedGiftCode, boost.used_gift_slug).show();
                    } else {
                        m9b.j1(context, fi1Var.b, j2, boost, cybVar);
                    }
                }
                if (view instanceof avb) {
                    mo0.y0(vbbVar, cybVar, j2, null);
                }
                if (view instanceof w35) {
                    mo0.y0(vbbVar, cybVar, j2, ((w35) view).getPrepaidGiveaway());
                }
                if (((ei1) fi1Var.y.get(i)).a == 9) {
                    fi1Var.c(Boolean.valueOf(fi1Var.E == 1));
                    break;
                }
                break;
            default:
                zz5 zz5Var = (zz5) this.d;
                long j3 = this.b;
                e eVar = (e) this.e;
                wo6 wo6Var = (wo6) this.f;
                Context context2 = this.c;
                lg9 adapter = zz5Var.j1.getAdapter();
                vz5 vz5Var = zz5Var.M1;
                if (adapter == vz5Var) {
                    int size = vz5Var.c.size();
                    int size2 = zz5Var.M1.e.e.size();
                    int size3 = zz5Var.M1.e.d.size();
                    int i4 = i - 1;
                    if (i4 >= 0 && i4 < size) {
                        tLObject = (TLObject) zz5Var.M1.c.get(i4);
                    } else if (i4 >= size && i4 < size3 + size) {
                        tLObject = (TLObject) zz5Var.M1.e.d.get(i4 - size);
                    } else if (i4 > size + size3 && i4 <= size2 + size + size3) {
                        tLObject = (TLObject) zz5Var.M1.e.e.get(((i4 - size) - size3) - 1);
                    }
                    if (zz5Var.c2 != null) {
                        bm.w1(zz5Var.r1.L);
                    }
                } else if (i == zz5Var.N1) {
                    TLRPC.Chat M0 = oj7.s1(zz5Var.a).M0(Long.valueOf(j3));
                    TLRPC.ChatFull N0 = oj7.s1(zz5Var.a).N0(j3);
                    if (M0 != null) {
                        String K = bf2.K(M0, false);
                        if (!TextUtils.isEmpty(K)) {
                            str = g37.o(oj7.s1(zz5Var.a).P2, "/", K, new StringBuilder("https://"));
                            if (str == null) {
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", str));
                                zz5Var.dismiss();
                                m41.j(eVar).j();
                            }
                        }
                    }
                    if (N0 == null || (tL_chatInviteExported = N0.exported_invite) == null) {
                        if (!zz5Var.o2) {
                            zz5Var.o2 = true;
                            TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
                            tL_messages_exportChatInvite.legacy_revoke_permanent = true;
                            tL_messages_exportChatInvite.peer = oj7.s1(zz5Var.a).j1(-zz5Var.l2);
                            ConnectionsManager.getInstance(zz5Var.a).sendRequest(tL_messages_exportChatInvite, new u75(zz5Var, (byte) 5));
                        }
                        str = null;
                    } else {
                        str = tL_chatInviteExported.link;
                    }
                    if (str == null) {
                    }
                } else if (i >= zz5Var.O1 && i < zz5Var.P1) {
                    tLObject = ((sz5) zz5Var.l1).E(i);
                }
                if (tLObject != null) {
                    long j4 = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
                    if (wo6Var == null || wo6Var.h(j4) < 0) {
                        if (j4 != 0) {
                            if (zz5Var.V1.h(j4) >= 0) {
                                lj5 lj5Var = (lj5) zz5Var.V1.f(j4);
                                zz5Var.V1.l(j4);
                                zz5Var.K1.b(lj5Var);
                            } else {
                                lj5 lj5Var2 = new lj5(context2, tLObject);
                                lj5Var2.setOnClickListener(zz5Var.h2);
                                zz5Var.V1.k(j4, lj5Var2);
                                zz5Var.K1.a(lj5Var2, true);
                            }
                        }
                        zz5Var.I0(true);
                        bm.Y3(zz5Var.j1);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ bi1(zz5 zz5Var, long j, e eVar, wo6 wo6Var, Context context) {
        this.d = zz5Var;
        this.b = j;
        this.e = eVar;
        this.f = wo6Var;
        this.c = context;
    }
}
