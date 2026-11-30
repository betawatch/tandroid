// default package

import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bz1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l b;
    public final /* synthetic */ gz1 c;

    public /* synthetic */ bz1(l lVar, gz1 gz1Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = gz1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gz1 gz1Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(gz1Var);
                break;
            case 1:
                lVar.removeView(gz1Var);
                break;
            case 2:
                lVar.removeView(gz1Var);
                if (lVar.a == gz1Var) {
                    lVar.a = null;
                    break;
                }
                break;
            default:
                lVar.removeView(gz1Var);
                if (lVar.b == gz1Var) {
                    lVar.b = null;
                    break;
                }
                break;
        }
    }
}
