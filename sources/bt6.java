// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class bt6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ct6 b;

    public /* synthetic */ bt6(ct6 ct6Var, byte b) {
        this.a = b;
        this.b = ct6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ct6 ct6Var = this.b;
        switch (b) {
            case 0:
                ct6Var.d();
                ul.e3(new bt6(ct6Var, (byte) 1));
                break;
            default:
                ct6Var.X = false;
                ct6Var.Y = false;
                ct6Var.Z = null;
                ArrayList arrayList = ct6Var.a0;
                ct6Var.a0 = null;
                if (arrayList != null) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((Runnable) arrayList.get(i)).run();
                    }
                    break;
                }
                break;
        }
    }
}
