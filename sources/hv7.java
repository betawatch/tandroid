// default package

import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hv7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kv7 b;

    public /* synthetic */ hv7(kv7 kv7Var, byte b) {
        this.a = b;
        this.b = kv7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kv7 kv7Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = kv7Var.r1;
                editTextBoldCursor.requestFocus();
                gl.F3(editTextBoldCursor);
                break;
            case 1:
                vta vtaVar = kv7Var.n1;
                if (vtaVar != null) {
                    vtaVar.run();
                }
                kv7Var.dismiss();
                break;
            default:
                int i = kv7Var.a;
                String str = kv7Var.l1.slug;
                HashMap hashMap = qu7.a;
                rg7 a0 = rg7.a0(i);
                a0.a.c(new aa7(a0, str, (byte) 23));
                break;
        }
    }
}
