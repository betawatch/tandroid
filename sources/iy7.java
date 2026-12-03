// default package

import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iy7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ly7 b;

    public /* synthetic */ iy7(ly7 ly7Var, byte b) {
        this.a = b;
        this.b = ly7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ly7 ly7Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = ly7Var.n1;
                editTextBoldCursor.requestFocus();
                ol.F3(editTextBoldCursor);
                break;
            case 1:
                axa axaVar = ly7Var.j1;
                if (axaVar != null) {
                    axaVar.run();
                }
                ly7Var.dismiss();
                break;
            default:
                int i = ly7Var.a;
                String str = ly7Var.h1.slug;
                HashMap hashMap = sx7.a;
                oj7 a0 = oj7.a0(i);
                a0.a.c(new vc7(a0, str, (byte) 24));
                break;
        }
    }
}
