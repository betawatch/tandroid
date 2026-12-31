// default package

import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class pz7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qz7 b;

    public /* synthetic */ pz7(qz7 qz7Var, byte b) {
        this.a = b;
        this.b = qz7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qz7 qz7Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = qz7Var.q1;
                editTextBoldCursor.requestFocus();
                pm.J3(editTextBoldCursor);
                break;
            case 1:
                rua ruaVar = qz7Var.m1;
                if (ruaVar != null) {
                    ruaVar.run();
                }
                qz7Var.dismiss();
                break;
            default:
                int i = qz7Var.a;
                String str = qz7Var.k1.slug;
                HashMap hashMap = uy7.a;
                wi7 c0 = wi7.c0(i);
                c0.a.b(new zf7(c0, str, (byte) 14));
                break;
        }
    }
}
