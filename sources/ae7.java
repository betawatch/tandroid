// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ae7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mj7 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ ae7(mj7 mj7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = mj7Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        mj7 mj7Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new ae7(mj7Var, arrayList, (byte) 2));
                return;
            case 1:
                bm.f3(new ae7(mj7Var, arrayList, (byte) 4));
                return;
            case 2:
                mj7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 3:
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    mj7Var.getNotificationCenter().k(82, arrayList.get(i));
                }
                return;
            case 4:
                mj7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 5:
                break;
            case 6:
                mj7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 7:
                bm.f3(new ae7(mj7Var, arrayList, (byte) 8));
                return;
            default:
                mj7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            mj7Var.o4(mj7Var.j1(-((Long) arrayList.get(i2)).longValue()), 0L);
        }
    }
}
