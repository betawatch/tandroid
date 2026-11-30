// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f42 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m42 b;

    public /* synthetic */ f42(m42 m42Var, byte b) {
        this.a = b;
        this.b = m42Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 4;
        m42 m42Var = this.b;
        switch (b) {
            case 0:
                m42Var.Z();
                break;
            case 1:
                EditTextBoldCursor editTextBoldCursor = m42Var.T;
                if (!m42Var.L && !m42Var.O0 && !m42Var.b.J && m42Var.M0 && m42Var.U0 == null && editTextBoldCursor.hasFocus() && m42Var.isShown()) {
                    hl.F3(editTextBoldCursor);
                    break;
                }
                break;
            case 2:
                if (!m42Var.L && m42Var.M0 && m42Var.isShown()) {
                    m42Var.c0();
                    break;
                }
                break;
            case 3:
                if (!m42Var.L) {
                    float f = m42Var.n0;
                    if (f < 1.0f && m42Var.m0 == null) {
                        pta ptaVar = new pta(new yl4(f));
                        m42Var.m0 = ptaVar;
                        qta qtaVar = new qta(1.0f);
                        qtaVar.a(0.55f);
                        qtaVar.b(65.0f);
                        ptaVar.m = qtaVar;
                        m42Var.m0.f(0.001f);
                        m42Var.m0.b(new h10(m42Var, b2));
                        m42Var.m0.a(new iw0(m42Var, b2));
                        m42Var.m0.h();
                        break;
                    }
                }
                break;
            case 4:
                if (m42Var.M0 && !m42Var.L) {
                    m42Var.b0();
                    if (m42Var.N0) {
                        m42Var.c0();
                        break;
                    }
                }
                break;
            default:
                if (!m42Var.q0) {
                    m42Var.p0.setVisibility(4);
                    break;
                }
                break;
        }
    }
}
