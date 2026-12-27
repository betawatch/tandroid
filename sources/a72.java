// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a72 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l72 b;

    public /* synthetic */ a72(l72 l72Var, byte b) {
        this.a = b;
        this.b = l72Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l72 l72Var = this.b;
        switch (b) {
            case 0:
                if (!l72Var.E0) {
                    l72Var.D0.setVisibility(4);
                    break;
                }
                break;
            case 1:
                l72Var.o0();
                break;
            case 2:
                EditTextBoldCursor editTextBoldCursor = l72Var.k0;
                s42 s42Var = l72Var.d;
                if (!l72Var.c0 && !l72Var.b1 && !s42Var.Q && l72Var.Z0 && l72Var.h1 == null && editTextBoldCursor.hasFocus() && l72Var.isShown()) {
                    s42Var.v(editTextBoldCursor);
                    break;
                }
                break;
            case 3:
                if (!l72Var.c0 && l72Var.Z0 && l72Var.isShown()) {
                    l72Var.r0();
                    break;
                }
                break;
            case 4:
                if (!l72Var.c0) {
                    float f = l72Var.B0;
                    if (f < 1.0f && l72Var.A0 == null) {
                        a8b a8bVar = new a8b(new lt4(f));
                        l72Var.A0 = a8bVar;
                        b8b b8bVar = new b8b(1.0f);
                        b8bVar.a(0.55f);
                        b8bVar.b(65.0f);
                        a8bVar.m = b8bVar;
                        l72Var.A0.f(0.001f);
                        l72Var.A0.b(new y30(l72Var, (byte) 3));
                        l72Var.A0.a(new yy0(l72Var, (byte) 5));
                        l72Var.A0.h();
                        break;
                    }
                }
                break;
            case 5:
                l72Var.k1 = false;
                break;
            default:
                if (l72Var.Z0 && !l72Var.c0) {
                    l72Var.q0();
                    if (l72Var.a1) {
                        l72Var.r0();
                        break;
                    }
                }
                break;
        }
    }
}
