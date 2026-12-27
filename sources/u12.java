// default package

import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u12 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l b;
    public final /* synthetic */ a22 c;

    public /* synthetic */ u12(l lVar, a22 a22Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = a22Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a22 a22Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(a22Var);
                if (lVar.a == a22Var) {
                    lVar.a = null;
                    break;
                }
                break;
            default:
                lVar.removeView(a22Var);
                break;
        }
    }
}
