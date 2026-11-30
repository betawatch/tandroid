// default package

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class mj3 {
    public final /* synthetic */ dk3 a;

    public mj3(dk3 dk3Var) {
        this.a = dk3Var;
    }

    public final long a() {
        dk3 dk3Var = this.a;
        ui3 ui3Var = dk3Var.H3;
        if (ui3Var == null || !(ui3Var.getFragment() instanceof k2c)) {
            return 0L;
        }
        return -((k2c) dk3Var.H3.getFragment()).a;
    }

    public final void b() {
        dk3 dk3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dk3Var.getParentActivity());
        sz9 sz9Var = dk3Var.D0.e0;
        boolean z = sz9Var.O;
        hd hdVar = alertDialog$Builder.a;
        if (z && sz9Var.O()) {
            hdVar.S = sc6.M0(2131752016, null);
            sz9 sz9Var2 = dk3Var.D0.e0;
            ArrayList arrayList = sz9Var2.O ? sz9Var2.w0 : sz9Var2.v0;
            final byte b = 0;
            hdVar.U = sc6.G(arrayList != null ? arrayList.size() : 0, "ClearSearchAlertPartial", new Object[0]);
            alertDialog$Builder.j(sc6.M0(2131752058, null), new ed(this) { // from class: lj3
                public final /* synthetic */ mj3 b;

                {
                    this.b = this;
                }

                @Override // ed
                public final void w(hd hdVar2, int i) {
                    byte b2 = b;
                    mj3 mj3Var = this.b;
                    switch (b2) {
                        case 0:
                            mj3Var.a.D0.e0.E();
                            break;
                        default:
                            dk3 dk3Var2 = mj3Var.a;
                            boolean O = dk3Var2.D0.e0.O();
                            kj3 kj3Var = dk3Var2.D0;
                            if (!O) {
                                sz9 sz9Var3 = kj3Var.e0;
                                sz9Var3.k0.c();
                                sz9Var3.K.clear();
                                sz9Var3.f();
                                break;
                            } else {
                                kj3Var.e0.E();
                                break;
                            }
                    }
                }
            });
        } else {
            hdVar.S = sc6.M0(2131752013, null);
            hdVar.U = sc6.M0(2131752018, null);
            final byte b2 = 1;
            alertDialog$Builder.j(sc6.M0(2131752056, null), new ed(this) { // from class: lj3
                public final /* synthetic */ mj3 b;

                {
                    this.b = this;
                }

                @Override // ed
                public final void w(hd hdVar2, int i) {
                    byte b22 = b2;
                    mj3 mj3Var = this.b;
                    switch (b22) {
                        case 0:
                            mj3Var.a.D0.e0.E();
                            break;
                        default:
                            dk3 dk3Var2 = mj3Var.a;
                            boolean O = dk3Var2.D0.e0.O();
                            kj3 kj3Var = dk3Var2.D0;
                            if (!O) {
                                sz9 sz9Var3 = kj3Var.e0;
                                sz9Var3.k0.c();
                                sz9Var3.K.clear();
                                sz9Var3.f();
                                break;
                            } else {
                                kj3Var.e0.E();
                                break;
                            }
                    }
                }
            });
        }
        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        dk3Var.showDialog(hdVar);
        TextView textView = (TextView) hdVar.c(-1);
        if (textView != null) {
            nrb.X(textView, pqb.q7, dk3Var.getResourceProvider());
        }
    }

    public final void c() {
        kj3 kj3Var = this.a.D0;
        if (kj3Var != null) {
            q89 q89Var = kj3Var.g0;
            int i = kj3Var.V0;
            q89Var.b(i > 0 ? i + 1 : 0);
            kj3Var.V0 = kj3Var.e0.b();
        }
    }

    public final void d(boolean z, boolean z2) {
        dk3 dk3Var = this.a;
        if (dk3Var.D0.c0.getVisibility() == 0) {
            z2 = true;
        }
        if (dk3Var.l2 && dk3Var.m2) {
            kj3 kj3Var = dk3Var.D0;
            if (kj3Var.c0 != null) {
                if (z || kj3Var.e0.b() != 0) {
                    dk3Var.D0.c0.e(true, z2);
                } else {
                    dk3Var.D0.c0.e(false, z2);
                }
            }
        }
        if (z && dk3Var.D0.e0.b() == 0) {
            kj3 kj3Var2 = dk3Var.D0;
            kj3Var2.g0.a();
            kj3Var2.b0.invalidate();
            kj3Var2.V0 = 0;
        }
    }
}
