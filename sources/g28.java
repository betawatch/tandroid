// default package

import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g28 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i28 b;

    public /* synthetic */ g28(i28 i28Var, byte b) {
        this.a = b;
        this.b = i28Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i28 i28Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = i28Var.q1;
                editTextBoldCursor.requestFocus();
                nm.J3(editTextBoldCursor);
                break;
            case 1:
                lza lzaVar = i28Var.m1;
                if (lzaVar != null) {
                    lzaVar.run();
                }
                i28Var.dismiss();
                break;
            default:
                int i = i28Var.a;
                String str = i28Var.k1.slug;
                HashMap hashMap = l18.a;
                xl7 b0 = xl7.b0(i);
                b0.a.b(new yj7(b0, str, (byte) 11));
                break;
        }
    }
}
