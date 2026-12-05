// default package

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class al3 {
    public final /* synthetic */ rl3 a;

    public al3(rl3 rl3Var) {
        this.a = rl3Var;
    }

    public final long a() {
        rl3 rl3Var = this.a;
        jk3 jk3Var = rl3Var.H3;
        if (jk3Var == null || !(jk3Var.getFragment() instanceof f7c)) {
            return 0L;
        }
        return -((f7c) rl3Var.H3.getFragment()).a;
    }

    public final void b() {
        rl3 rl3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rl3Var.getParentActivity());
        z3a z3aVar = rl3Var.D0.e0;
        boolean z = z3aVar.O;
        qd qdVar = alertDialog$Builder.a;
        if (z && z3aVar.O()) {
            qdVar.S = ag6.M0(2131752016, null);
            z3a z3aVar2 = rl3Var.D0.e0;
            ArrayList arrayList = z3aVar2.O ? z3aVar2.w0 : z3aVar2.v0;
            final byte b = 0;
            qdVar.U = ag6.G(arrayList != null ? arrayList.size() : 0, "ClearSearchAlertPartial", new Object[0]);
            alertDialog$Builder.j(ag6.M0(2131752058, null), new nd(this) { // from class: zk3
                public final /* synthetic */ al3 b;

                {
                    this.b = this;
                }

                @Override // nd
                public final void n(qd qdVar2, int i) {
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
                                z3a z3aVar3 = yk3Var.e0;
                                z3aVar3.k0.c();
                                z3aVar3.K.clear();
                                z3aVar3.f();
                                break;
                            } else {
                                yk3Var.e0.E();
                                break;
                            }
                    }
                }
            });
        } else {
            qdVar.S = ag6.M0(2131752013, null);
            qdVar.U = ag6.M0(2131752018, null);
            final byte b2 = 1;
            alertDialog$Builder.j(ag6.M0(2131752056, null), new nd(this) { // from class: zk3
                public final /* synthetic */ al3 b;

                {
                    this.b = this;
                }

                @Override // nd
                public final void n(qd qdVar2, int i) {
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
                                z3a z3aVar3 = yk3Var.e0;
                                z3aVar3.k0.c();
                                z3aVar3.K.clear();
                                z3aVar3.f();
                                break;
                            } else {
                                yk3Var.e0.E();
                                break;
                            }
                    }
                }
            });
        }
        alertDialog$Builder.g(ag6.M0(2131752562, null), null);
        rl3Var.showDialog(qdVar);
        TextView textView = (TextView) qdVar.c(-1);
        if (textView != null) {
            jwb.X(textView, lvb.q7, rl3Var.getResourceProvider());
        }
    }

    public final void c() {
        yk3 yk3Var = this.a.D0;
        if (yk3Var != null) {
            yc9 yc9Var = yk3Var.g0;
            int i = yk3Var.V0;
            yc9Var.b(i > 0 ? i + 1 : 0);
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
