// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class ta7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gg7 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ ta7(gg7 gg7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = gg7Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        ArrayList arrayList = this.c;
        gg7 gg7Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new ta7(gg7Var, arrayList, b2));
                return;
            case 1:
                gg7Var.getNotificationsController().N(arrayList, true, false, null);
                return;
            case 2:
                pm.h3(new ta7(gg7Var, arrayList, (byte) 4));
                return;
            case 3:
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    gg7Var.getNotificationCenter().k(82, arrayList.get(i));
                }
                return;
            case 4:
                gg7Var.getNotificationsController().N(arrayList, true, false, null);
                return;
            case 5:
                break;
            case 6:
                gg7Var.getNotificationsController().N(arrayList, true, false, null);
                return;
            case 7:
                pm.h3(new ta7(gg7Var, arrayList, (byte) 8));
                return;
            default:
                gg7Var.getNotificationsController().N(arrayList, true, false, null);
                return;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            gg7Var.s4(gg7Var.n1(-((Long) arrayList.get(i2)).longValue()), 0L);
        }
    }
}
