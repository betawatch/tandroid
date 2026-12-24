// default package

import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c22 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l b;
    public final /* synthetic */ i22 c;

    public /* synthetic */ c22(l lVar, i22 i22Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = i22Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i22 i22Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(i22Var);
                if (lVar.a == i22Var) {
                    lVar.a = null;
                    break;
                }
                break;
            default:
                lVar.removeView(i22Var);
                break;
        }
    }
}
