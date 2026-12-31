// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ik6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kk6 b;

    public /* synthetic */ ik6(kk6 kk6Var, byte b) {
        this.a = b;
        this.b = kk6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kk6 kk6Var = this.b;
        switch (b) {
            case 0:
                d79 d79Var = kk6Var.h;
                d79Var.getAnimatedDrawable().J(0, false, false);
                d79Var.d();
                EditTextBoldCursor editTextBoldCursor = kk6Var.b;
                editTextBoldCursor.requestFocus();
                pm.J3(editTextBoldCursor);
                break;
            default:
                kk6Var.b.requestFocus();
                break;
        }
    }
}
