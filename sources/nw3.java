// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class nw3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yvc b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ nw3(yvc yvcVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = yvcVar;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        yvc yvcVar = this.b;
        switch (b) {
            case 0:
                yvcVar.a(arrayList);
                break;
            default:
                if (yvcVar != null) {
                    yvcVar.a(arrayList);
                    break;
                }
                break;
        }
    }
}
