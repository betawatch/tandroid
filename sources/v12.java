// default package

import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v12 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l b;
    public final /* synthetic */ ls5 c;

    public /* synthetic */ v12(l lVar, ls5 ls5Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = ls5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ls5 ls5Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(ls5Var);
                if (lVar.b == ls5Var) {
                    lVar.b = null;
                    break;
                }
                break;
            case 1:
                lVar.removeView(ls5Var);
                if (lVar.b == ls5Var) {
                    lVar.b = null;
                    break;
                }
                break;
            default:
                lVar.removeView(ls5Var);
                break;
        }
    }
}
