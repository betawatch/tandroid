// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class cdb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ddb b;

    public /* synthetic */ cdb(ddb ddbVar, byte b) {
        this.a = b;
        this.b = ddbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        ddb ddbVar = this.b;
        switch (b) {
            case 0:
                ddbVar.r = false;
                ddbVar.invalidate();
                ddbVar.a();
                ddbVar.c();
                break;
            case 1:
                ddbVar.invalidate();
                break;
            default:
                ddbVar.setMessageCell(null);
                ArrayList arrayList = ddbVar.N;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((bi9) obj).y(true);
                }
                arrayList.clear();
                break;
        }
    }
}
