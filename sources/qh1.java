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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qh1 implements hd9 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ KeyEvent.Callback d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ qh1(uh1 uh1Var, Context context, long j, hvb hvbVar, c9b c9bVar) {
        this.d = uh1Var;
        this.c = context;
        this.b = j;
        this.e = hvbVar;
        this.f = c9bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x01cf, code lost:
    
        if (r14.user_id < 0) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0105  */
    @Override // hd9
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
                hvb hvbVar = (hvb) this.e;
                c9b c9bVar = (c9b) this.f;
                if (view instanceof r15) {
                    r15 r15Var = (r15) view;
                    TL_stories.Boost boost = r15Var.getBoost();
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
                                b31 b31Var = new b31(c9bVar.getParentActivity(), c9bVar.getResourceProvider());
                                b31Var.g(R.raw.chats_infotip, 36, 36, new String[0]);
                                b31Var.b.setText(ag6.M0(2131753288, null));
                                b31Var.b.setSingleLine(false);
                                b31Var.b.setMaxLines(2);
                                u31.g(c9bVar, b31Var, 2750).j();
                            } else if (!z2 && !z) {
                                c9bVar.presentFragment(ProfileActivity.Q2(r15Var.getDialogId()));
                            }
                        }
                        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = new TLRPC.TL_payments_checkedGiftCode();
                        tL_payments_checkedGiftCode.giveaway_msg_id = boost.giveaway_msg_id;
                        tL_payments_checkedGiftCode.to_id = boost.user_id;
                        tL_payments_checkedGiftCode.from_id = kh7.s1(nic.t0).y1(-uh1Var.J.id);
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
                        new lz4(c9bVar, tL_payments_checkedGiftCode, boost.used_gift_slug).show();
                    } else {
                        t6b.i1(context, uh1Var.b, j2, boost, hvbVar);
                    }
                }
                if (view instanceof dsb) {
                    bo0.y0(c9bVar, hvbVar, j2, null);
                }
                if (view instanceof u15) {
                    bo0.y0(c9bVar, hvbVar, j2, ((u15) view).getPrepaidGiveaway());
                }
                if (((th1) uh1Var.y.get(i)).a == 9) {
                    uh1Var.c(Boolean.valueOf(uh1Var.E == 1));
                    break;
                }
                break;
            default:
                qx5 qx5Var = (qx5) this.d;
                long j3 = this.b;
                e eVar = (e) this.e;
                lm6 lm6Var = (lm6) this.f;
                Context context2 = this.c;
                yd9 adapter = qx5Var.j1.getAdapter();
                mx5 mx5Var = qx5Var.M1;
                if (adapter == mx5Var) {
                    int size = mx5Var.c.size();
                    int size2 = qx5Var.M1.e.e.size();
                    int size3 = qx5Var.M1.e.d.size();
                    int i4 = i - 1;
                    if (i4 >= 0 && i4 < size) {
                        tLObject = (TLObject) qx5Var.M1.c.get(i4);
                    } else if (i4 >= size && i4 < size3 + size) {
                        tLObject = (TLObject) qx5Var.M1.e.d.get(i4 - size);
                    } else if (i4 > size + size3 && i4 <= size2 + size + size3) {
                        tLObject = (TLObject) qx5Var.M1.e.e.get(((i4 - size) - size3) - 1);
                    }
                    if (qx5Var.c2 != null) {
                        pl.v1(qx5Var.r1.L);
                    }
                } else if (i == qx5Var.N1) {
                    TLRPC.Chat M0 = kh7.s1(qx5Var.a).M0(Long.valueOf(j3));
                    TLRPC.ChatFull N0 = kh7.s1(qx5Var.a).N0(j3);
                    if (M0 != null) {
                        String K = ne2.K(M0, false);
                        if (!TextUtils.isEmpty(K)) {
                            str = wx6.p(kh7.s1(qx5Var.a).P2, "/", K, new StringBuilder("https://"));
                            if (str == null) {
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", str));
                                qx5Var.dismiss();
                                c41.j(eVar).j();
                            }
                        }
                    }
                    if (N0 == null || (tL_chatInviteExported = N0.exported_invite) == null) {
                        if (!qx5Var.o2) {
                            qx5Var.o2 = true;
                            TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
                            tL_messages_exportChatInvite.legacy_revoke_permanent = true;
                            tL_messages_exportChatInvite.peer = kh7.s1(qx5Var.a).j1(-qx5Var.l2);
                            ConnectionsManager.getInstance(qx5Var.a).sendRequest(tL_messages_exportChatInvite, new p55(qx5Var, (byte) 5));
                        }
                        str = null;
                    } else {
                        str = tL_chatInviteExported.link;
                    }
                    if (str == null) {
                    }
                } else if (i >= qx5Var.O1 && i < qx5Var.P1) {
                    tLObject = ((kx5) qx5Var.l1).E(i);
                }
                if (tLObject != null) {
                    long j4 = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
                    if (lm6Var == null || lm6Var.h(j4) < 0) {
                        if (j4 != 0) {
                            if (qx5Var.V1.h(j4) >= 0) {
                                ch5 ch5Var = (ch5) qx5Var.V1.f(j4);
                                qx5Var.V1.l(j4);
                                qx5Var.K1.b(ch5Var);
                            } else {
                                ch5 ch5Var2 = new ch5(context2, tLObject);
                                ch5Var2.setOnClickListener(qx5Var.h2);
                                qx5Var.V1.k(j4, ch5Var2);
                                qx5Var.K1.a(ch5Var2, true);
                            }
                        }
                        qx5Var.I0(true);
                        pl.X3(qx5Var.j1);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ qh1(qx5 qx5Var, long j, e eVar, lm6 lm6Var, Context context) {
        this.d = qx5Var;
        this.b = j;
        this.e = eVar;
        this.f = lm6Var;
        this.c = context;
    }
}
