// default package

import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class c02 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l b;
    public final /* synthetic */ an5 c;

    public /* synthetic */ c02(l lVar, an5 an5Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = an5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        an5 an5Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(an5Var);
                if (lVar.b == an5Var) {
                    lVar.b = null;
                    break;
                }
                break;
            case 1:
                lVar.removeView(an5Var);
                if (lVar.b == an5Var) {
                    lVar.b = null;
                    break;
                }
                break;
            default:
                lVar.removeView(an5Var);
                break;
        }
    }
}
