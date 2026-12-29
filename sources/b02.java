// default package

import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class b02 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l b;
    public final /* synthetic */ h02 c;

    public /* synthetic */ b02(l lVar, h02 h02Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = h02Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h02 h02Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(h02Var);
                if (lVar.a == h02Var) {
                    lVar.a = null;
                    break;
                }
                break;
            default:
                lVar.removeView(h02Var);
                break;
        }
    }
}
