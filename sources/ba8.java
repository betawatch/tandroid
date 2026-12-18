// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ba8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ da8 b;

    public /* synthetic */ ba8(da8 da8Var, byte b) {
        this.a = b;
        this.b = da8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        da8 da8Var = this.b;
        switch (b) {
            case 0:
                da8Var.invalidate();
                da8Var.b();
                break;
            default:
                ArrayList arrayList = da8Var.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((bi9) obj).y(true);
                }
                arrayList.clear();
                break;
        }
    }
}
