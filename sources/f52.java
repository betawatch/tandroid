// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f52 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q52 b;

    public /* synthetic */ f52(q52 q52Var, byte b) {
        this.a = b;
        this.b = q52Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q52 q52Var = this.b;
        switch (b) {
            case 0:
                if (!q52Var.B0) {
                    q52Var.A0.setVisibility(4);
                    break;
                }
                break;
            case 1:
                q52Var.n0();
                break;
            case 2:
                EditTextBoldCursor editTextBoldCursor = q52Var.h0;
                x22 x22Var = q52Var.d;
                if (!q52Var.W && !q52Var.Y0 && !x22Var.N && q52Var.W0 && q52Var.e1 == null && editTextBoldCursor.hasFocus() && q52Var.isShown()) {
                    x22Var.v(editTextBoldCursor);
                    break;
                }
                break;
            case 3:
                if (!q52Var.W && q52Var.W0 && q52Var.isShown()) {
                    q52Var.q0();
                    break;
                }
                break;
            case 4:
                if (!q52Var.W) {
                    float f = q52Var.y0;
                    if (f < 1.0f && q52Var.x0 == null) {
                        nva nvaVar = new nva(new qn4(f));
                        q52Var.x0 = nvaVar;
                        ova ovaVar = new ova(1.0f);
                        ovaVar.a(0.55f);
                        ovaVar.b(65.0f);
                        nvaVar.m = ovaVar;
                        q52Var.x0.f(0.001f);
                        q52Var.x0.b(new g20(q52Var, (byte) 3));
                        q52Var.x0.a(new gx0(q52Var, (byte) 5));
                        q52Var.x0.h();
                        break;
                    }
                }
                break;
            case 5:
                q52Var.h1 = false;
                break;
            default:
                if (q52Var.W0 && !q52Var.W) {
                    q52Var.p0();
                    if (q52Var.X0) {
                        q52Var.q0();
                        break;
                    }
                }
                break;
        }
    }
}
