// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class ina implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wpa b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ ina(wpa wpaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = wpaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        wpa wpaVar = this.b;
        switch (b) {
            case 0:
                wpaVar.getMessagesController().y3(arrayList, j);
                break;
            case 1:
                wpaVar.getMessagesController().y3(arrayList, j);
                break;
            default:
                wpaVar.getMessagesController().y3(arrayList, j);
                break;
        }
    }
}
