// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class ce7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oj7 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ ce7(oj7 oj7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = oj7Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        oj7 oj7Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new ce7(oj7Var, arrayList, (byte) 2));
                return;
            case 1:
                bm.f3(new ce7(oj7Var, arrayList, (byte) 4));
                return;
            case 2:
                oj7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 3:
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    oj7Var.getNotificationCenter().k(82, arrayList.get(i));
                }
                return;
            case 4:
                oj7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 5:
                break;
            case 6:
                oj7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 7:
                bm.f3(new ce7(oj7Var, arrayList, (byte) 8));
                return;
            default:
                oj7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            oj7Var.o4(oj7Var.j1(-((Long) arrayList.get(i2)).longValue()), 0L);
        }
    }
}
