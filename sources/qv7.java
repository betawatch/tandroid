// default package

import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qv7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tv7 b;

    public /* synthetic */ qv7(tv7 tv7Var, byte b) {
        this.a = b;
        this.b = tv7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tv7 tv7Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = tv7Var.r1;
                editTextBoldCursor.requestFocus();
                hm.E3(editTextBoldCursor);
                break;
            case 1:
                eua euaVar = tv7Var.n1;
                if (euaVar != null) {
                    euaVar.run();
                }
                tv7Var.dismiss();
                break;
            default:
                int i = tv7Var.a;
                String str = tv7Var.l1.slug;
                HashMap hashMap = av7.a;
                nh7 a0 = nh7.a0(i);
                a0.a.c(new sa7(a0, str, (byte) 24));
                break;
        }
    }
}
