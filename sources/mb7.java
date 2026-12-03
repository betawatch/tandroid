// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class mb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yg7 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ mb7(yg7 yg7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = yg7Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        yg7 yg7Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new mb7(yg7Var, arrayList, (byte) 2));
                return;
            case 1:
                ol.d3(new mb7(yg7Var, arrayList, (byte) 3));
                return;
            case 2:
                yg7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 3:
                yg7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 4:
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    yg7Var.getNotificationCenter().k(80, arrayList.get(i));
                }
                return;
            case 5:
                break;
            case 6:
                yg7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 7:
                ol.d3(new mb7(yg7Var, arrayList, (byte) 8));
                return;
            default:
                yg7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            yg7Var.m4(yg7Var.j1(-((Long) arrayList.get(i2)).longValue()), 0L);
        }
    }
}
