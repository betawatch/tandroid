// default package

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hp3 {
    public final /* synthetic */ yp3 a;

    public hp3(yp3 yp3Var) {
        this.a = yp3Var;
    }

    public final long a() {
        yp3 yp3Var = this.a;
        qo3 qo3Var = yp3Var.K3;
        if (qo3Var == null || !(qo3Var.getFragment() instanceof h2e)) {
            return 0L;
        }
        return -((h2e) yp3Var.K3.getFragment()).a;
    }

    public final void b() {
        yp3 yp3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yp3Var.getParentActivity());
        eea eeaVar = yp3Var.G0.h0;
        boolean z = eeaVar.R;
        df dfVar = alertDialog$Builder.a;
        if (z && eeaVar.O()) {
            dfVar.V = oo6.M0(2131751982, null);
            eea eeaVar2 = yp3Var.G0.h0;
            ArrayList arrayList = eeaVar2.R ? eeaVar2.z0 : eeaVar2.y0;
            final byte b = 0;
            dfVar.X = oo6.G(arrayList != null ? arrayList.size() : 0, "ClearSearchAlertPartial", new Object[0]);
            alertDialog$Builder.j(oo6.M0(2131752024, null), new ve(this) { // from class: gp3
                public final /* synthetic */ hp3 b;

                {
                    this.b = this;
                }

                @Override // ve
                public final void o(df dfVar2, int i) {
                    byte b2 = b;
                    hp3 hp3Var = this.b;
                    switch (b2) {
                        case 0:
                            hp3Var.a.G0.h0.E();
                            break;
                        default:
                            yp3 yp3Var2 = hp3Var.a;
                            boolean O = yp3Var2.G0.h0.O();
                            fp3 fp3Var = yp3Var2.G0;
                            if (!O) {
                                eea eeaVar3 = fp3Var.h0;
                                eeaVar3.n0.c();
                                eeaVar3.N.clear();
                                eeaVar3.f();
                                break;
                            } else {
                                fp3Var.h0.E();
                                break;
                            }
                    }
                }
            });
        } else {
            dfVar.V = oo6.M0(2131751979, null);
            dfVar.X = oo6.M0(2131751984, null);
            final byte b2 = 1;
            alertDialog$Builder.j(oo6.M0(2131752022, null), new ve(this) { // from class: gp3
                public final /* synthetic */ hp3 b;

                {
                    this.b = this;
                }

                @Override // ve
                public final void o(df dfVar2, int i) {
                    byte b22 = b2;
                    hp3 hp3Var = this.b;
                    switch (b22) {
                        case 0:
                            hp3Var.a.G0.h0.E();
                            break;
                        default:
                            yp3 yp3Var2 = hp3Var.a;
                            boolean O = yp3Var2.G0.h0.O();
                            fp3 fp3Var = yp3Var2.G0;
                            if (!O) {
                                eea eeaVar3 = fp3Var.h0;
                                eeaVar3.n0.c();
                                eeaVar3.N.clear();
                                eeaVar3.f();
                                break;
                            } else {
                                fp3Var.h0.E();
                                break;
                            }
                    }
                }
            });
        }
        alertDialog$Builder.g(oo6.M0(2131752532, null), null);
        yp3Var.showDialog(dfVar);
        TextView textView = (TextView) dfVar.d(-1);
        if (textView != null) {
            hrd.X(textView, fqd.k7, yp3Var.getResourceProvider());
        }
    }

    public final void c() {
        fp3 fp3Var = this.a.G0;
        if (fp3Var != null) {
            um9 um9Var = fp3Var.j0;
            int i = fp3Var.X0;
            um9Var.b(i > 0 ? i + 1 : 0);
            fp3Var.X0 = fp3Var.h0.b();
        }
    }

    public final void d(boolean z, boolean z2) {
        yp3 yp3Var = this.a;
        if (yp3Var.G0.f0.getVisibility() == 0) {
            z2 = true;
        }
        if (yp3Var.o2 && yp3Var.p2) {
            fp3 fp3Var = yp3Var.G0;
            if (fp3Var.f0 != null) {
                if (z || fp3Var.h0.b() != 0) {
                    yp3Var.G0.f0.e(true, z2);
                } else {
                    yp3Var.G0.f0.e(false, z2);
                }
            }
        }
        if (z && yp3Var.G0.h0.b() == 0) {
            fp3 fp3Var2 = yp3Var.G0;
            fp3Var2.j0.a();
            fp3Var2.e0.invalidate();
            fp3Var2.X0 = 0;
        }
    }
}
