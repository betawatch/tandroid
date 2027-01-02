// default package

import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ky1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l b;
    public final /* synthetic */ qy1 c;

    public /* synthetic */ ky1(l lVar, qy1 qy1Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = qy1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qy1 qy1Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(qy1Var);
                if (lVar.a == qy1Var) {
                    lVar.a = null;
                    break;
                }
                break;
            default:
                lVar.removeView(qy1Var);
                break;
        }
    }
}
