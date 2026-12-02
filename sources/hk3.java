// default package

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class hk3 {
    public final /* synthetic */ yk3 a;

    public hk3(yk3 yk3Var) {
        this.a = yk3Var;
    }

    public final long a() {
        yk3 yk3Var = this.a;
        qj3 qj3Var = yk3Var.H3;
        if (qj3Var == null || !(qj3Var.getFragment() instanceof y4c)) {
            return 0L;
        }
        return -((y4c) yk3Var.H3.getFragment()).a;
    }

    public final void b() {
        yk3 yk3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yk3Var.getParentActivity());
        c2a c2aVar = yk3Var.D0.e0;
        boolean z = c2aVar.O;
        hd hdVar = alertDialog$Builder.a;
        if (z && c2aVar.O()) {
            hdVar.S = ue6.M0(2131752016, null);
            c2a c2aVar2 = yk3Var.D0.e0;
            ArrayList arrayList = c2aVar2.O ? c2aVar2.w0 : c2aVar2.v0;
            final byte b = 0;
            hdVar.U = ue6.G(arrayList != null ? arrayList.size() : 0, "ClearSearchAlertPartial", new Object[0]);
            alertDialog$Builder.j(ue6.M0(2131752058, null), new ed(this) { // from class: gk3
                public final /* synthetic */ hk3 b;

                {
                    this.b = this;
                }

                @Override // ed
                public final void r(hd hdVar2, int i) {
                    byte b2 = b;
                    hk3 hk3Var = this.b;
                    switch (b2) {
                        case 0:
                            hk3Var.a.D0.e0.E();
                            break;
                        default:
                            yk3 yk3Var2 = hk3Var.a;
                            boolean O = yk3Var2.D0.e0.O();
                            fk3 fk3Var = yk3Var2.D0;
                            if (!O) {
                                c2a c2aVar3 = fk3Var.e0;
                                c2aVar3.k0.c();
                                c2aVar3.K.clear();
                                c2aVar3.f();
                                break;
                            } else {
                                fk3Var.e0.E();
                                break;
                            }
                    }
                }
            });
        } else {
            hdVar.S = ue6.M0(2131752013, null);
            hdVar.U = ue6.M0(2131752018, null);
            final byte b2 = 1;
            alertDialog$Builder.j(ue6.M0(2131752056, null), new ed(this) { // from class: gk3
                public final /* synthetic */ hk3 b;

                {
                    this.b = this;
                }

                @Override // ed
                public final void r(hd hdVar2, int i) {
                    byte b22 = b2;
                    hk3 hk3Var = this.b;
                    switch (b22) {
                        case 0:
                            hk3Var.a.D0.e0.E();
                            break;
                        default:
                            yk3 yk3Var2 = hk3Var.a;
                            boolean O = yk3Var2.D0.e0.O();
                            fk3 fk3Var = yk3Var2.D0;
                            if (!O) {
                                c2a c2aVar3 = fk3Var.e0;
                                c2aVar3.k0.c();
                                c2aVar3.K.clear();
                                c2aVar3.f();
                                break;
                            } else {
                                fk3Var.e0.E();
                                break;
                            }
                    }
                }
            });
        }
        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
        yk3Var.showDialog(hdVar);
        TextView textView = (TextView) hdVar.c(-1);
        if (textView != null) {
            cub.X(textView, etb.q7, yk3Var.getResourceProvider());
        }
    }

    public final void c() {
        fk3 fk3Var = this.a.D0;
        if (fk3Var != null) {
            ya9 ya9Var = fk3Var.g0;
            int i = fk3Var.V0;
            ya9Var.b(i > 0 ? i + 1 : 0);
            fk3Var.V0 = fk3Var.e0.b();
        }
    }

    public final void d(boolean z, boolean z2) {
        yk3 yk3Var = this.a;
        if (yk3Var.D0.c0.getVisibility() == 0) {
            z2 = true;
        }
        if (yk3Var.l2 && yk3Var.m2) {
            fk3 fk3Var = yk3Var.D0;
            if (fk3Var.c0 != null) {
                if (z || fk3Var.e0.b() != 0) {
                    yk3Var.D0.c0.e(true, z2);
                } else {
                    yk3Var.D0.c0.e(false, z2);
                }
            }
        }
        if (z && yk3Var.D0.e0.b() == 0) {
            fk3 fk3Var2 = yk3Var.D0;
            fk3Var2.g0.a();
            fk3Var2.b0.invalidate();
            fk3Var2.V0 = 0;
        }
    }
}
