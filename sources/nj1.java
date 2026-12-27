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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nj1 implements co9 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ KeyEvent.Callback d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ nj1(rj1 rj1Var, Context context, long j, krd krdVar, elb elbVar) {
        this.d = rj1Var;
        this.c = context;
        this.b = j;
        this.e = krdVar;
        this.f = elbVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x01cf, code lost:
    
        if (r14.user_id < 0) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0105  */
    @Override // co9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(int i, View view) {
        long j;
        String str;
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        TLObject tLObject = null;
        switch (this.a) {
            case 0:
                rj1 rj1Var = (rj1) this.d;
                Context context = this.c;
                long j2 = this.b;
                krd krdVar = (krd) this.e;
                elb elbVar = (elb) this.f;
                if (view instanceof y85) {
                    y85 y85Var = (y85) view;
                    TL_stories.Boost boost = y85Var.getBoost();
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
                                x41 x41Var = new x41(elbVar.getParentActivity(), elbVar.getResourceProvider());
                                x41Var.g(R.raw.chats_infotip, 36, 36, new String[0]);
                                x41Var.b.setText(qo6.M0(2131753258, null));
                                x41Var.b.setSingleLine(false);
                                x41Var.b.setMaxLines(2);
                                q51.g(elbVar, x41Var, 2750).j();
                            } else if (!z2 && !z) {
                                elbVar.presentFragment(ProfileActivity.m3(y85Var.getDialogId()));
                            }
                        }
                        TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode = new TLRPC.TL_payments_checkedGiftCode();
                        tL_payments_checkedGiftCode.giveaway_msg_id = boost.giveaway_msg_id;
                        tL_payments_checkedGiftCode.to_id = boost.user_id;
                        tL_payments_checkedGiftCode.from_id = kq7.w1(mfe.w0).C1(-rj1Var.M.id);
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
                        new q55(elbVar, tL_payments_checkedGiftCode, boost.used_gift_slug).show();
                    } else {
                        wib.q1(context, rj1Var.b, j2, boost, krdVar);
                    }
                }
                if (view instanceof hod) {
                    yp0.z0(elbVar, krdVar, j2, null);
                }
                if (view instanceof b95) {
                    yp0.z0(elbVar, krdVar, j2, ((b95) view).getPrepaidGiveaway());
                }
                if (((qj1) rj1Var.y.get(i)).a == 9) {
                    rj1Var.c(Boolean.valueOf(rj1Var.H == 1));
                    break;
                }
                break;
            default:
                c66 c66Var = (c66) this.d;
                long j3 = this.b;
                e eVar = (e) this.e;
                fv6 fv6Var = (fv6) this.f;
                Context context2 = this.c;
                to9 adapter = c66Var.m1.getAdapter();
                y56 y56Var = c66Var.P1;
                if (adapter == y56Var) {
                    int size = y56Var.c.size();
                    int size2 = c66Var.P1.e.e.size();
                    int size3 = c66Var.P1.e.d.size();
                    int i4 = i - 1;
                    if (i4 >= 0 && i4 < size) {
                        tLObject = (TLObject) c66Var.P1.c.get(i4);
                    } else if (i4 >= size && i4 < size3 + size) {
                        tLObject = (TLObject) c66Var.P1.e.d.get(i4 - size);
                    } else if (i4 > size + size3 && i4 <= size2 + size + size3) {
                        tLObject = (TLObject) c66Var.P1.e.e.get(((i4 - size) - size3) - 1);
                    }
                    if (c66Var.f2 != null) {
                        an.x1(c66Var.u1.O);
                    }
                } else if (i == c66Var.Q1) {
                    TLRPC.Chat O0 = kq7.w1(c66Var.a).O0(Long.valueOf(j3));
                    TLRPC.ChatFull P0 = kq7.w1(c66Var.a).P0(j3);
                    if (O0 != null) {
                        String K = yg2.K(O0, false);
                        if (!TextUtils.isEmpty(K)) {
                            str = qz6.p(kq7.w1(c66Var.a).S2, "/", K, new StringBuilder("https://"));
                            if (str == null) {
                                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", str));
                                c66Var.dismiss();
                                x51.j(eVar).j();
                            }
                        }
                    }
                    if (P0 == null || (tL_chatInviteExported = P0.exported_invite) == null) {
                        if (!c66Var.r2) {
                            c66Var.r2 = true;
                            c5d c5dVar = new c5d();
                            c5dVar.legacy_revoke_permanent = true;
                            c5dVar.peer = kq7.w1(c66Var.a).n1(-c66Var.o2);
                            ConnectionsManager.getInstance(c66Var.a).sendRequest(c5dVar, new lk5(c66Var, (byte) 3));
                        }
                        str = null;
                    } else {
                        str = tL_chatInviteExported.link;
                    }
                    if (str == null) {
                    }
                } else if (i >= c66Var.R1 && i < c66Var.S1) {
                    tLObject = ((w56) c66Var.o1).E(i);
                }
                if (tLObject != null) {
                    long j4 = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
                    if (fv6Var == null || fv6Var.h(j4) < 0) {
                        if (j4 != 0) {
                            if (c66Var.Y1.h(j4) >= 0) {
                                cp5 cp5Var = (cp5) c66Var.Y1.f(j4);
                                c66Var.Y1.l(j4);
                                c66Var.N1.b(cp5Var);
                            } else {
                                cp5 cp5Var2 = new cp5(context2, tLObject);
                                cp5Var2.setOnClickListener(c66Var.k2);
                                c66Var.Y1.k(j4, cp5Var2);
                                c66Var.N1.a(cp5Var2, true);
                            }
                        }
                        c66Var.J0(true);
                        an.a4(c66Var.m1);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ nj1(c66 c66Var, long j, e eVar, fv6 fv6Var, Context context) {
        this.d = c66Var;
        this.b = j;
        this.e = eVar;
        this.f = fv6Var;
        this.c = context;
    }
}
