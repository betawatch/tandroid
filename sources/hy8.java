// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class hy8 extends ai9 {
    public final Context c;
    public final /* synthetic */ iy8 d;

    public hy8(iy8 iy8Var, Context context) {
        this.d = iy8Var;
        this.c = context;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
        return i == 0 || i == 2 || i == 4;
    }

    @Override // gi9
    public final int b() {
        return this.d.e;
    }

    @Override // gi9
    public final int d(int i) {
        iy8 iy8Var = this.d;
        if (i == iy8Var.x) {
            return 4;
        }
        if (i == iy8Var.n) {
            return 3;
        }
        if (i == iy8Var.f) {
            return 2;
        }
        return (i == iy8Var.h || i == iy8Var.w) ? 1 : 0;
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        String M0;
        iy8 iy8Var = this.d;
        boolean z = iy8Var.E;
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        if (i2 == 0) {
            xq6 xq6Var = (xq6) view;
            if (!z) {
                throw null;
            }
            long keyAt = iy8Var.getMessagesController().z0.keyAt(i - iy8Var.r);
            xq6Var.setTag(Long.valueOf(keyAt));
            if (keyAt <= 0) {
                TLRPC.Chat M02 = iy8Var.getMessagesController().M0(Long.valueOf(-keyAt));
                if (M02 != null) {
                    int i3 = M02.participants_count;
                    xq6Var.c(M02, null, i3 != 0 ? wi6.G(i3, "Members", new Object[0]) : M02.has_geo ? wi6.M0(2131748311, null) : !bf2.t0(M02) ? wi6.M0(2131748310, null) : wi6.M0(2131748307, null), i != iy8Var.s - 1);
                    return;
                }
                return;
            }
            TLRPC.User Z1 = iy8Var.getMessagesController().Z1(Long.valueOf(keyAt));
            if (Z1 != null) {
                if (Z1.bot) {
                    M0 = wi6.M0(2131753143, null).substring(0, 1).toUpperCase() + wi6.M0(2131753143, null).substring(1);
                } else {
                    String str = Z1.phone;
                    M0 = (str == null || str.length() == 0) ? wi6.M0(2131747425, null) : m0c.k(new StringBuilder("+"), Z1.phone, mh8.g());
                }
                xq6Var.c(Z1, null, M0, i != iy8Var.s - 1);
                return;
            }
            return;
        }
        if (i2 == 1) {
            wxb wxbVar = (wxb) view;
            if (i != iy8Var.h) {
                if (i == iy8Var.w) {
                    wxbVar.setFixedSize(12);
                    wxbVar.setText("");
                    return;
                }
                return;
            }
            if (z) {
                wxbVar.setFixedSize(0);
                wxbVar.setText(wi6.M0(2131753663, null));
                return;
            } else {
                wxbVar.setFixedSize(8);
                wxbVar.setText(null);
                return;
            }
        }
        if (i2 == 2) {
            uq6 uq6Var = (uq6) view;
            uq6Var.a(p0c.p6, p0c.o6);
            if (z) {
                uq6Var.b(R.drawable.msg_contact_add, 5, wi6.M0(2131753678, null), false);
                return;
            } else {
                wi6.M0(2131746462, null);
                throw null;
            }
        }
        if (i2 == 3) {
            jm5 jm5Var = (jm5) view;
            if (i == iy8Var.n) {
                if (z) {
                    jm5Var.setText(wi6.G(iy8Var.getMessagesController().A0, "BlockedUsersCount", new Object[0]));
                } else {
                    jm5Var.setText(wi6.M0(2131746434, null));
                }
            }
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                frameLayout = new wxb(context);
            } else if (i == 2) {
                frameLayout = new uq6(context, null);
            } else if (i != 4) {
                jm5 jm5Var = new jm5(this.c, p0c.F6, 21, 11, false, null);
                jm5Var.setHeight(43);
                frameLayout = jm5Var;
            } else {
                gxb gxbVar = new gxb(viewGroup.getContext());
                gxbVar.k(wi6.M0(2131747508, null), false);
                gxbVar.g(-1, p0c.j7);
                frameLayout = gxbVar;
            }
        } else {
            xq6 xq6Var = new xq6(7, 6, null, this.c, true);
            xq6Var.setDelegate(new e78(this, (byte) 19));
            frameLayout = xq6Var;
        }
        return new lh9(frameLayout);
    }
}
