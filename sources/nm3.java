// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class nm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ om3 b;

    public /* synthetic */ nm3(om3 om3Var, byte b) {
        this.a = b;
        this.b = om3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        om3 om3Var = this.b;
        switch (b) {
            case 0:
                om3Var.c = false;
                om3Var.b.run();
                ArrayList arrayList = om3Var.h;
                if (arrayList.isEmpty() || System.currentTimeMillis() - om3Var.f > 3600000) {
                    arrayList.clear();
                    om3Var.e = false;
                    om3Var.g = null;
                    om3Var.a();
                    break;
                }
                break;
            default:
                om3Var.i = false;
                break;
        }
    }
}
