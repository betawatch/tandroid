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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qh1 implements zb9 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ KeyEvent.Callback d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ qh1(uh1 uh1Var, Context context, long j, rtb rtbVar, o7b o7bVar) {
        this.d = uh1Var;
        this.c = context;
        this.b = j;
        this.e = rtbVar;
        this.f = o7bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x01cf, code lost:
    
        if (r14.user_id < 0) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0105  */
    @Override // zb9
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
                uh1 uh1Var = (uh1) this.d;
                Context context = this.c;
                long j2 = this.b;
                rtb rtbVar = (rtb) this.e;
                o7b o7bVar = (o7b) this.f;
                if (view instanceof h15) {
                    h15 h15Var = (h15) view;
                    TL_stories.Boost boost = h15Var.getBoost();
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
                                a31 a31Var = new a31(o7bVar.getParentActivity(), o7bVar.getResourceProvider());
                                a31Var.g(R.raw.chats_infotip, 36, 36, new String[0]);
                                a31Var.b.setText(of6.M0(2131753288, null));
                                a31Var.b.setSingleLine(false);
                                a31Var.b.setMaxLines(2);
                                t31.g(o7bVar, a31Var, 2750).j();
                            } else if (!z2 && !z) {
                                o7bVar.presentFragment(ProfileActivity.Q2(h15Var.getDialogId()));
                            }
                        }
                        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = new TLRPC.TL_payments_checkedGiftCode();
                        tL_payments_checkedGiftCode.giveaway_msg_id = boost.giveaway_msg_id;
                        tL_payments_checkedGiftCode.to_id = boost.user_id;
                        tL_payments_checkedGiftCode.from_id = yg7.s1(xgc.t0).y1(-uh1Var.J.id);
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
                        new bz4(o7bVar, tL_payments_checkedGiftCode, boost.used_gift_slug).show();
                    } else {
                        e5b.i1(context, uh1Var.b, j2, boost, rtbVar);
                    }
                }
                if (view instanceof pqb) {
                    ao0.y0(o7bVar, rtbVar, j2, null);
                }
                if (view instanceof k15) {
                    ao0.y0(o7bVar, rtbVar, j2, ((k15) view).getPrepaidGiveaway());
                }
                if (((th1) uh1Var.y.get(i)).a == 9) {
                    uh1Var.c(Boolean.valueOf(uh1Var.E == 1));
                    break;
                }
                break;
            default:
                gx5 gx5Var = (gx5) this.d;
                long j3 = this.b;
                e eVar = (e) this.e;
                zl6 zl6Var = (zl6) this.f;
                Context context2 = this.c;
                rc9 adapter = gx5Var.j1.getAdapter();
                cx5 cx5Var = gx5Var.M1;
                if (adapter == cx5Var) {
                    int size = cx5Var.c.size();
                    int size2 = gx5Var.M1.e.e.size();
                    int size3 = gx5Var.M1.e.d.size();
                    int i4 = i - 1;
                    if (i4 >= 0 && i4 < size) {
                        tLObject = (TLObject) gx5Var.M1.c.get(i4);
                    } else if (i4 >= size && i4 < size3 + size) {
                        tLObject = (TLObject) gx5Var.M1.e.d.get(i4 - size);
                    } else if (i4 > size + size3 && i4 <= size2 + size + size3) {
                        tLObject = (TLObject) gx5Var.M1.e.e.get(((i4 - size) - size3) - 1);
                    }
                    if (gx5Var.c2 != null) {
                        ol.u1(gx5Var.r1.L);
                    }
                } else if (i == gx5Var.N1) {
                    TLRPC.Chat M0 = yg7.s1(gx5Var.a).M0(Long.valueOf(j3));
                    TLRPC.ChatFull N0 = yg7.s1(gx5Var.a).N0(j3);
                    if (M0 != null) {
                        String K = ne2.K(M0, false);
                        if (!TextUtils.isEmpty(K)) {
                            str = my6.o(yg7.s1(gx5Var.a).N2, "/", K, new StringBuilder("https://"));
                            if (str == null) {
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", str));
                                gx5Var.dismiss();
                                b41.j(eVar).j();
                            }
                        }
                    }
                    if (N0 == null || (tL_chatInviteExported = N0.exported_invite) == null) {
                        if (!gx5Var.o2) {
                            gx5Var.o2 = true;
                            TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
                            tL_messages_exportChatInvite.legacy_revoke_permanent = true;
                            tL_messages_exportChatInvite.peer = yg7.s1(gx5Var.a).j1(-gx5Var.l2);
                            ConnectionsManager.getInstance(gx5Var.a).sendRequest(tL_messages_exportChatInvite, new f55(gx5Var, (byte) 5));
                        }
                        str = null;
                    } else {
                        str = tL_chatInviteExported.link;
                    }
                    if (str == null) {
                    }
                } else if (i >= gx5Var.O1 && i < gx5Var.P1) {
                    tLObject = ((ax5) gx5Var.l1).E(i);
                }
                if (tLObject != null) {
                    long j4 = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
                    if (zl6Var == null || zl6Var.h(j4) < 0) {
                        if (j4 != 0) {
                            if (gx5Var.V1.h(j4) >= 0) {
                                tg5 tg5Var = (tg5) gx5Var.V1.f(j4);
                                gx5Var.V1.l(j4);
                                gx5Var.K1.b(tg5Var);
                            } else {
                                tg5 tg5Var2 = new tg5(context2, tLObject);
                                tg5Var2.setOnClickListener(gx5Var.h2);
                                gx5Var.V1.k(j4, tg5Var2);
                                gx5Var.K1.a(tg5Var2, true);
                            }
                        }
                        gx5Var.I0(true);
                        ol.W3(gx5Var.j1);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ qh1(gx5 gx5Var, long j, e eVar, zl6 zl6Var, Context context) {
        this.d = gx5Var;
        this.b = j;
        this.e = eVar;
        this.f = zl6Var;
        this.c = context;
    }
}
