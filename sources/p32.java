// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class p32 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w32 b;

    public /* synthetic */ p32(w32 w32Var, byte b) {
        this.a = b;
        this.b = w32Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w32 w32Var = this.b;
        switch (b) {
            case 0:
                if (w32Var.Z0 && !w32Var.c0) {
                    w32Var.q0();
                    if (w32Var.a1) {
                        w32Var.r0();
                        break;
                    }
                }
                break;
            case 1:
                if (!w32Var.E0) {
                    w32Var.D0.setVisibility(4);
                    break;
                }
                break;
            case 2:
                w32Var.o0();
                break;
            case 3:
                EditTextBoldCursor editTextBoldCursor = w32Var.k0;
                f12 f12Var = w32Var.d;
                if (!w32Var.c0 && !w32Var.b1 && !f12Var.Q && w32Var.Z0 && w32Var.h1 == null && editTextBoldCursor.hasFocus() && w32Var.isShown()) {
                    f12Var.v(editTextBoldCursor);
                    break;
                }
                break;
            case 4:
                if (!w32Var.c0 && w32Var.Z0 && w32Var.isShown()) {
                    w32Var.r0();
                    break;
                }
                break;
            case 5:
                if (!w32Var.c0) {
                    float f = w32Var.B0;
                    if (f < 1.0f && w32Var.A0 == null) {
                        eoa eoaVar = new eoa(new jl4(f));
                        w32Var.A0 = eoaVar;
                        foa foaVar = new foa(1.0f);
                        foaVar.a(0.55f);
                        foaVar.b(65.0f);
                        eoaVar.m = foaVar;
                        w32Var.A0.f(0.001f);
                        w32Var.A0.b(new d30(w32Var, (byte) 3));
                        w32Var.A0.a(new jx0(w32Var, (byte) 5));
                        w32Var.A0.h();
                        break;
                    }
                }
                break;
            default:
                w32Var.k1 = false;
                break;
        }
    }
}
