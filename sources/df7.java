// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class df7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pk7 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ df7(pk7 pk7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = pk7Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        ArrayList arrayList = this.c;
        pk7 pk7Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new df7(pk7Var, arrayList, (byte) 3));
                return;
            case 1:
                pk7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 2:
                bm.g3(new df7(pk7Var, arrayList, (byte) 6));
                return;
            case 3:
                pk7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 4:
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    pk7Var.getNotificationCenter().k(82, arrayList.get(i));
                }
                return;
            case 5:
                break;
            case 6:
                pk7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 7:
                pk7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            default:
                bm.g3(new df7(pk7Var, arrayList, b2));
                return;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            pk7Var.q4(pk7Var.l1(-((Long) arrayList.get(i2)).longValue()), 0L);
        }
    }
}
