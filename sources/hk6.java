// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hk6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ik6 b;

    public /* synthetic */ hk6(ik6 ik6Var, byte b) {
        this.a = b;
        this.b = ik6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ik6 ik6Var = this.b;
        switch (b) {
            case 0:
                o79 o79Var = ik6Var.h;
                o79Var.getAnimatedDrawable().J(0, false, false);
                o79Var.d();
                EditTextBoldCursor editTextBoldCursor = ik6Var.b;
                editTextBoldCursor.requestFocus();
                pl.G3(editTextBoldCursor);
                break;
            default:
                ik6Var.b.requestFocus();
                break;
        }
    }
}
