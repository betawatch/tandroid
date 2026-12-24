// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class el7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pq7 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ el7(pq7 pq7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = pq7Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        ArrayList arrayList = this.c;
        pq7 pq7Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new el7(pq7Var, arrayList, (byte) 3));
                return;
            case 1:
                pq7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 2:
                cn.g3(new el7(pq7Var, arrayList, (byte) 6));
                return;
            case 3:
                pq7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 4:
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    pq7Var.getNotificationCenter().k(82, arrayList.get(i));
                }
                return;
            case 5:
                break;
            case 6:
                pq7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 7:
                pq7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            default:
                cn.g3(new el7(pq7Var, arrayList, b2));
                return;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            pq7Var.s4(pq7Var.m1(-((Long) arrayList.get(i2)).longValue()), 0L);
        }
    }
}
