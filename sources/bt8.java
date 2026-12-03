// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class bt8 extends kc9 {
    public final Context c;
    public final /* synthetic */ ct8 d;

    public bt8(ct8 ct8Var, Context context) {
        this.d = ct8Var;
        this.c = context;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        int i = od9Var.f;
        return i == 0 || i == 2 || i == 4;
    }

    @Override // rc9
    public final int b() {
        return this.d.e;
    }

    @Override // rc9
    public final int d(int i) {
        ct8 ct8Var = this.d;
        if (i == ct8Var.x) {
            return 4;
        }
        if (i == ct8Var.n) {
            return 3;
        }
        if (i == ct8Var.f) {
            return 2;
        }
        return (i == ct8Var.h || i == ct8Var.w) ? 1 : 0;
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        String M0;
        ct8 ct8Var = this.d;
        boolean z = ct8Var.E;
        int i2 = od9Var.f;
        View view = od9Var.a;
        if (i2 == 0) {
            kn6 kn6Var = (kn6) view;
            if (!z) {
                throw null;
            }
            long keyAt = ct8Var.getMessagesController().x0.keyAt(i - ct8Var.r);
            kn6Var.setTag(Long.valueOf(keyAt));
            if (keyAt <= 0) {
                TLRPC.Chat M02 = ct8Var.getMessagesController().M0(Long.valueOf(-keyAt));
                if (M02 != null) {
                    int i3 = M02.participants_count;
                    kn6Var.c(M02, null, i3 != 0 ? of6.G(i3, "Members", new Object[0]) : M02.has_geo ? of6.M0(2131748385, null) : !ne2.t0(M02) ? of6.M0(2131748384, null) : of6.M0(2131748381, null), i != ct8Var.s - 1);
                    return;
                }
                return;
            }
            TLRPC.User X1 = ct8Var.getMessagesController().X1(Long.valueOf(keyAt));
            if (X1 != null) {
                if (X1.bot) {
                    M0 = of6.M0(2131753141, null).substring(0, 1).toUpperCase() + of6.M0(2131753141, null).substring(1);
                } else {
                    String str = X1.phone;
                    M0 = (str == null || str.length() == 0) ? of6.M0(2131747546, null) : ttb.k(new StringBuilder("+"), X1.phone, ec8.g());
                }
                kn6Var.c(X1, null, M0, i != ct8Var.s - 1);
                return;
            }
            return;
        }
        if (i2 == 1) {
            frb frbVar = (frb) view;
            if (i != ct8Var.h) {
                if (i == ct8Var.w) {
                    frbVar.setFixedSize(12);
                    frbVar.setText("");
                    return;
                }
                return;
            }
            if (z) {
                frbVar.setFixedSize(0);
                frbVar.setText(of6.M0(2131753662, null));
                return;
            } else {
                frbVar.setFixedSize(8);
                frbVar.setText(null);
                return;
            }
        }
        if (i2 == 2) {
            hn6 hn6Var = (hn6) view;
            hn6Var.a(wtb.v6, wtb.u6);
            if (z) {
                hn6Var.b(R.drawable.msg_contact_add, 5, of6.M0(2131753677, null), false);
                return;
            } else {
                of6.M0(2131746584, null);
                throw null;
            }
        }
        if (i2 == 3) {
            fj5 fj5Var = (fj5) view;
            if (i == ct8Var.n) {
                if (z) {
                    fj5Var.setText(of6.G(ct8Var.getMessagesController().y0, "BlockedUsersCount", new Object[0]));
                } else {
                    fj5Var.setText(of6.M0(2131746556, null));
                }
            }
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        FrameLayout frbVar;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                frbVar = new frb(context);
            } else if (i == 2) {
                frbVar = new hn6(context);
            } else if (i != 4) {
                fj5 fj5Var = new fj5(this.c, wtb.L6, 21, 11, false, null);
                fj5Var.setHeight(43);
                frameLayout = fj5Var;
            } else {
                pqb pqbVar = new pqb(viewGroup.getContext());
                pqbVar.k(of6.M0(2131747629, null), false);
                pqbVar.g(-1, wtb.p7);
                frameLayout = pqbVar;
            }
            frameLayout = frbVar;
        } else {
            kn6 kn6Var = new kn6(this.c, 7, 6, true, null);
            kn6Var.setDelegate(new h48(this, (byte) 16));
            frameLayout = kn6Var;
        }
        return new vb9(frameLayout);
    }
}
