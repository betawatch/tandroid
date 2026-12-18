// default package

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ko3 {
    public final /* synthetic */ bp3 a;

    public ko3(bp3 bp3Var) {
        this.a = bp3Var;
    }

    public final long a() {
        bp3 bp3Var = this.a;
        tn3 tn3Var = bp3Var.K3;
        if (tn3Var == null || !(tn3Var.getFragment() instanceof lic)) {
            return 0L;
        }
        return -((lic) bp3Var.K3.getFragment()).a;
    }

    public final void b() {
        bp3 bp3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bp3Var.getParentActivity());
        wda wdaVar = bp3Var.G0.h0;
        boolean z = wdaVar.R;
        ee eeVar = alertDialog$Builder.a;
        if (z && wdaVar.O()) {
            eeVar.V = on6.M0(2131752018, null);
            wda wdaVar2 = bp3Var.G0.h0;
            ArrayList arrayList = wdaVar2.R ? wdaVar2.z0 : wdaVar2.y0;
            final byte b = 0;
            eeVar.X = on6.G(arrayList != null ? arrayList.size() : 0, "ClearSearchAlertPartial", new Object[0]);
            alertDialog$Builder.j(on6.M0(2131752060, null), new wd(this) { // from class: jo3
                public final /* synthetic */ ko3 b;

                {
                    this.b = this;
                }

                @Override // wd
                public final void p(ee eeVar2, int i) {
                    byte b2 = b;
                    ko3 ko3Var = this.b;
                    switch (b2) {
                        case 0:
                            ko3Var.a.G0.h0.E();
                            break;
                        default:
                            bp3 bp3Var2 = ko3Var.a;
                            boolean O = bp3Var2.G0.h0.O();
                            io3 io3Var = bp3Var2.G0;
                            if (!O) {
                                wda wdaVar3 = io3Var.h0;
                                wdaVar3.n0.c();
                                wdaVar3.N.clear();
                                wdaVar3.f();
                                break;
                            } else {
                                io3Var.h0.E();
                                break;
                            }
                    }
                }
            });
        } else {
            eeVar.V = on6.M0(2131752015, null);
            eeVar.X = on6.M0(2131752020, null);
            final byte b2 = 1;
            alertDialog$Builder.j(on6.M0(2131752058, null), new wd(this) { // from class: jo3
                public final /* synthetic */ ko3 b;

                {
                    this.b = this;
                }

                @Override // wd
                public final void p(ee eeVar2, int i) {
                    byte b22 = b2;
                    ko3 ko3Var = this.b;
                    switch (b22) {
                        case 0:
                            ko3Var.a.G0.h0.E();
                            break;
                        default:
                            bp3 bp3Var2 = ko3Var.a;
                            boolean O = bp3Var2.G0.h0.O();
                            io3 io3Var = bp3Var2.G0;
                            if (!O) {
                                wda wdaVar3 = io3Var.h0;
                                wdaVar3.n0.c();
                                wdaVar3.N.clear();
                                wdaVar3.f();
                                break;
                            } else {
                                io3Var.h0.E();
                                break;
                            }
                    }
                }
            });
        }
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        bp3Var.showDialog(eeVar);
        TextView textView = (TextView) eeVar.d(-1);
        if (textView != null) {
            m7c.X(textView, j6c.k7, bp3Var.getResourceProvider());
        }
    }

    public final void c() {
        io3 io3Var = this.a.G0;
        if (io3Var != null) {
            fm9 fm9Var = io3Var.j0;
            int i = io3Var.X0;
            fm9Var.b(i > 0 ? i + 1 : 0);
            io3Var.X0 = io3Var.h0.b();
        }
    }

    public final void d(boolean z, boolean z2) {
        bp3 bp3Var = this.a;
        if (bp3Var.G0.f0.getVisibility() == 0) {
            z2 = true;
        }
        if (bp3Var.o2 && bp3Var.p2) {
            io3 io3Var = bp3Var.G0;
            if (io3Var.f0 != null) {
                if (z || io3Var.h0.b() != 0) {
                    bp3Var.G0.f0.e(true, z2);
                } else {
                    bp3Var.G0.f0.e(false, z2);
                }
            }
        }
        if (z && bp3Var.G0.h0.b() == 0) {
            io3 io3Var2 = bp3Var.G0;
            io3Var2.j0.a();
            io3Var2.e0.invalidate();
            io3Var2.X0 = 0;
        }
    }
}
