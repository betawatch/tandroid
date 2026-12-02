// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e52 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p52 b;

    public /* synthetic */ e52(p52 p52Var, byte b) {
        this.a = b;
        this.b = p52Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p52 p52Var = this.b;
        switch (b) {
            case 0:
                if (!p52Var.B0) {
                    p52Var.A0.setVisibility(4);
                    break;
                }
                break;
            case 1:
                p52Var.n0();
                break;
            case 2:
                EditTextBoldCursor editTextBoldCursor = p52Var.h0;
                w22 w22Var = p52Var.d;
                if (!p52Var.W && !p52Var.Y0 && !w22Var.N && p52Var.W0 && p52Var.e1 == null && editTextBoldCursor.hasFocus() && p52Var.isShown()) {
                    w22Var.v(editTextBoldCursor);
                    break;
                }
                break;
            case 3:
                if (!p52Var.W && p52Var.W0 && p52Var.isShown()) {
                    p52Var.q0();
                    break;
                }
                break;
            case 4:
                if (!p52Var.W) {
                    float f = p52Var.y0;
                    if (f < 1.0f && p52Var.x0 == null) {
                        nva nvaVar = new nva(new pn4(f));
                        p52Var.x0 = nvaVar;
                        ova ovaVar = new ova(1.0f);
                        ovaVar.a(0.55f);
                        ovaVar.b(65.0f);
                        nvaVar.m = ovaVar;
                        p52Var.x0.f(0.001f);
                        p52Var.x0.b(new f20(p52Var, (byte) 3));
                        p52Var.x0.a(new fx0(p52Var, (byte) 5));
                        p52Var.x0.h();
                        break;
                    }
                }
                break;
            case 5:
                p52Var.h1 = false;
                break;
            default:
                if (p52Var.W0 && !p52Var.W) {
                    p52Var.p0();
                    if (p52Var.X0) {
                        p52Var.q0();
                        break;
                    }
                }
                break;
        }
    }
}
