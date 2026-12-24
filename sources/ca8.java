// default package

import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ca8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ea8 b;

    public /* synthetic */ ca8(ea8 ea8Var, byte b) {
        this.a = b;
        this.b = ea8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ea8 ea8Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = ea8Var.q1;
                editTextBoldCursor.requestFocus();
                cn.I3(editTextBoldCursor);
                break;
            case 1:
                tab tabVar = ea8Var.m1;
                if (tabVar != null) {
                    tabVar.run();
                }
                ea8Var.dismiss();
                break;
            default:
                int i = ea8Var.a;
                String str = ea8Var.k1.slug;
                HashMap hashMap = g98.a;
                et7 a0 = et7.a0(i);
                a0.a.b(new ar7(a0, str, (byte) 12));
                break;
        }
    }
}
