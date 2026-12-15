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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bi1 implements of9 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ KeyEvent.Callback d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ bi1(fi1 fi1Var, Context context, long j, rxb rxbVar, pbb pbbVar) {
        this.d = fi1Var;
        this.c = context;
        this.b = j;
        this.e = rxbVar;
        this.f = pbbVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x01cf, code lost:
    
        if (r14.user_id < 0) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0105  */
    @Override // of9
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
                rxb rxbVar = (rxb) this.e;
                pbb pbbVar = (pbb) this.f;
                if (view instanceof o35) {
                    o35 o35Var = (o35) view;
                    TL_stories.Boost boost = o35Var.getBoost();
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
                                l31 l31Var = new l31(pbbVar.getParentActivity(), pbbVar.getResourceProvider());
                                l31Var.g(R.raw.chats_infotip, 36, 36, new String[0]);
                                l31Var.b.setText(fi6.M0(2131753290, null));
                                l31Var.b.setSingleLine(false);
                                l31Var.b.setMaxLines(2);
                                e41.g(pbbVar, l31Var, 2750).j();
                            } else if (!z2 && !z) {
                                pbbVar.presentFragment(ProfileActivity.b3(o35Var.getDialogId()));
                            }
                        }
                        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = new TLRPC.TL_payments_checkedGiftCode();
                        tL_payments_checkedGiftCode.giveaway_msg_id = boost.giveaway_msg_id;
                        tL_payments_checkedGiftCode.to_id = boost.user_id;
                        tL_payments_checkedGiftCode.from_id = ij7.s1(wkc.t0).y1(-fi1Var.J.id);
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
                        new j05(pbbVar, tL_payments_checkedGiftCode, boost.used_gift_slug).show();
                    } else {
                        g9b.j1(context, fi1Var.b, j2, boost, rxbVar);
                    }
                }
                if (view instanceof pub) {
                    mo0.y0(pbbVar, rxbVar, j2, null);
                }
                if (view instanceof r35) {
                    mo0.y0(pbbVar, rxbVar, j2, ((r35) view).getPrepaidGiveaway());
                }
                if (((ei1) fi1Var.y.get(i)).a == 9) {
                    fi1Var.c(Boolean.valueOf(fi1Var.E == 1));
                    break;
                }
                break;
            default:
                uz5 uz5Var = (uz5) this.d;
                long j3 = this.b;
                e eVar = (e) this.e;
                ro6 ro6Var = (ro6) this.f;
                Context context2 = this.c;
                fg9 adapter = uz5Var.j1.getAdapter();
                qz5 qz5Var = uz5Var.M1;
                if (adapter == qz5Var) {
                    int size = qz5Var.c.size();
                    int size2 = uz5Var.M1.e.e.size();
                    int size3 = uz5Var.M1.e.d.size();
                    int i4 = i - 1;
                    if (i4 >= 0 && i4 < size) {
                        tLObject = (TLObject) uz5Var.M1.c.get(i4);
                    } else if (i4 >= size && i4 < size3 + size) {
                        tLObject = (TLObject) uz5Var.M1.e.d.get(i4 - size);
                    } else if (i4 > size + size3 && i4 <= size2 + size + size3) {
                        tLObject = (TLObject) uz5Var.M1.e.e.get(((i4 - size) - size3) - 1);
                    }
                    if (uz5Var.c2 != null) {
                        bm.w1(uz5Var.r1.L);
                    }
                } else if (i == uz5Var.N1) {
                    TLRPC.Chat M0 = ij7.s1(uz5Var.a).M0(Long.valueOf(j3));
                    TLRPC.ChatFull N0 = ij7.s1(uz5Var.a).N0(j3);
                    if (M0 != null) {
                        String K = bf2.K(M0, false);
                        if (!TextUtils.isEmpty(K)) {
                            str = a37.o(ij7.s1(uz5Var.a).P2, "/", K, new StringBuilder("https://"));
                            if (str == null) {
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", str));
                                uz5Var.dismiss();
                                m41.j(eVar).j();
                            }
                        }
                    }
                    if (N0 == null || (tL_chatInviteExported = N0.exported_invite) == null) {
                        if (!uz5Var.o2) {
                            uz5Var.o2 = true;
                            TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
                            tL_messages_exportChatInvite.legacy_revoke_permanent = true;
                            tL_messages_exportChatInvite.peer = ij7.s1(uz5Var.a).j1(-uz5Var.l2);
                            ConnectionsManager.getInstance(uz5Var.a).sendRequest(tL_messages_exportChatInvite, new p75(uz5Var, (byte) 5));
                        }
                        str = null;
                    } else {
                        str = tL_chatInviteExported.link;
                    }
                    if (str == null) {
                    }
                } else if (i >= uz5Var.O1 && i < uz5Var.P1) {
                    tLObject = ((nz5) uz5Var.l1).E(i);
                }
                if (tLObject != null) {
                    long j4 = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
                    if (ro6Var == null || ro6Var.h(j4) < 0) {
                        if (j4 != 0) {
                            if (uz5Var.V1.h(j4) >= 0) {
                                gj5 gj5Var = (gj5) uz5Var.V1.f(j4);
                                uz5Var.V1.l(j4);
                                uz5Var.K1.b(gj5Var);
                            } else {
                                gj5 gj5Var2 = new gj5(context2, tLObject);
                                gj5Var2.setOnClickListener(uz5Var.h2);
                                uz5Var.V1.k(j4, gj5Var2);
                                uz5Var.K1.a(gj5Var2, true);
                            }
                        }
                        uz5Var.I0(true);
                        bm.Y3(uz5Var.j1);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ bi1(uz5 uz5Var, long j, e eVar, ro6 ro6Var, Context context) {
        this.d = uz5Var;
        this.b = j;
        this.e = eVar;
        this.f = ro6Var;
        this.c = context;
    }
}
