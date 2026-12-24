// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i72 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t72 b;

    public /* synthetic */ i72(t72 t72Var, byte b) {
        this.a = b;
        this.b = t72Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t72 t72Var = this.b;
        switch (b) {
            case 0:
                if (!t72Var.E0) {
                    t72Var.D0.setVisibility(4);
                    break;
                }
                break;
            case 1:
                t72Var.n0();
                break;
            case 2:
                EditTextBoldCursor editTextBoldCursor = t72Var.k0;
                a52 a52Var = t72Var.d;
                if (!t72Var.c0 && !t72Var.b1 && !a52Var.Q && t72Var.Z0 && t72Var.h1 == null && editTextBoldCursor.hasFocus() && t72Var.isShown()) {
                    a52Var.v(editTextBoldCursor);
                    break;
                }
                break;
            case 3:
                if (!t72Var.c0 && t72Var.Z0 && t72Var.isShown()) {
                    t72Var.q0();
                    break;
                }
                break;
            case 4:
                if (!t72Var.c0) {
                    float f = t72Var.B0;
                    if (f < 1.0f && t72Var.A0 == null) {
                        g9b g9bVar = new g9b(new tt4(f));
                        t72Var.A0 = g9bVar;
                        h9b h9bVar = new h9b(1.0f);
                        h9bVar.a(0.55f);
                        h9bVar.b(65.0f);
                        g9bVar.m = h9bVar;
                        t72Var.A0.f(0.001f);
                        t72Var.A0.b(new a40(t72Var, (byte) 3));
                        t72Var.A0.a(new dz0(t72Var, (byte) 5));
                        t72Var.A0.h();
                        break;
                    }
                }
                break;
            case 5:
                t72Var.k1 = false;
                break;
            default:
                if (t72Var.Z0 && !t72Var.c0) {
                    t72Var.p0();
                    if (t72Var.a1) {
                        t72Var.q0();
                        break;
                    }
                }
                break;
        }
    }
}
