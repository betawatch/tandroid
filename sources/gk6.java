// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class gk6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hk6 b;

    public /* synthetic */ gk6(hk6 hk6Var, byte b) {
        this.a = b;
        this.b = hk6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hk6 hk6Var = this.b;
        switch (b) {
            case 0:
                o79 o79Var = hk6Var.h;
                o79Var.getAnimatedDrawable().I(0, false, false);
                o79Var.d();
                EditTextBoldCursor editTextBoldCursor = hk6Var.b;
                editTextBoldCursor.requestFocus();
                ol.F3(editTextBoldCursor);
                break;
            default:
                hk6Var.b.requestFocus();
                break;
        }
    }
}
