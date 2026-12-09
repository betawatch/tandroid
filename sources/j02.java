// default package

import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j02 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l b;
    public final /* synthetic */ n02 c;

    public /* synthetic */ j02(l lVar, n02 n02Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = n02Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n02 n02Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(n02Var);
                break;
            case 1:
                lVar.removeView(n02Var);
                break;
            case 2:
                lVar.removeView(n02Var);
                if (lVar.a == n02Var) {
                    lVar.a = null;
                    break;
                }
                break;
            default:
                lVar.removeView(n02Var);
                if (lVar.b == n02Var) {
                    lVar.b = null;
                    break;
                }
                break;
        }
    }
}
