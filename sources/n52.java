// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n52 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y52 b;

    public /* synthetic */ n52(y52 y52Var, byte b) {
        this.a = b;
        this.b = y52Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y52 y52Var = this.b;
        switch (b) {
            case 0:
                if (!y52Var.B0) {
                    y52Var.A0.setVisibility(4);
                    break;
                }
                break;
            case 1:
                y52Var.n0();
                break;
            case 2:
                EditTextBoldCursor editTextBoldCursor = y52Var.h0;
                f32 f32Var = y52Var.d;
                if (!y52Var.W && !y52Var.Y0 && !f32Var.N && y52Var.W0 && y52Var.e1 == null && editTextBoldCursor.hasFocus() && y52Var.isShown()) {
                    f32Var.w(editTextBoldCursor);
                    break;
                }
                break;
            case 3:
                if (!y52Var.W && y52Var.W0 && y52Var.isShown()) {
                    y52Var.q0();
                    break;
                }
                break;
            case 4:
                if (!y52Var.W) {
                    float f = y52Var.y0;
                    if (f < 1.0f && y52Var.x0 == null) {
                        fya fyaVar = new fya(new fo4(f));
                        y52Var.x0 = fyaVar;
                        gya gyaVar = new gya(1.0f);
                        gyaVar.a(0.55f);
                        gyaVar.b(65.0f);
                        fyaVar.m = gyaVar;
                        y52Var.x0.f(0.001f);
                        y52Var.x0.b(new q20(y52Var, (byte) 3));
                        y52Var.x0.a(new qx0(y52Var, (byte) 5));
                        y52Var.x0.h();
                        break;
                    }
                }
                break;
            case 5:
                y52Var.h1 = false;
                break;
            default:
                if (y52Var.W0 && !y52Var.W) {
                    y52Var.p0();
                    if (y52Var.X0) {
                        y52Var.q0();
                        break;
                    }
                }
                break;
        }
    }
}
