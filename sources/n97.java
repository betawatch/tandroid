// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class n97 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ye7 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ n97(ye7 ye7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ye7Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        ye7 ye7Var = this.b;
        switch (b) {
            case 0:
                hm.c3(new n97(ye7Var, arrayList, (byte) 2));
                return;
            case 1:
                hm.c3(new n97(ye7Var, arrayList, (byte) 3));
                return;
            case 2:
                ye7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 3:
                ye7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 4:
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ye7Var.getNotificationCenter().k(80, arrayList.get(i));
                }
                return;
            case 5:
                break;
            case 6:
                ye7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 7:
                hm.c3(new n97(ye7Var, arrayList, (byte) 8));
                return;
            default:
                ye7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ye7Var.o4(ye7Var.k1(-((Long) arrayList.get(i2)).longValue()), 0L);
        }
    }
}
