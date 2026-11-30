// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ir8 extends qa9 {
    public final Context c;
    public final /* synthetic */ jr8 d;

    public ir8(jr8 jr8Var, Context context) {
        this.d = jr8Var;
        this.c = context;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
        return i == 0 || i == 2 || i == 4;
    }

    @Override // xa9
    public final int b() {
        return this.d.e;
    }

    @Override // xa9
    public final int d(int i) {
        jr8 jr8Var = this.d;
        if (i == jr8Var.x) {
            return 4;
        }
        if (i == jr8Var.n) {
            return 3;
        }
        if (i == jr8Var.f) {
            return 2;
        }
        return (i == jr8Var.h || i == jr8Var.w) ? 1 : 0;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        String M0;
        jr8 jr8Var = this.d;
        boolean z = jr8Var.E;
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        if (i2 == 0) {
            ul6 ul6Var = (ul6) view;
            if (!z) {
                throw null;
            }
            long keyAt = jr8Var.getMessagesController().x0.keyAt(i - jr8Var.r);
            ul6Var.setTag(Long.valueOf(keyAt));
            if (keyAt <= 0) {
                TLRPC.Chat M02 = jr8Var.getMessagesController().M0(Long.valueOf(-keyAt));
                if (M02 != null) {
                    int i3 = M02.participants_count;
                    ul6Var.c(M02, null, i3 != 0 ? xd6.G(i3, "Members", new Object[0]) : M02.has_geo ? xd6.M0(2131748388, null) : !gd2.t0(M02) ? xd6.M0(2131748387, null) : xd6.M0(2131748384, null), i != jr8Var.s - 1);
                    return;
                }
                return;
            }
            TLRPC.User X1 = jr8Var.getMessagesController().X1(Long.valueOf(keyAt));
            if (X1 != null) {
                if (X1.bot) {
                    M0 = xd6.M0(2131753141, null).substring(0, 1).toUpperCase() + xd6.M0(2131753141, null).substring(1);
                } else {
                    String str = X1.phone;
                    M0 = (str == null || str.length() == 0) ? xd6.M0(2131747551, null) : irb.l(new StringBuilder("+"), X1.phone, ka8.f());
                }
                ul6Var.c(X1, null, M0, i != jr8Var.s - 1);
                return;
            }
            return;
        }
        if (i2 == 1) {
            fpb fpbVar = (fpb) view;
            if (i != jr8Var.h) {
                if (i == jr8Var.w) {
                    fpbVar.setFixedSize(12);
                    fpbVar.setText("");
                    return;
                }
                return;
            }
            if (z) {
                fpbVar.setFixedSize(0);
                fpbVar.setText(xd6.M0(2131753662, null));
                return;
            } else {
                fpbVar.setFixedSize(8);
                fpbVar.setText(null);
                return;
            }
        }
        if (i2 == 2) {
            rl6 rl6Var = (rl6) view;
            rl6Var.a(xrb.v6, xrb.u6);
            if (z) {
                rl6Var.b(R.drawable.msg_contact_add, 5, xd6.M0(2131753677, null), false);
                return;
            } else {
                xd6.M0(2131746589, null);
                throw null;
            }
        }
        if (i2 == 3) {
            oh5 oh5Var = (oh5) view;
            if (i == jr8Var.n) {
                if (z) {
                    oh5Var.setText(xd6.G(jr8Var.getMessagesController().y0, "BlockedUsersCount", new Object[0]));
                } else {
                    oh5Var.setText(xd6.M0(2131746561, null));
                }
            }
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        FrameLayout fpbVar;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                fpbVar = new fpb(context);
            } else if (i == 2) {
                fpbVar = new rl6(context);
            } else if (i != 4) {
                oh5 oh5Var = new oh5(this.c, xrb.L6, 21, 11, false, null);
                oh5Var.setHeight(43);
                frameLayout = oh5Var;
            } else {
                pob pobVar = new pob(viewGroup.getContext());
                pobVar.k(xd6.M0(2131747634, null), false);
                pobVar.g(-1, xrb.p7);
                frameLayout = pobVar;
            }
            frameLayout = fpbVar;
        } else {
            ul6 ul6Var = new ul6(this.c, 7, 6, true, null);
            ul6Var.setDelegate(new o28(this, (byte) 16));
            frameLayout = ul6Var;
        }
        return new ba9(frameLayout);
    }
}
