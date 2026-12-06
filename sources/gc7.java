// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class gc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qh7 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ gc7(qh7 qh7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = qh7Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        qh7 qh7Var = this.b;
        switch (b) {
            case 0:
                ul.e3(new gc7(qh7Var, arrayList, (byte) 2));
                return;
            case 1:
                ul.e3(new gc7(qh7Var, arrayList, (byte) 4));
                return;
            case 2:
                qh7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 3:
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    qh7Var.getNotificationCenter().k(82, arrayList.get(i));
                }
                return;
            case 4:
                qh7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 5:
                break;
            case 6:
                qh7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 7:
                ul.e3(new gc7(qh7Var, arrayList, (byte) 8));
                return;
            default:
                qh7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            qh7Var.o4(qh7Var.j1(-((Long) arrayList.get(i2)).longValue()), 0L);
        }
    }
}
