// default package

import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class f02 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l b;
    public final /* synthetic */ k02 c;

    public /* synthetic */ f02(l lVar, k02 k02Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = k02Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k02 k02Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(k02Var);
                break;
            case 1:
                lVar.removeView(k02Var);
                break;
            case 2:
                lVar.removeView(k02Var);
                if (lVar.a == k02Var) {
                    lVar.a = null;
                    break;
                }
                break;
            default:
                lVar.removeView(k02Var);
                if (lVar.b == k02Var) {
                    lVar.b = null;
                    break;
                }
                break;
        }
    }
}
