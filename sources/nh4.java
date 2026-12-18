// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class nh4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xf b;

    public /* synthetic */ nh4(xf xfVar, byte b) {
        this.a = b;
        this.b = xfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xf xfVar = this.b;
        switch (b) {
            case 0:
                ((vh4) xfVar.c).a(xfVar.b, -4, (ArrayList) xfVar.d);
                break;
            case 1:
                ((vh4) xfVar.c).a(xfVar.b, -3, (ArrayList) xfVar.d);
                break;
            default:
                ((vh4) xfVar.c).a(xfVar.b, -4, (ArrayList) xfVar.d);
                break;
        }
    }
}
