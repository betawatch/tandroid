// default package

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class jl3 {
    public final /* synthetic */ am3 a;

    public jl3(am3 am3Var) {
        this.a = am3Var;
    }

    public final long a() {
        am3 am3Var = this.a;
        sk3 sk3Var = am3Var.H3;
        if (sk3Var == null || !(sk3Var.getFragment() instanceof z7c)) {
            return 0L;
        }
        return -((z7c) am3Var.H3.getFragment()).a;
    }

    public final void b() {
        am3 am3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(am3Var.getParentActivity());
        v4a v4aVar = am3Var.D0.e0;
        boolean z = v4aVar.O;
        ce ceVar = alertDialog$Builder.a;
        if (z && v4aVar.O()) {
            ceVar.S = jh6.M0(2131752018, null);
            v4a v4aVar2 = am3Var.D0.e0;
            ArrayList arrayList = v4aVar2.O ? v4aVar2.w0 : v4aVar2.v0;
            final byte b = 0;
            ceVar.U = jh6.G(arrayList != null ? arrayList.size() : 0, "ClearSearchAlertPartial", new Object[0]);
            alertDialog$Builder.j(jh6.M0(2131752060, null), new ud(this) { // from class: il3
                public final /* synthetic */ jl3 b;

                {
                    this.b = this;
                }

                @Override // ud
                public final void p(ce ceVar2, int i) {
                    byte b2 = b;
                    jl3 jl3Var = this.b;
                    switch (b2) {
                        case 0:
                            jl3Var.a.D0.e0.E();
                            break;
                        default:
                            am3 am3Var2 = jl3Var.a;
                            boolean O = am3Var2.D0.e0.O();
                            hl3 hl3Var = am3Var2.D0;
                            if (!O) {
                                v4a v4aVar3 = hl3Var.e0;
                                v4aVar3.k0.c();
                                v4aVar3.K.clear();
                                v4aVar3.f();
                                break;
                            } else {
                                hl3Var.e0.E();
                                break;
                            }
                    }
                }
            });
        } else {
            ceVar.S = jh6.M0(2131752015, null);
            ceVar.U = jh6.M0(2131752020, null);
            final byte b2 = 1;
            alertDialog$Builder.j(jh6.M0(2131752058, null), new ud(this) { // from class: il3
                public final /* synthetic */ jl3 b;

                {
                    this.b = this;
                }

                @Override // ud
                public final void p(ce ceVar2, int i) {
                    byte b22 = b2;
                    jl3 jl3Var = this.b;
                    switch (b22) {
                        case 0:
                            jl3Var.a.D0.e0.E();
                            break;
                        default:
                            am3 am3Var2 = jl3Var.a;
                            boolean O = am3Var2.D0.e0.O();
                            hl3 hl3Var = am3Var2.D0;
                            if (!O) {
                                v4a v4aVar3 = hl3Var.e0;
                                v4aVar3.k0.c();
                                v4aVar3.K.clear();
                                v4aVar3.f();
                                break;
                            } else {
                                hl3Var.e0.E();
                                break;
                            }
                    }
                }
            });
        }
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        am3Var.showDialog(ceVar);
        TextView textView = (TextView) ceVar.d(-1);
        if (textView != null) {
            hxb.X(textView, jwb.q7, am3Var.getResourceProvider());
        }
    }

    public final void c() {
        hl3 hl3Var = this.a.D0;
        if (hl3Var != null) {
            ce9 ce9Var = hl3Var.g0;
            int i = hl3Var.U0;
            ce9Var.b(i > 0 ? i + 1 : 0);
            hl3Var.U0 = hl3Var.e0.b();
        }
    }

    public final void d(boolean z, boolean z2) {
        am3 am3Var = this.a;
        if (am3Var.D0.c0.getVisibility() == 0) {
            z2 = true;
        }
        if (am3Var.l2 && am3Var.m2) {
            hl3 hl3Var = am3Var.D0;
            if (hl3Var.c0 != null) {
                if (z || hl3Var.e0.b() != 0) {
                    am3Var.D0.c0.e(true, z2);
                } else {
                    am3Var.D0.c0.e(false, z2);
                }
            }
        }
        if (z && am3Var.D0.e0.b() == 0) {
            hl3 hl3Var2 = am3Var.D0;
            hl3Var2.g0.a();
            hl3Var2.b0.invalidate();
            hl3Var2.U0 = 0;
        }
    }
}
