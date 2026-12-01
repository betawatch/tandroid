// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ns8 extends tb9 {
    public final Context c;
    public final /* synthetic */ os8 d;

    public ns8(os8 os8Var, Context context) {
        this.d = os8Var;
        this.c = context;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
        return i == 0 || i == 2 || i == 4;
    }

    @Override // cc9
    public final int b() {
        return this.d.e;
    }

    @Override // cc9
    public final int d(int i) {
        os8 os8Var = this.d;
        if (i == os8Var.x) {
            return 4;
        }
        if (i == os8Var.n) {
            return 3;
        }
        if (i == os8Var.f) {
            return 2;
        }
        return (i == os8Var.h || i == os8Var.w) ? 1 : 0;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        String M0;
        os8 os8Var = this.d;
        boolean z = os8Var.E;
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        if (i2 == 0) {
            rm6 rm6Var = (rm6) view;
            if (!z) {
                throw null;
            }
            long keyAt = os8Var.getMessagesController().x0.keyAt(i - os8Var.r);
            rm6Var.setTag(Long.valueOf(keyAt));
            if (keyAt <= 0) {
                TLRPC.Chat M02 = os8Var.getMessagesController().M0(Long.valueOf(-keyAt));
                if (M02 != null) {
                    int i3 = M02.participants_count;
                    rm6Var.c(M02, null, i3 != 0 ? ue6.G(i3, "Members", new Object[0]) : M02.has_geo ? ue6.M0(2131748388, null) : !ae2.t0(M02) ? ue6.M0(2131748387, null) : ue6.M0(2131748384, null), i != os8Var.s - 1);
                    return;
                }
                return;
            }
            TLRPC.User X1 = os8Var.getMessagesController().X1(Long.valueOf(keyAt));
            if (X1 != null) {
                if (X1.bot) {
                    M0 = ue6.M0(2131753141, null).substring(0, 1).toUpperCase() + ue6.M0(2131753141, null).substring(1);
                } else {
                    String str = X1.phone;
                    M0 = (str == null || str.length() == 0) ? ue6.M0(2131747549, null) : psb.l(new StringBuilder("+"), X1.phone, pb8.f());
                }
                rm6Var.c(X1, null, M0, i != os8Var.s - 1);
                return;
            }
            return;
        }
        if (i2 == 1) {
            nqb nqbVar = (nqb) view;
            if (i != os8Var.h) {
                if (i == os8Var.w) {
                    nqbVar.setFixedSize(12);
                    nqbVar.setText("");
                    return;
                }
                return;
            }
            if (z) {
                nqbVar.setFixedSize(0);
                nqbVar.setText(ue6.M0(2131753662, null));
                return;
            } else {
                nqbVar.setFixedSize(8);
                nqbVar.setText(null);
                return;
            }
        }
        if (i2 == 2) {
            om6 om6Var = (om6) view;
            om6Var.a(etb.v6, etb.u6);
            if (z) {
                om6Var.b(R.drawable.msg_contact_add, 5, ue6.M0(2131753677, null), false);
                return;
            } else {
                ue6.M0(2131746587, null);
                throw null;
            }
        }
        if (i2 == 3) {
            li5 li5Var = (li5) view;
            if (i == os8Var.n) {
                if (z) {
                    li5Var.setText(ue6.G(os8Var.getMessagesController().y0, "BlockedUsersCount", new Object[0]));
                } else {
                    li5Var.setText(ue6.M0(2131746559, null));
                }
            }
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        FrameLayout nqbVar;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                nqbVar = new nqb(context);
            } else if (i == 2) {
                nqbVar = new om6(context);
            } else if (i != 4) {
                li5 li5Var = new li5(this.c, etb.L6, 21, 11, false, null);
                li5Var.setHeight(43);
                frameLayout = li5Var;
            } else {
                xpb xpbVar = new xpb(viewGroup.getContext());
                xpbVar.k(ue6.M0(2131747632, null), false);
                xpbVar.g(-1, etb.p7);
                frameLayout = xpbVar;
            }
            frameLayout = nqbVar;
        } else {
            rm6 rm6Var = new rm6(this.c, 7, 6, true, null);
            rm6Var.setDelegate(new s38(this, (byte) 16));
            frameLayout = rm6Var;
        }
        return new eb9(frameLayout);
    }
}
