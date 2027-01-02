// default package

import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ly1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l b;
    public final /* synthetic */ yh5 c;

    public /* synthetic */ ly1(l lVar, yh5 yh5Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = yh5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yh5 yh5Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(yh5Var);
                if (lVar.b == yh5Var) {
                    lVar.b = null;
                    break;
                }
                break;
            case 1:
                lVar.removeView(yh5Var);
                if (lVar.b == yh5Var) {
                    lVar.b = null;
                    break;
                }
                break;
            default:
                lVar.removeView(yh5Var);
                break;
        }
    }
}
