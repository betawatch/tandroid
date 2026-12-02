// default package

import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tx7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wx7 b;

    public /* synthetic */ tx7(wx7 wx7Var, byte b) {
        this.a = b;
        this.b = wx7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wx7 wx7Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = wx7Var.n1;
                editTextBoldCursor.requestFocus();
                gl.F3(editTextBoldCursor);
                break;
            case 1:
                iwa iwaVar = wx7Var.j1;
                if (iwaVar != null) {
                    iwaVar.run();
                }
                wx7Var.dismiss();
                break;
            default:
                int i = wx7Var.a;
                String str = wx7Var.h1.slug;
                HashMap hashMap = dx7.a;
                vi7 a0 = vi7.a0(i);
                a0.a.c(new dc7(a0, str, (byte) 24));
                break;
        }
    }
}
