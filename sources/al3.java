// default package

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class al3 {
    public final /* synthetic */ rl3 a;

    public al3(rl3 rl3Var) {
        this.a = rl3Var;
    }

    public final long a() {
        rl3 rl3Var = this.a;
        jk3 jk3Var = rl3Var.H3;
        if (jk3Var == null || !(jk3Var.getFragment() instanceof q5c)) {
            return 0L;
        }
        return -((q5c) rl3Var.H3.getFragment()).a;
    }

    public final void b() {
        rl3 rl3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rl3Var.getParentActivity());
        r2a r2aVar = rl3Var.D0.e0;
        boolean z = r2aVar.O;
        pd pdVar = alertDialog$Builder.a;
        if (z && r2aVar.O()) {
            pdVar.S = of6.M0(2131752016, null);
            r2a r2aVar2 = rl3Var.D0.e0;
            ArrayList arrayList = r2aVar2.O ? r2aVar2.w0 : r2aVar2.v0;
            final byte b = 0;
            pdVar.U = of6.G(arrayList != null ? arrayList.size() : 0, "ClearSearchAlertPartial", new Object[0]);
            alertDialog$Builder.j(of6.M0(2131752058, null), new md(this) { // from class: zk3
                public final /* synthetic */ al3 b;

                {
                    this.b = this;
                }

                @Override // md
                public final void n(pd pdVar2, int i) {
                    byte b2 = b;
                    al3 al3Var = this.b;
                    switch (b2) {
                        case 0:
                            al3Var.a.D0.e0.E();
                            break;
                        default:
                            rl3 rl3Var2 = al3Var.a;
                            boolean O = rl3Var2.D0.e0.O();
                            yk3 yk3Var = rl3Var2.D0;
                            if (!O) {
                                r2a r2aVar3 = yk3Var.e0;
                                r2aVar3.k0.c();
                                r2aVar3.K.clear();
                                r2aVar3.f();
                                break;
                            } else {
                                yk3Var.e0.E();
                                break;
                            }
                    }
                }
            });
        } else {
            pdVar.S = of6.M0(2131752013, null);
            pdVar.U = of6.M0(2131752018, null);
            final byte b2 = 1;
            alertDialog$Builder.j(of6.M0(2131752056, null), new md(this) { // from class: zk3
                public final /* synthetic */ al3 b;

                {
                    this.b = this;
                }

                @Override // md
                public final void n(pd pdVar2, int i) {
                    byte b22 = b2;
                    al3 al3Var = this.b;
                    switch (b22) {
                        case 0:
                            al3Var.a.D0.e0.E();
                            break;
                        default:
                            rl3 rl3Var2 = al3Var.a;
                            boolean O = rl3Var2.D0.e0.O();
                            yk3 yk3Var = rl3Var2.D0;
                            if (!O) {
                                r2a r2aVar3 = yk3Var.e0;
                                r2aVar3.k0.c();
                                r2aVar3.K.clear();
                                r2aVar3.f();
                                break;
                            } else {
                                yk3Var.e0.E();
                                break;
                            }
                    }
                }
            });
        }
        alertDialog$Builder.g(of6.M0(2131752562, null), null);
        rl3Var.showDialog(pdVar);
        TextView textView = (TextView) pdVar.c(-1);
        if (textView != null) {
            uub.X(textView, wtb.q7, rl3Var.getResourceProvider());
        }
    }

    public final void c() {
        yk3 yk3Var = this.a.D0;
        if (yk3Var != null) {
            pb9 pb9Var = yk3Var.g0;
            int i = yk3Var.V0;
            pb9Var.b(i > 0 ? i + 1 : 0);
            yk3Var.V0 = yk3Var.e0.b();
        }
    }

    public final void d(boolean z, boolean z2) {
        rl3 rl3Var = this.a;
        if (rl3Var.D0.c0.getVisibility() == 0) {
            z2 = true;
        }
        if (rl3Var.l2 && rl3Var.m2) {
            yk3 yk3Var = rl3Var.D0;
            if (yk3Var.c0 != null) {
                if (z || yk3Var.e0.b() != 0) {
                    rl3Var.D0.c0.e(true, z2);
                } else {
                    rl3Var.D0.c0.e(false, z2);
                }
            }
        }
        if (z && rl3Var.D0.e0.b() == 0) {
            yk3 yk3Var2 = rl3Var.D0;
            yk3Var2.g0.a();
            yk3Var2.b0.invalidate();
            yk3Var2.V0 = 0;
        }
    }
}
