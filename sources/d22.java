// default package

import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d22 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l b;
    public final /* synthetic */ ws5 c;

    public /* synthetic */ d22(l lVar, ws5 ws5Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = ws5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ws5 ws5Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(ws5Var);
                if (lVar.b == ws5Var) {
                    lVar.b = null;
                    break;
                }
                break;
            case 1:
                lVar.removeView(ws5Var);
                if (lVar.b == ws5Var) {
                    lVar.b = null;
                    break;
                }
                break;
            default:
                lVar.removeView(ws5Var);
                break;
        }
    }
}
