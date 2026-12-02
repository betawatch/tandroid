// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class nb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zg7 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ nb7(zg7 zg7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = zg7Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        zg7 zg7Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new nb7(zg7Var, arrayList, (byte) 2));
                return;
            case 1:
                ol.d3(new nb7(zg7Var, arrayList, (byte) 3));
                return;
            case 2:
                zg7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 3:
                zg7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 4:
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    zg7Var.getNotificationCenter().k(80, arrayList.get(i));
                }
                return;
            case 5:
                break;
            case 6:
                zg7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 7:
                ol.d3(new nb7(zg7Var, arrayList, (byte) 8));
                return;
            default:
                zg7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            zg7Var.m4(zg7Var.j1(-((Long) arrayList.get(i2)).longValue()), 0L);
        }
    }
}
