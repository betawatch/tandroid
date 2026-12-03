// default package

import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class jy7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ my7 b;

    public /* synthetic */ jy7(my7 my7Var, byte b) {
        this.a = b;
        this.b = my7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        my7 my7Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = my7Var.n1;
                editTextBoldCursor.requestFocus();
                ol.F3(editTextBoldCursor);
                break;
            case 1:
                bxa bxaVar = my7Var.j1;
                if (bxaVar != null) {
                    bxaVar.run();
                }
                my7Var.dismiss();
                break;
            default:
                int i = my7Var.a;
                String str = my7Var.h1.slug;
                HashMap hashMap = tx7.a;
                pj7 a0 = pj7.a0(i);
                a0.a.c(new wc7(a0, str, (byte) 24));
                break;
        }
    }
}
