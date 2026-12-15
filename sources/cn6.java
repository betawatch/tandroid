// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cn6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dn6 b;

    public /* synthetic */ cn6(dn6 dn6Var, byte b) {
        this.a = b;
        this.b = dn6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dn6 dn6Var = this.b;
        switch (b) {
            case 0:
                jb9 jb9Var = dn6Var.h;
                jb9Var.getAnimatedDrawable().J(0, false, false);
                jb9Var.d();
                EditTextBoldCursor editTextBoldCursor = dn6Var.b;
                editTextBoldCursor.requestFocus();
                bm.H3(editTextBoldCursor);
                break;
            default:
                dn6Var.b.requestFocus();
                break;
        }
    }
}
