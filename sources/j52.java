// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j52 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u52 b;

    public /* synthetic */ j52(u52 u52Var, byte b) {
        this.a = b;
        this.b = u52Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u52 u52Var = this.b;
        switch (b) {
            case 0:
                if (!u52Var.B0) {
                    u52Var.A0.setVisibility(4);
                    break;
                }
                break;
            case 1:
                u52Var.o0();
                break;
            case 2:
                EditTextBoldCursor editTextBoldCursor = u52Var.h0;
                b32 b32Var = u52Var.d;
                if (!u52Var.W && !u52Var.Y0 && !b32Var.N && u52Var.W0 && u52Var.e1 == null && editTextBoldCursor.hasFocus() && u52Var.isShown()) {
                    b32Var.w(editTextBoldCursor);
                    break;
                }
                break;
            case 3:
                if (!u52Var.W && u52Var.W0 && u52Var.isShown()) {
                    u52Var.r0();
                    break;
                }
                break;
            case 4:
                if (!u52Var.W) {
                    float f = u52Var.y0;
                    if (f < 1.0f && u52Var.x0 == null) {
                        pza pzaVar = new pza(new vo4(f));
                        u52Var.x0 = pzaVar;
                        qza qzaVar = new qza(1.0f);
                        qzaVar.a(0.55f);
                        qzaVar.b(65.0f);
                        pzaVar.m = qzaVar;
                        u52Var.x0.f(0.001f);
                        u52Var.x0.b(new p20(u52Var, (byte) 3));
                        u52Var.x0.a(new qx0(u52Var, (byte) 5));
                        u52Var.x0.h();
                        break;
                    }
                }
                break;
            case 5:
                u52Var.h1 = false;
                break;
            default:
                if (u52Var.W0 && !u52Var.W) {
                    u52Var.q0();
                    if (u52Var.X0) {
                        u52Var.r0();
                        break;
                    }
                }
                break;
        }
    }
}
