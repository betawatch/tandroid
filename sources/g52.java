// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class g52 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n52 b;

    public /* synthetic */ g52(n52 n52Var, byte b) {
        this.a = b;
        this.b = n52Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n52 n52Var = this.b;
        switch (b) {
            case 0:
                if (n52Var.Z0 && !n52Var.c0) {
                    n52Var.q0();
                    if (n52Var.a1) {
                        n52Var.r0();
                        break;
                    }
                }
                break;
            case 1:
                if (!n52Var.E0) {
                    n52Var.D0.setVisibility(4);
                    break;
                }
                break;
            case 2:
                n52Var.o0();
                break;
            case 3:
                EditTextBoldCursor editTextBoldCursor = n52Var.k0;
                w22 w22Var = n52Var.d;
                if (!n52Var.c0 && !n52Var.b1 && !w22Var.Q && n52Var.Z0 && n52Var.h1 == null && editTextBoldCursor.hasFocus() && n52Var.isShown()) {
                    w22Var.v(editTextBoldCursor);
                    break;
                }
                break;
            case 4:
                if (!n52Var.c0 && n52Var.Z0 && n52Var.isShown()) {
                    n52Var.r0();
                    break;
                }
                break;
            case 5:
                if (!n52Var.c0) {
                    float f = n52Var.B0;
                    if (f < 1.0f && n52Var.A0 == null) {
                        sza szaVar = new sza(new pp4(f));
                        n52Var.A0 = szaVar;
                        tza tzaVar = new tza(1.0f);
                        tzaVar.a(0.55f);
                        tzaVar.b(65.0f);
                        szaVar.m = tzaVar;
                        n52Var.A0.f(0.001f);
                        n52Var.A0.b(new j30(n52Var, (byte) 3));
                        n52Var.A0.a(new yx0(n52Var, (byte) 5));
                        n52Var.A0.h();
                        break;
                    }
                }
                break;
            default:
                n52Var.k1 = false;
                break;
        }
    }
}
