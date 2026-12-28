// default package

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class dl3 implements mj5 {
    public final /* synthetic */ zm3 a;

    public /* synthetic */ dl3(zm3 zm3Var) {
        this.a = zm3Var;
    }

    public final long a() {
        zm3 zm3Var = this.a;
        tl3 tl3Var = zm3Var.K3;
        if (tl3Var == null || !(tl3Var.getFragment() instanceof uue)) {
            return 0L;
        }
        return -((uue) zm3Var.K3.getFragment()).a;
    }

    public final void b() {
        zm3 zm3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zm3Var.getParentActivity());
        i5a i5aVar = zm3Var.G0.h0;
        boolean z = i5aVar.R;
        ze zeVar = alertDialog$Builder.a;
        if (z && i5aVar.O()) {
            zeVar.V = ki6.M0(2131751982, null);
            i5a i5aVar2 = zm3Var.G0.h0;
            ArrayList arrayList = i5aVar2.R ? i5aVar2.z0 : i5aVar2.y0;
            final byte b = 0;
            zeVar.X = ki6.G(arrayList != null ? arrayList.size() : 0, "ClearSearchAlertPartial", new Object[0]);
            alertDialog$Builder.j(ki6.M0(2131752024, null), new re(this) { // from class: im3
                public final /* synthetic */ dl3 b;

                {
                    this.b = this;
                }

                @Override // re
                public final void u(ze zeVar2, int i) {
                    byte b2 = b;
                    dl3 dl3Var = this.b;
                    switch (b2) {
                        case 0:
                            dl3Var.a.G0.h0.E();
                            break;
                        default:
                            zm3 zm3Var2 = dl3Var.a;
                            boolean O = zm3Var2.G0.h0.O();
                            hm3 hm3Var = zm3Var2.G0;
                            if (!O) {
                                i5a i5aVar3 = hm3Var.h0;
                                i5aVar3.n0.c();
                                i5aVar3.N.clear();
                                i5aVar3.f();
                                break;
                            } else {
                                hm3Var.h0.E();
                                break;
                            }
                    }
                }
            });
        } else {
            zeVar.V = ki6.M0(2131751979, null);
            zeVar.X = ki6.M0(2131751984, null);
            final byte b2 = 1;
            alertDialog$Builder.j(ki6.M0(2131752022, null), new re(this) { // from class: im3
                public final /* synthetic */ dl3 b;

                {
                    this.b = this;
                }

                @Override // re
                public final void u(ze zeVar2, int i) {
                    byte b22 = b2;
                    dl3 dl3Var = this.b;
                    switch (b22) {
                        case 0:
                            dl3Var.a.G0.h0.E();
                            break;
                        default:
                            zm3 zm3Var2 = dl3Var.a;
                            boolean O = zm3Var2.G0.h0.O();
                            hm3 hm3Var = zm3Var2.G0;
                            if (!O) {
                                i5a i5aVar3 = hm3Var.h0;
                                i5aVar3.n0.c();
                                i5aVar3.N.clear();
                                i5aVar3.f();
                                break;
                            } else {
                                hm3Var.h0.E();
                                break;
                            }
                    }
                }
            });
        }
        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        zm3Var.showDialog(zeVar);
        TextView textView = (TextView) zeVar.d(-1);
        if (textView != null) {
            cke.X(textView, aje.k7, zm3Var.getResourceProvider());
        }
    }

    public final void c() {
        hm3 hm3Var = this.a.G0;
        if (hm3Var != null) {
            pe9 pe9Var = hm3Var.j0;
            int i = hm3Var.X0;
            pe9Var.b(i > 0 ? i + 1 : 0);
            hm3Var.X0 = hm3Var.h0.b();
        }
    }

    @Override // mj5
    public final void d(nj5 nj5Var, long j) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(wl7.a(-j, 0L));
        zm3 zm3Var = this.a;
        tm3 tm3Var = zm3Var.H2;
        if (zm3Var.G2) {
            zm3Var.removeSelfFromStack();
        }
        tm3Var.t(zm3Var, arrayList, null, true, zm3Var.O2, zm3Var.P2, zm3Var.Q2, null);
    }

    public final void e(boolean z, boolean z2) {
        zm3 zm3Var = this.a;
        if (zm3Var.G0.f0.getVisibility() == 0) {
            z2 = true;
        }
        if (zm3Var.o2 && zm3Var.p2) {
            hm3 hm3Var = zm3Var.G0;
            if (hm3Var.f0 != null) {
                if (z || hm3Var.h0.b() != 0) {
                    zm3Var.G0.f0.e(true, z2);
                } else {
                    zm3Var.G0.f0.e(false, z2);
                }
            }
        }
        if (z && zm3Var.G0.h0.b() == 0) {
            hm3 hm3Var2 = zm3Var.G0;
            hm3Var2.j0.a();
            hm3Var2.e0.invalidate();
            hm3Var2.X0 = 0;
        }
    }
}
