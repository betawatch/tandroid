// default package

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ki3 implements te5 {
    public final /* synthetic */ dk3 a;

    public /* synthetic */ ki3(dk3 dk3Var) {
        this.a = dk3Var;
    }

    public final long a() {
        dk3 dk3Var = this.a;
        aj3 aj3Var = dk3Var.K3;
        if (aj3Var == null || !(aj3Var.getFragment() instanceof n6f)) {
            return 0L;
        }
        return -((n6f) dk3Var.K3.getFragment()).a;
    }

    public final void b() {
        dk3 dk3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dk3Var.getParentActivity());
        uw9 uw9Var = dk3Var.G0.h0;
        boolean z = uw9Var.R;
        bf bfVar = alertDialog$Builder.a;
        if (z && uw9Var.O()) {
            bfVar.V = md6.M0(2131751982, null);
            uw9 uw9Var2 = dk3Var.G0.h0;
            ArrayList arrayList = uw9Var2.R ? uw9Var2.z0 : uw9Var2.y0;
            final byte b = 0;
            bfVar.X = md6.G(arrayList != null ? arrayList.size() : 0, "ClearSearchAlertPartial", new Object[0]);
            alertDialog$Builder.j(md6.M0(2131752024, null), new te(this) { // from class: nj3
                public final /* synthetic */ ki3 b;

                {
                    this.b = this;
                }

                @Override // te
                public final void r(bf bfVar2, int i) {
                    byte b2 = b;
                    ki3 ki3Var = this.b;
                    switch (b2) {
                        case 0:
                            ki3Var.a.G0.h0.E();
                            break;
                        default:
                            dk3 dk3Var2 = ki3Var.a;
                            boolean O = dk3Var2.G0.h0.O();
                            mj3 mj3Var = dk3Var2.G0;
                            if (!O) {
                                uw9 uw9Var3 = mj3Var.h0;
                                uw9Var3.n0.c();
                                uw9Var3.N.clear();
                                uw9Var3.f();
                                break;
                            } else {
                                mj3Var.h0.E();
                                break;
                            }
                    }
                }
            });
        } else {
            bfVar.V = md6.M0(2131751979, null);
            bfVar.X = md6.M0(2131751984, null);
            final byte b2 = 1;
            alertDialog$Builder.j(md6.M0(2131752022, null), new te(this) { // from class: nj3
                public final /* synthetic */ ki3 b;

                {
                    this.b = this;
                }

                @Override // te
                public final void r(bf bfVar2, int i) {
                    byte b22 = b2;
                    ki3 ki3Var = this.b;
                    switch (b22) {
                        case 0:
                            ki3Var.a.G0.h0.E();
                            break;
                        default:
                            dk3 dk3Var2 = ki3Var.a;
                            boolean O = dk3Var2.G0.h0.O();
                            mj3 mj3Var = dk3Var2.G0;
                            if (!O) {
                                uw9 uw9Var3 = mj3Var.h0;
                                uw9Var3.n0.c();
                                uw9Var3.N.clear();
                                uw9Var3.f();
                                break;
                            } else {
                                mj3Var.h0.E();
                                break;
                            }
                    }
                }
            });
        }
        alertDialog$Builder.g(md6.M0(2131752532, null), null);
        dk3Var.showDialog(bfVar);
        TextView textView = (TextView) bfVar.d(-1);
        if (textView != null) {
            fwe.X(textView, eve.k7, dk3Var.getResourceProvider());
        }
    }

    public final void c() {
        mj3 mj3Var = this.a.G0;
        if (mj3Var != null) {
            f79 f79Var = mj3Var.j0;
            int i = mj3Var.X0;
            f79Var.b(i > 0 ? i + 1 : 0);
            mj3Var.X0 = mj3Var.h0.b();
        }
    }

    @Override // te5
    public final void d(ue5 ue5Var, long j) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(gg7.a(-j, 0L));
        dk3 dk3Var = this.a;
        xj3 xj3Var = dk3Var.H2;
        if (dk3Var.G2) {
            dk3Var.removeSelfFromStack();
        }
        xj3Var.s(dk3Var, arrayList, null, true, dk3Var.O2, dk3Var.P2, dk3Var.Q2, null);
    }

    public final void e(boolean z, boolean z2) {
        dk3 dk3Var = this.a;
        if (dk3Var.G0.f0.getVisibility() == 0) {
            z2 = true;
        }
        if (dk3Var.o2 && dk3Var.p2) {
            mj3 mj3Var = dk3Var.G0;
            if (mj3Var.f0 != null) {
                if (z || mj3Var.h0.b() != 0) {
                    dk3Var.G0.f0.e(true, z2);
                } else {
                    dk3Var.G0.f0.e(false, z2);
                }
            }
        }
        if (z && dk3Var.G0.h0.b() == 0) {
            mj3 mj3Var2 = dk3Var.G0;
            mj3Var2.j0.a();
            mj3Var2.e0.invalidate();
            mj3Var2.X0 = 0;
        }
    }
}
