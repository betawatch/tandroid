// default package

import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b02 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l b;
    public final /* synthetic */ f02 c;

    public /* synthetic */ b02(l lVar, f02 f02Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = f02Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f02 f02Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(f02Var);
                break;
            case 1:
                lVar.removeView(f02Var);
                break;
            case 2:
                lVar.removeView(f02Var);
                if (lVar.a == f02Var) {
                    lVar.a = null;
                    break;
                }
                break;
            default:
                lVar.removeView(f02Var);
                if (lVar.b == f02Var) {
                    lVar.b = null;
                    break;
                }
                break;
        }
    }
}
