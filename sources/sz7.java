// default package

import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sz7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uz7 b;

    public /* synthetic */ sz7(uz7 uz7Var, byte b) {
        this.a = b;
        this.b = uz7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uz7 uz7Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = uz7Var.n1;
                editTextBoldCursor.requestFocus();
                pl.G3(editTextBoldCursor);
                break;
            case 1:
                pya pyaVar = uz7Var.j1;
                if (pyaVar != null) {
                    pyaVar.run();
                }
                uz7Var.dismiss();
                break;
            default:
                int i = uz7Var.a;
                String str = uz7Var.h1.slug;
                HashMap hashMap = cz7.a;
                ak7 a0 = ak7.a0(i);
                a0.a.b(new fd7(a0, str, (byte) 28));
                break;
        }
    }
}
