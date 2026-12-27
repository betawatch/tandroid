// default package

import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v12 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l b;
    public final /* synthetic */ b22 c;

    public /* synthetic */ v12(l lVar, b22 b22Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = b22Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b22 b22Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(b22Var);
                if (lVar.a == b22Var) {
                    lVar.a = null;
                    break;
                }
                break;
            default:
                lVar.removeView(b22Var);
                break;
        }
    }
}
