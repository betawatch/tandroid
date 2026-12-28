// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class pd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gj7 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ pd7(gj7 gj7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = gj7Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        gj7 gj7Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new pd7(gj7Var, arrayList, (byte) 2));
                return;
            case 1:
                nm.h3(new pd7(gj7Var, arrayList, (byte) 4));
                return;
            case 2:
                gj7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 3:
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    gj7Var.getNotificationCenter().k(82, arrayList.get(i));
                }
                return;
            case 4:
                gj7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 5:
                break;
            case 6:
                gj7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 7:
                nm.h3(new pd7(gj7Var, arrayList, (byte) 8));
                return;
            default:
                gj7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            gj7Var.u4(gj7Var.n1(-((Long) arrayList.get(i2)).longValue()), 0L);
        }
    }
}
