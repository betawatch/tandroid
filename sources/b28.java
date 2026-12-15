// default package

import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b28 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d28 b;

    public /* synthetic */ b28(d28 d28Var, byte b) {
        this.a = b;
        this.b = d28Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d28 d28Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = d28Var.n1;
                editTextBoldCursor.requestFocus();
                bm.H3(editTextBoldCursor);
                break;
            case 1:
                d1b d1bVar = d28Var.j1;
                if (d1bVar != null) {
                    d1bVar.run();
                }
                d28Var.dismiss();
                break;
            default:
                int i = d28Var.a;
                String str = d28Var.h1.slug;
                HashMap hashMap = g18.a;
                cm7 a0 = cm7.a0(i);
                a0.a.b(new il7(a0, str, (byte) 1));
                break;
        }
    }
}
