// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class sj7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ep7 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ sj7(ep7 ep7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ep7Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
                cm.f3(new sj7(ep7Var, arrayList, (byte) 2));
                return;
            case 1:
                cm.f3(new sj7(ep7Var, arrayList, (byte) 4));
                return;
            case 2:
                ep7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 3:
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ep7Var.getNotificationCenter().k(82, arrayList.get(i));
                }
                return;
            case 4:
                ep7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 5:
                break;
            case 6:
                ep7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 7:
                cm.f3(new sj7(ep7Var, arrayList, (byte) 8));
                return;
            default:
                ep7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ep7Var.o4(ep7Var.j1(-((Long) arrayList.get(i2)).longValue()), 0L);
        }
    }
}
