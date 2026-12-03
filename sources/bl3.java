// default package

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class bl3 {
    public final /* synthetic */ sl3 a;

    public bl3(sl3 sl3Var) {
        this.a = sl3Var;
    }

    public final long a() {
        sl3 sl3Var = this.a;
        kk3 kk3Var = sl3Var.H3;
        if (kk3Var == null || !(kk3Var.getFragment() instanceof r5c)) {
            return 0L;
        }
        return -((r5c) sl3Var.H3.getFragment()).a;
    }

    public final void b() {
        sl3 sl3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(sl3Var.getParentActivity());
        s2a s2aVar = sl3Var.D0.e0;
        boolean z = s2aVar.O;
        qd qdVar = alertDialog$Builder.a;
        if (z && s2aVar.O()) {
            qdVar.S = qf6.M0(2131752016, null);
            s2a s2aVar2 = sl3Var.D0.e0;
            ArrayList arrayList = s2aVar2.O ? s2aVar2.w0 : s2aVar2.v0;
            final byte b = 0;
            qdVar.U = qf6.G(arrayList != null ? arrayList.size() : 0, "ClearSearchAlertPartial", new Object[0]);
            alertDialog$Builder.j(qf6.M0(2131752058, null), new nd(this) { // from class: al3
                public final /* synthetic */ bl3 b;

                {
                    this.b = this;
                }

                @Override // nd
                public final void n(qd qdVar2, int i) {
                    byte b2 = b;
                    bl3 bl3Var = this.b;
                    switch (b2) {
                        case 0:
                            bl3Var.a.D0.e0.E();
                            break;
                        default:
                            sl3 sl3Var2 = bl3Var.a;
                            boolean O = sl3Var2.D0.e0.O();
                            zk3 zk3Var = sl3Var2.D0;
                            if (!O) {
                                s2a s2aVar3 = zk3Var.e0;
                                s2aVar3.k0.c();
                                s2aVar3.K.clear();
                                s2aVar3.f();
                                break;
                            } else {
                                zk3Var.e0.E();
                                break;
                            }
                    }
                }
            });
        } else {
            qdVar.S = qf6.M0(2131752013, null);
            qdVar.U = qf6.M0(2131752018, null);
            final byte b2 = 1;
            alertDialog$Builder.j(qf6.M0(2131752056, null), new nd(this) { // from class: al3
                public final /* synthetic */ bl3 b;

                {
                    this.b = this;
                }

                @Override // nd
                public final void n(qd qdVar2, int i) {
                    byte b22 = b2;
                    bl3 bl3Var = this.b;
                    switch (b22) {
                        case 0:
                            bl3Var.a.D0.e0.E();
                            break;
                        default:
                            sl3 sl3Var2 = bl3Var.a;
                            boolean O = sl3Var2.D0.e0.O();
                            zk3 zk3Var = sl3Var2.D0;
                            if (!O) {
                                s2a s2aVar3 = zk3Var.e0;
                                s2aVar3.k0.c();
                                s2aVar3.K.clear();
                                s2aVar3.f();
                                break;
                            } else {
                                zk3Var.e0.E();
                                break;
                            }
                    }
                }
            });
        }
        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
        sl3Var.showDialog(qdVar);
        TextView textView = (TextView) qdVar.c(-1);
        if (textView != null) {
            uub.X(textView, wtb.q7, sl3Var.getResourceProvider());
        }
    }

    public final void c() {
        zk3 zk3Var = this.a.D0;
        if (zk3Var != null) {
            qb9 qb9Var = zk3Var.g0;
            int i = zk3Var.V0;
            qb9Var.b(i > 0 ? i + 1 : 0);
            zk3Var.V0 = zk3Var.e0.b();
        }
    }

    public final void d(boolean z, boolean z2) {
        sl3 sl3Var = this.a;
        if (sl3Var.D0.c0.getVisibility() == 0) {
            z2 = true;
        }
        if (sl3Var.l2 && sl3Var.m2) {
            zk3 zk3Var = sl3Var.D0;
            if (zk3Var.c0 != null) {
                if (z || zk3Var.e0.b() != 0) {
                    sl3Var.D0.c0.e(true, z2);
                } else {
                    sl3Var.D0.c0.e(false, z2);
                }
            }
        }
        if (z && sl3Var.D0.e0.b() == 0) {
            zk3 zk3Var2 = sl3Var.D0;
            zk3Var2.g0.a();
            zk3Var2.b0.invalidate();
            zk3Var2.V0 = 0;
        }
    }
}
