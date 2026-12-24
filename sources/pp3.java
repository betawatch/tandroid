// default package

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class pp3 {
    public final /* synthetic */ gq3 a;

    public pp3(gq3 gq3Var) {
        this.a = gq3Var;
    }

    public final long a() {
        gq3 gq3Var = this.a;
        yo3 yo3Var = gq3Var.K3;
        if (yo3Var == null || !(yo3Var.getFragment() instanceof qkc)) {
            return 0L;
        }
        return -((qkc) gq3Var.K3.getFragment()).a;
    }

    public final void b() {
        gq3 gq3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gq3Var.getParentActivity());
        lfa lfaVar = gq3Var.G0.h0;
        boolean z = lfaVar.R;
        ef efVar = alertDialog$Builder.a;
        if (z && lfaVar.O()) {
            efVar.V = xo6.M0(2131751982, null);
            lfa lfaVar2 = gq3Var.G0.h0;
            ArrayList arrayList = lfaVar2.R ? lfaVar2.z0 : lfaVar2.y0;
            final byte b = 0;
            efVar.X = xo6.G(arrayList != null ? arrayList.size() : 0, "ClearSearchAlertPartial", new Object[0]);
            alertDialog$Builder.j(xo6.M0(2131752024, null), new we(this) { // from class: op3
                public final /* synthetic */ pp3 b;

                {
                    this.b = this;
                }

                @Override // we
                public final void y(ef efVar2, int i) {
                    byte b2 = b;
                    pp3 pp3Var = this.b;
                    switch (b2) {
                        case 0:
                            pp3Var.a.G0.h0.E();
                            break;
                        default:
                            gq3 gq3Var2 = pp3Var.a;
                            boolean O = gq3Var2.G0.h0.O();
                            np3 np3Var = gq3Var2.G0;
                            if (!O) {
                                lfa lfaVar3 = np3Var.h0;
                                lfaVar3.n0.c();
                                lfaVar3.N.clear();
                                lfaVar3.f();
                                break;
                            } else {
                                np3Var.h0.E();
                                break;
                            }
                    }
                }
            });
        } else {
            efVar.V = xo6.M0(2131751979, null);
            efVar.X = xo6.M0(2131751984, null);
            final byte b2 = 1;
            alertDialog$Builder.j(xo6.M0(2131752022, null), new we(this) { // from class: op3
                public final /* synthetic */ pp3 b;

                {
                    this.b = this;
                }

                @Override // we
                public final void y(ef efVar2, int i) {
                    byte b22 = b2;
                    pp3 pp3Var = this.b;
                    switch (b22) {
                        case 0:
                            pp3Var.a.G0.h0.E();
                            break;
                        default:
                            gq3 gq3Var2 = pp3Var.a;
                            boolean O = gq3Var2.G0.h0.O();
                            np3 np3Var = gq3Var2.G0;
                            if (!O) {
                                lfa lfaVar3 = np3Var.h0;
                                lfaVar3.n0.c();
                                lfaVar3.N.clear();
                                lfaVar3.f();
                                break;
                            } else {
                                np3Var.h0.E();
                                break;
                            }
                    }
                }
            });
        }
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        gq3Var.showDialog(efVar);
        TextView textView = (TextView) efVar.d(-1);
        if (textView != null) {
            n9c.X(textView, l8c.k7, gq3Var.getResourceProvider());
        }
    }

    public final void c() {
        np3 np3Var = this.a.G0;
        if (np3Var != null) {
            zn9 zn9Var = np3Var.j0;
            int i = np3Var.X0;
            zn9Var.b(i > 0 ? i + 1 : 0);
            np3Var.X0 = np3Var.h0.b();
        }
    }

    public final void d(boolean z, boolean z2) {
        gq3 gq3Var = this.a;
        if (gq3Var.G0.f0.getVisibility() == 0) {
            z2 = true;
        }
        if (gq3Var.o2 && gq3Var.p2) {
            np3 np3Var = gq3Var.G0;
            if (np3Var.f0 != null) {
                if (z || np3Var.h0.b() != 0) {
                    gq3Var.G0.f0.e(true, z2);
                } else {
                    gq3Var.G0.f0.e(false, z2);
                }
            }
        }
        if (z && gq3Var.G0.h0.b() == 0) {
            np3 np3Var2 = gq3Var.G0;
            np3Var2.j0.a();
            np3Var2.e0.invalidate();
            np3Var2.X0 = 0;
        }
    }
}
