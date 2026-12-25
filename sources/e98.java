// default package

import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class e98 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g98 b;

    public /* synthetic */ e98(g98 g98Var, byte b) {
        this.a = b;
        this.b = g98Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g98 g98Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = g98Var.q1;
                editTextBoldCursor.requestFocus();
                cn.I3(editTextBoldCursor);
                break;
            case 1:
                u9b u9bVar = g98Var.m1;
                if (u9bVar != null) {
                    u9bVar.run();
                }
                g98Var.dismiss();
                break;
            default:
                int i = g98Var.a;
                String str = g98Var.k1.slug;
                HashMap hashMap = j88.a;
                qs7 a0 = qs7.a0(i);
                a0.a.b(new wq7(a0, str, (byte) 11));
                break;
        }
    }
}
