// default package

import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o38 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q38 b;

    public /* synthetic */ o38(q38 q38Var, byte b) {
        this.a = b;
        this.b = q38Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q38 q38Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = q38Var.n1;
                editTextBoldCursor.requestFocus();
                bm.I3(editTextBoldCursor);
                break;
            case 1:
                y2b y2bVar = q38Var.j1;
                if (y2bVar != null) {
                    y2bVar.run();
                }
                q38Var.dismiss();
                break;
            default:
                int i = q38Var.a;
                String str = q38Var.h1.slug;
                HashMap hashMap = t28.a;
                en7 a0 = en7.a0(i);
                a0.a.b(new im7(a0, str, (byte) 3));
                break;
        }
    }
}
