// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class t97 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ef7 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ t97(ef7 ef7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ef7Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        ef7 ef7Var = this.b;
        switch (b) {
            case 0:
                hl.d3(new t97(ef7Var, arrayList, (byte) 2));
                return;
            case 1:
                hl.d3(new t97(ef7Var, arrayList, (byte) 3));
                return;
            case 2:
                ef7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 3:
                ef7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 4:
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ef7Var.getNotificationCenter().k(80, arrayList.get(i));
                }
                return;
            case 5:
                break;
            case 6:
                ef7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
            case 7:
                hl.d3(new t97(ef7Var, arrayList, (byte) 8));
                return;
            default:
                ef7Var.getNotificationsController().K(arrayList, true, false, null);
                return;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ef7Var.n4(ef7Var.j1(-((Long) arrayList.get(i2)).longValue()), 0L);
        }
    }
}
