// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class dk7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wp7 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ dk7(wp7 wp7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = wp7Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        ArrayList arrayList = this.c;
        wp7 wp7Var = this.b;
        switch (b) {
            case 0:
                an.h3(new dk7(wp7Var, arrayList, b2));
                return;
            case 1:
                wp7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 2:
                an.h3(new dk7(wp7Var, arrayList, (byte) 4));
                return;
            case 3:
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    wp7Var.getNotificationCenter().k(82, arrayList.get(i));
                }
                return;
            case 4:
                wp7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 5:
                break;
            case 6:
                wp7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 7:
                an.h3(new dk7(wp7Var, arrayList, (byte) 8));
                return;
            default:
                wp7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            wp7Var.u4(wp7Var.n1(-((Long) arrayList.get(i2)).longValue()), 0L);
        }
    }
}
