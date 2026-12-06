// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class l18 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n18 b;

    public /* synthetic */ l18(n18 n18Var, byte b) {
        this.a = b;
        this.b = n18Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n18 n18Var = this.b;
        switch (b) {
            case 0:
                n18Var.invalidate();
                n18Var.b();
                break;
            default:
                ArrayList arrayList = n18Var.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((d99) obj).y(true);
                }
                arrayList.clear();
                break;
        }
    }
}
