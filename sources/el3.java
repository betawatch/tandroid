// default package

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class el3 implements oj5 {
    public final /* synthetic */ an3 a;

    public /* synthetic */ el3(an3 an3Var) {
        this.a = an3Var;
    }

    public final long a() {
        an3 an3Var = this.a;
        ul3 ul3Var = an3Var.K3;
        if (ul3Var == null || !(ul3Var.getFragment() instanceof xxe)) {
            return 0L;
        }
        return -((xxe) an3Var.K3.getFragment()).a;
    }

    public final void b() {
        an3 an3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(an3Var.getParentActivity());
        e7a e7aVar = an3Var.G0.h0;
        boolean z = e7aVar.R;
        ze zeVar = alertDialog$Builder.a;
        if (z && e7aVar.O()) {
            zeVar.V = fj6.M0(2131751982, null);
            e7a e7aVar2 = an3Var.G0.h0;
            ArrayList arrayList = e7aVar2.R ? e7aVar2.z0 : e7aVar2.y0;
            final byte b = 0;
            zeVar.X = fj6.G(arrayList != null ? arrayList.size() : 0, "ClearSearchAlertPartial", new Object[0]);
            alertDialog$Builder.j(fj6.M0(2131752024, null), new re(this) { // from class: jm3
                public final /* synthetic */ el3 b;

                {
                    this.b = this;
                }

                @Override // re
                public final void u(ze zeVar2, int i) {
                    byte b2 = b;
                    el3 el3Var = this.b;
                    switch (b2) {
                        case 0:
                            el3Var.a.G0.h0.E();
                            break;
                        default:
                            an3 an3Var2 = el3Var.a;
                            boolean O = an3Var2.G0.h0.O();
                            im3 im3Var = an3Var2.G0;
                            if (!O) {
                                e7a e7aVar3 = im3Var.h0;
                                e7aVar3.n0.c();
                                e7aVar3.N.clear();
                                e7aVar3.f();
                                break;
                            } else {
                                im3Var.h0.E();
                                break;
                            }
                    }
                }
            });
        } else {
            zeVar.V = fj6.M0(2131751979, null);
            zeVar.X = fj6.M0(2131751984, null);
            final byte b2 = 1;
            alertDialog$Builder.j(fj6.M0(2131752022, null), new re(this) { // from class: jm3
                public final /* synthetic */ el3 b;

                {
                    this.b = this;
                }

                @Override // re
                public final void u(ze zeVar2, int i) {
                    byte b22 = b2;
                    el3 el3Var = this.b;
                    switch (b22) {
                        case 0:
                            el3Var.a.G0.h0.E();
                            break;
                        default:
                            an3 an3Var2 = el3Var.a;
                            boolean O = an3Var2.G0.h0.O();
                            im3 im3Var = an3Var2.G0;
                            if (!O) {
                                e7a e7aVar3 = im3Var.h0;
                                e7aVar3.n0.c();
                                e7aVar3.N.clear();
                                e7aVar3.f();
                                break;
                            } else {
                                im3Var.h0.E();
                                break;
                            }
                    }
                }
            });
        }
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        an3Var.showDialog(zeVar);
        TextView textView = (TextView) zeVar.d(-1);
        if (textView != null) {
            ane.X(textView, yle.k7, an3Var.getResourceProvider());
        }
    }

    public final void c() {
        im3 im3Var = this.a.G0;
        if (im3Var != null) {
            hg9 hg9Var = im3Var.j0;
            int i = im3Var.X0;
            hg9Var.b(i > 0 ? i + 1 : 0);
            im3Var.X0 = im3Var.h0.b();
        }
    }

    @Override // oj5
    public final void d(pj5 pj5Var, long j) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(bn7.a(-j, 0L));
        an3 an3Var = this.a;
        um3 um3Var = an3Var.H2;
        if (an3Var.G2) {
            an3Var.removeSelfFromStack();
        }
        um3Var.t(an3Var, arrayList, null, true, an3Var.O2, an3Var.P2, an3Var.Q2, null);
    }

    public final void e(boolean z, boolean z2) {
        an3 an3Var = this.a;
        if (an3Var.G0.f0.getVisibility() == 0) {
            z2 = true;
        }
        if (an3Var.o2 && an3Var.p2) {
            im3 im3Var = an3Var.G0;
            if (im3Var.f0 != null) {
                if (z || im3Var.h0.b() != 0) {
                    an3Var.G0.f0.e(true, z2);
                } else {
                    an3Var.G0.f0.e(false, z2);
                }
            }
        }
        if (z && an3Var.G0.h0.b() == 0) {
            im3 im3Var2 = an3Var.G0;
            im3Var2.j0.a();
            im3Var2.e0.invalidate();
            im3Var2.X0 = 0;
        }
    }
}
