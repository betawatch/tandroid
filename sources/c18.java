// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class c18 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e18 b;

    public /* synthetic */ c18(e18 e18Var, byte b) {
        this.a = b;
        this.b = e18Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e18 e18Var = this.b;
        switch (b) {
            case 0:
                e18Var.invalidate();
                e18Var.b();
                break;
            default:
                ArrayList arrayList = e18Var.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((a79) obj).y(true);
                }
                arrayList.clear();
                break;
        }
    }
}
