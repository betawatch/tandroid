// default package

import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class a02 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l b;
    public final /* synthetic */ e02 c;

    public /* synthetic */ a02(l lVar, e02 e02Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = e02Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e02 e02Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(e02Var);
                break;
            case 1:
                lVar.removeView(e02Var);
                break;
            case 2:
                lVar.removeView(e02Var);
                if (lVar.a == e02Var) {
                    lVar.a = null;
                    break;
                }
                break;
            default:
                lVar.removeView(e02Var);
                if (lVar.b == e02Var) {
                    lVar.b = null;
                    break;
                }
                break;
        }
    }
}
