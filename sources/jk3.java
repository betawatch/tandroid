// default package

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class jk3 {
    public final /* synthetic */ bl3 a;

    public jk3(bl3 bl3Var) {
        this.a = bl3Var;
    }

    public final long a() {
        bl3 bl3Var = this.a;
        sj3 sj3Var = bl3Var.H3;
        if (sj3Var == null || !(sj3Var.getFragment() instanceof u2c)) {
            return 0L;
        }
        return -((u2c) bl3Var.H3.getFragment()).a;
    }

    public final void b() {
        bl3 bl3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bl3Var.getParentActivity());
        a0a a0aVar = bl3Var.D0.e0;
        boolean z = a0aVar.O;
        ie ieVar = alertDialog$Builder.a;
        if (z && a0aVar.O()) {
            ieVar.S = nd6.M0(2131751992, null);
            a0a a0aVar2 = bl3Var.D0.e0;
            ArrayList arrayList = a0aVar2.O ? a0aVar2.w0 : a0aVar2.v0;
            final byte b = 0;
            ieVar.U = nd6.G(arrayList != null ? arrayList.size() : 0, "ClearSearchAlertPartial", new Object[0]);
            alertDialog$Builder.j(nd6.M0(2131752034, null), new fe(this) { // from class: ik3
                public final /* synthetic */ jk3 b;

                {
                    this.b = this;
                }

                @Override // fe
                public final void v(ie ieVar2, int i) {
                    byte b2 = b;
                    jk3 jk3Var = this.b;
                    switch (b2) {
                        case 0:
                            jk3Var.a.D0.e0.E();
                            break;
                        default:
                            bl3 bl3Var2 = jk3Var.a;
                            boolean O = bl3Var2.D0.e0.O();
                            hk3 hk3Var = bl3Var2.D0;
                            if (!O) {
                                a0a a0aVar3 = hk3Var.e0;
                                a0aVar3.k0.c();
                                a0aVar3.K.clear();
                                a0aVar3.f();
                                break;
                            } else {
                                hk3Var.e0.E();
                                break;
                            }
                    }
                }
            });
        } else {
            ieVar.S = nd6.M0(2131751989, null);
            ieVar.U = nd6.M0(2131751994, null);
            final byte b2 = 1;
            alertDialog$Builder.j(nd6.M0(2131752032, null), new fe(this) { // from class: ik3
                public final /* synthetic */ jk3 b;

                {
                    this.b = this;
                }

                @Override // fe
                public final void v(ie ieVar2, int i) {
                    byte b22 = b2;
                    jk3 jk3Var = this.b;
                    switch (b22) {
                        case 0:
                            jk3Var.a.D0.e0.E();
                            break;
                        default:
                            bl3 bl3Var2 = jk3Var.a;
                            boolean O = bl3Var2.D0.e0.O();
                            hk3 hk3Var = bl3Var2.D0;
                            if (!O) {
                                a0a a0aVar3 = hk3Var.e0;
                                a0aVar3.k0.c();
                                a0aVar3.K.clear();
                                a0aVar3.f();
                                break;
                            } else {
                                hk3Var.e0.E();
                                break;
                            }
                    }
                }
            });
        }
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        bl3Var.showDialog(ieVar);
        TextView textView = (TextView) ieVar.c(-1);
        if (textView != null) {
            asb.X(textView, brb.q7, bl3Var.getResourceProvider());
        }
    }

    public final void c() {
        hk3 hk3Var = this.a.D0;
        if (hk3Var != null) {
            x89 x89Var = hk3Var.g0;
            int i = hk3Var.V0;
            x89Var.b(i > 0 ? i + 1 : 0);
            hk3Var.V0 = hk3Var.e0.b();
        }
    }

    public final void d(boolean z, boolean z2) {
        bl3 bl3Var = this.a;
        if (bl3Var.D0.c0.getVisibility() == 0) {
            z2 = true;
        }
        if (bl3Var.l2 && bl3Var.m2) {
            hk3 hk3Var = bl3Var.D0;
            if (hk3Var.c0 != null) {
                if (z || hk3Var.e0.b() != 0) {
                    bl3Var.D0.c0.e(true, z2);
                } else {
                    bl3Var.D0.c0.e(false, z2);
                }
            }
        }
        if (z && bl3Var.D0.e0.b() == 0) {
            hk3 hk3Var2 = bl3Var.D0;
            hk3Var2.g0.a();
            hk3Var2.b0.invalidate();
            hk3Var2.V0 = 0;
        }
    }
}
