// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class g87 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rd7 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ g87(rd7 rd7Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = rd7Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        ArrayList arrayList = this.c;
        rd7 rd7Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new g87(rd7Var, arrayList, b2));
                return;
            case 1:
                rd7Var.getNotificationsController().P(arrayList, true, false, null);
                return;
            case 2:
                pm.h3(new g87(rd7Var, arrayList, (byte) 4));
                return;
            case 3:
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    rd7Var.getNotificationCenter().k(82, arrayList.get(i));
                }
                return;
            case 4:
                rd7Var.getNotificationsController().P(arrayList, true, false, null);
                return;
            case 5:
                break;
            case 6:
                rd7Var.getNotificationsController().P(arrayList, true, false, null);
                return;
            case 7:
                pm.h3(new g87(rd7Var, arrayList, (byte) 8));
                return;
            default:
                rd7Var.getNotificationsController().P(arrayList, true, false, null);
                return;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            rd7Var.s4(rd7Var.n1(-((Long) arrayList.get(i2)).longValue()), 0L);
        }
    }
}
