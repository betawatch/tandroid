// default package

import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sx7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vx7 b;

    public /* synthetic */ sx7(vx7 vx7Var, byte b) {
        this.a = b;
        this.b = vx7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vx7 vx7Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = vx7Var.n1;
                editTextBoldCursor.requestFocus();
                gl.F3(editTextBoldCursor);
                break;
            case 1:
                hwa hwaVar = vx7Var.j1;
                if (hwaVar != null) {
                    hwaVar.run();
                }
                vx7Var.dismiss();
                break;
            default:
                int i = vx7Var.a;
                String str = vx7Var.h1.slug;
                HashMap hashMap = cx7.a;
                vi7 a0 = vi7.a0(i);
                a0.a.c(new dc7(a0, str, (byte) 23));
                break;
        }
    }
}
