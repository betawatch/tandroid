// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class cs6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ds6 b;

    public /* synthetic */ cs6(ds6 ds6Var, byte b) {
        this.a = b;
        this.b = ds6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ds6 ds6Var = this.b;
        switch (b) {
            case 0:
                ds6Var.d();
                pm.h3(new cs6(ds6Var, (byte) 1));
                break;
            default:
                ds6Var.X = false;
                ds6Var.Y = false;
                ds6Var.Z = null;
                ArrayList arrayList = ds6Var.a0;
                ds6Var.a0 = null;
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
