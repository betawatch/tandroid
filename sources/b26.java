// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b26 implements ru3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ b26(FrameLayout frameLayout, boolean z, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = z;
    }

    @Override // ru3
    public final void a(nva nvaVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                t26 t26Var = (t26) frameLayout;
                w08 w08Var = t26Var.p1;
                if (nvaVar == t26Var.z1) {
                    t26Var.z1 = null;
                    if (!z2) {
                        w08Var.setVisibility(8);
                    }
                    w08Var.setMaskProvider(null);
                    break;
                }
                break;
            case 1:
                t26 t26Var2 = (t26) frameLayout;
                o26 o26Var = t26Var2.A1;
                if (nvaVar == t26Var2.G1) {
                    t26Var2.G1 = null;
                    if (!z2) {
                        o26Var.setVisibility(8);
                        ac8.e(t26Var2.J1).g();
                        o26Var.getAdapter().f();
                        break;
                    }
                }
                break;
            default:
                z57 z57Var = (z57) frameLayout;
                if (!z) {
                    z57Var.M = null;
                    z57Var.setVisibility(z2 ? 8 : 0);
                    if (z57Var.P && z2) {
                        z57Var.P = false;
                        z57Var.b.setLayoutManager(z57Var.getNeededLayoutManager());
                        z57Var.K = true;
                        z57Var.o(true);
                        break;
                    }
                }
                break;
        }
    }
}
