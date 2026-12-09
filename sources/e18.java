// default package

import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e18 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g18 b;

    public /* synthetic */ e18(g18 g18Var, byte b) {
        this.a = b;
        this.b = g18Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g18 g18Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = g18Var.n1;
                editTextBoldCursor.requestFocus();
                bm.H3(editTextBoldCursor);
                break;
            case 1:
                tza tzaVar = g18Var.j1;
                if (tzaVar != null) {
                    tzaVar.run();
                }
                g18Var.dismiss();
                break;
            default:
                int i = g18Var.a;
                String str = g18Var.h1.slug;
                HashMap hashMap = o08.a;
                ml7 a0 = ml7.a0(i);
                a0.a.b(new sk7(a0, str, (byte) 1));
                break;
        }
    }
}
