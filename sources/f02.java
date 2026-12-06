// default package

import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class f02 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l b;
    public final /* synthetic */ j02 c;

    public /* synthetic */ f02(l lVar, j02 j02Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = j02Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j02 j02Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(j02Var);
                break;
            case 1:
                lVar.removeView(j02Var);
                break;
            case 2:
                lVar.removeView(j02Var);
                if (lVar.a == j02Var) {
                    lVar.a = null;
                    break;
                }
                break;
            default:
                lVar.removeView(j02Var);
                if (lVar.b == j02Var) {
                    lVar.b = null;
                    break;
                }
                break;
        }
    }
}
