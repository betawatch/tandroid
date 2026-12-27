// default package

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ip3 {
    public final /* synthetic */ zp3 a;

    public ip3(zp3 zp3Var) {
        this.a = zp3Var;
    }

    public final long a() {
        zp3 zp3Var = this.a;
        ro3 ro3Var = zp3Var.K3;
        if (ro3Var == null || !(ro3Var.getFragment() instanceof u3e)) {
            return 0L;
        }
        return -((u3e) zp3Var.K3.getFragment()).a;
    }

    public final void b() {
        zp3 zp3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zp3Var.getParentActivity());
        dfa dfaVar = zp3Var.G0.h0;
        boolean z = dfaVar.R;
        df dfVar = alertDialog$Builder.a;
        if (z && dfaVar.O()) {
            dfVar.V = qo6.M0(2131751982, null);
            dfa dfaVar2 = zp3Var.G0.h0;
            ArrayList arrayList = dfaVar2.R ? dfaVar2.z0 : dfaVar2.y0;
            final byte b = 0;
            dfVar.X = qo6.G(arrayList != null ? arrayList.size() : 0, "ClearSearchAlertPartial", new Object[0]);
            alertDialog$Builder.j(qo6.M0(2131752024, null), new ve(this) { // from class: hp3
                public final /* synthetic */ ip3 b;

                {
                    this.b = this;
                }

                @Override // ve
                public final void o(df dfVar2, int i) {
                    byte b2 = b;
                    ip3 ip3Var = this.b;
                    switch (b2) {
                        case 0:
                            ip3Var.a.G0.h0.E();
                            break;
                        default:
                            zp3 zp3Var2 = ip3Var.a;
                            boolean O = zp3Var2.G0.h0.O();
                            gp3 gp3Var = zp3Var2.G0;
                            if (!O) {
                                dfa dfaVar3 = gp3Var.h0;
                                dfaVar3.n0.c();
                                dfaVar3.N.clear();
                                dfaVar3.f();
                                break;
                            } else {
                                gp3Var.h0.E();
                                break;
                            }
                    }
                }
            });
        } else {
            dfVar.V = qo6.M0(2131751979, null);
            dfVar.X = qo6.M0(2131751984, null);
            final byte b2 = 1;
            alertDialog$Builder.j(qo6.M0(2131752022, null), new ve(this) { // from class: hp3
                public final /* synthetic */ ip3 b;

                {
                    this.b = this;
                }

                @Override // ve
                public final void o(df dfVar2, int i) {
                    byte b22 = b2;
                    ip3 ip3Var = this.b;
                    switch (b22) {
                        case 0:
                            ip3Var.a.G0.h0.E();
                            break;
                        default:
                            zp3 zp3Var2 = ip3Var.a;
                            boolean O = zp3Var2.G0.h0.O();
                            gp3 gp3Var = zp3Var2.G0;
                            if (!O) {
                                dfa dfaVar3 = gp3Var.h0;
                                dfaVar3.n0.c();
                                dfaVar3.N.clear();
                                dfaVar3.f();
                                break;
                            } else {
                                gp3Var.h0.E();
                                break;
                            }
                    }
                }
            });
        }
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        zp3Var.showDialog(dfVar);
        TextView textView = (TextView) dfVar.d(-1);
        if (textView != null) {
            qsd.X(textView, ord.k7, zp3Var.getResourceProvider());
        }
    }

    public final void c() {
        gp3 gp3Var = this.a.G0;
        if (gp3Var != null) {
            tn9 tn9Var = gp3Var.j0;
            int i = gp3Var.X0;
            tn9Var.b(i > 0 ? i + 1 : 0);
            gp3Var.X0 = gp3Var.h0.b();
        }
    }

    public final void d(boolean z, boolean z2) {
        zp3 zp3Var = this.a;
        if (zp3Var.G0.f0.getVisibility() == 0) {
            z2 = true;
        }
        if (zp3Var.o2 && zp3Var.p2) {
            gp3 gp3Var = zp3Var.G0;
            if (gp3Var.f0 != null) {
                if (z || gp3Var.h0.b() != 0) {
                    zp3Var.G0.f0.e(true, z2);
                } else {
                    zp3Var.G0.f0.e(false, z2);
                }
            }
        }
        if (z && zp3Var.G0.h0.b() == 0) {
            gp3 gp3Var2 = zp3Var.G0;
            gp3Var2.j0.a();
            gp3Var2.e0.invalidate();
            gp3Var2.X0 = 0;
        }
    }
}
