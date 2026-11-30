// default package

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class oj3 {
    public final /* synthetic */ gk3 a;

    public oj3(gk3 gk3Var) {
        this.a = gk3Var;
    }

    public final long a() {
        gk3 gk3Var = this.a;
        xi3 xi3Var = gk3Var.H3;
        if (xi3Var == null || !(xi3Var.getFragment() instanceof r3c)) {
            return 0L;
        }
        return -((r3c) gk3Var.H3.getFragment()).a;
    }

    public final void b() {
        gk3 gk3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gk3Var.getParentActivity());
        z0a z0aVar = gk3Var.D0.e0;
        boolean z = z0aVar.O;
        id idVar = alertDialog$Builder.a;
        if (z && z0aVar.O()) {
            idVar.S = xd6.M0(2131752016, null);
            z0a z0aVar2 = gk3Var.D0.e0;
            ArrayList arrayList = z0aVar2.O ? z0aVar2.w0 : z0aVar2.v0;
            final byte b = 0;
            idVar.U = xd6.G(arrayList != null ? arrayList.size() : 0, "ClearSearchAlertPartial", new Object[0]);
            alertDialog$Builder.j(xd6.M0(2131752058, null), new fd(this) { // from class: nj3
                public final /* synthetic */ oj3 b;

                {
                    this.b = this;
                }

                @Override // fd
                public final void u(id idVar2, int i) {
                    byte b2 = b;
                    oj3 oj3Var = this.b;
                    switch (b2) {
                        case 0:
                            oj3Var.a.D0.e0.E();
                            break;
                        default:
                            gk3 gk3Var2 = oj3Var.a;
                            boolean O = gk3Var2.D0.e0.O();
                            mj3 mj3Var = gk3Var2.D0;
                            if (!O) {
                                z0a z0aVar3 = mj3Var.e0;
                                z0aVar3.k0.c();
                                z0aVar3.K.clear();
                                z0aVar3.f();
                                break;
                            } else {
                                mj3Var.e0.E();
                                break;
                            }
                    }
                }
            });
        } else {
            idVar.S = xd6.M0(2131752013, null);
            idVar.U = xd6.M0(2131752018, null);
            final byte b2 = 1;
            alertDialog$Builder.j(xd6.M0(2131752056, null), new fd(this) { // from class: nj3
                public final /* synthetic */ oj3 b;

                {
                    this.b = this;
                }

                @Override // fd
                public final void u(id idVar2, int i) {
                    byte b22 = b2;
                    oj3 oj3Var = this.b;
                    switch (b22) {
                        case 0:
                            oj3Var.a.D0.e0.E();
                            break;
                        default:
                            gk3 gk3Var2 = oj3Var.a;
                            boolean O = gk3Var2.D0.e0.O();
                            mj3 mj3Var = gk3Var2.D0;
                            if (!O) {
                                z0a z0aVar3 = mj3Var.e0;
                                z0aVar3.k0.c();
                                z0aVar3.K.clear();
                                z0aVar3.f();
                                break;
                            } else {
                                mj3Var.e0.E();
                                break;
                            }
                    }
                }
            });
        }
        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
        gk3Var.showDialog(idVar);
        TextView textView = (TextView) idVar.c(-1);
        if (textView != null) {
            vsb.X(textView, xrb.q7, gk3Var.getResourceProvider());
        }
    }

    public final void c() {
        mj3 mj3Var = this.a.D0;
        if (mj3Var != null) {
            w99 w99Var = mj3Var.g0;
            int i = mj3Var.V0;
            w99Var.b(i > 0 ? i + 1 : 0);
            mj3Var.V0 = mj3Var.e0.b();
        }
    }

    public final void d(boolean z, boolean z2) {
        gk3 gk3Var = this.a;
        if (gk3Var.D0.c0.getVisibility() == 0) {
            z2 = true;
        }
        if (gk3Var.l2 && gk3Var.m2) {
            mj3 mj3Var = gk3Var.D0;
            if (mj3Var.c0 != null) {
                if (z || mj3Var.e0.b() != 0) {
                    gk3Var.D0.c0.e(true, z2);
                } else {
                    gk3Var.D0.c0.e(false, z2);
                }
            }
        }
        if (z && gk3Var.D0.e0.b() == 0) {
            mj3 mj3Var2 = gk3Var.D0;
            mj3Var2.g0.a();
            mj3Var2.b0.invalidate();
            mj3Var2.V0 = 0;
        }
    }
}
