// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class nb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ah7 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ nb7(ah7 ah7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ah7Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        ArrayList arrayList = this.c;
        ah7 ah7Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new nb7(ah7Var, arrayList, (byte) 3));
                return;
            case 1:
                ah7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 2:
                pl.e3(new nb7(ah7Var, arrayList, (byte) 4));
                return;
            case 3:
                ah7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 4:
                ah7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 5:
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ah7Var.getNotificationCenter().k(80, arrayList.get(i));
                }
                return;
            case 6:
                break;
            case 7:
                ah7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            default:
                pl.e3(new nb7(ah7Var, arrayList, b2));
                return;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ah7Var.o4(ah7Var.j1(-((Long) arrayList.get(i2)).longValue()), 0L);
        }
    }
}
