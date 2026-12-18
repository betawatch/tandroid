// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pn3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qn3 b;
    public final /* synthetic */ View c;

    public /* synthetic */ pn3(qn3 qn3Var, View view, byte b) {
        this.a = b;
        this.b = qn3Var;
        this.c = view;
    }

    public final void a(boolean z) {
        byte b = this.a;
        View view = this.c;
        qn3 qn3Var = this.b;
        switch (b) {
            case 0:
                if (view instanceof yl3) {
                    qn3Var.S0.I0.i((yl3) view, false);
                    if (z) {
                        cm.g3(new vc((byte) 28), 500L);
                        break;
                    }
                }
                break;
            default:
                if (view instanceof yl3) {
                    qn3Var.S0.I0.i((yl3) view, false);
                    if (z) {
                        cm.g3(new vc((byte) 28), 500L);
                        break;
                    }
                }
                break;
        }
    }
}
