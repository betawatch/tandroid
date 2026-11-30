// default package

import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ow7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rw7 b;

    public /* synthetic */ ow7(rw7 rw7Var, byte b) {
        this.a = b;
        this.b = rw7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rw7 rw7Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = rw7Var.r1;
                editTextBoldCursor.requestFocus();
                hl.F3(editTextBoldCursor);
                break;
            case 1:
                dva dvaVar = rw7Var.n1;
                if (dvaVar != null) {
                    dvaVar.run();
                }
                rw7Var.dismiss();
                break;
            default:
                int i = rw7Var.a;
                String str = rw7Var.l1.slug;
                HashMap hashMap = yv7.a;
                uh7 a0 = uh7.a0(i);
                a0.a.c(new ya7(a0, str, (byte) 24));
                break;
        }
    }
}
