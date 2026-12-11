// default package

import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class t08 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v08 b;

    public /* synthetic */ t08(v08 v08Var, byte b) {
        this.a = b;
        this.b = v08Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v08 v08Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = v08Var.n1;
                editTextBoldCursor.requestFocus();
                am.H3(editTextBoldCursor);
                break;
            case 1:
                nza nzaVar = v08Var.j1;
                if (nzaVar != null) {
                    nzaVar.run();
                }
                v08Var.dismiss();
                break;
            default:
                int i = v08Var.a;
                String str = v08Var.h1.slug;
                HashMap hashMap = b08.a;
                zk7 a0 = zk7.a0(i);
                a0.a.b(new fk7(a0, str, (byte) 1));
                break;
        }
    }
}
