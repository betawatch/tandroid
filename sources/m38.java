// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class m38 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o38 b;

    public /* synthetic */ m38(o38 o38Var, byte b) {
        this.a = b;
        this.b = o38Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        o38 o38Var = this.b;
        switch (b) {
            case 0:
                o38Var.invalidate();
                o38Var.b();
                break;
            default:
                ArrayList arrayList = o38Var.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((eb9) obj).y(true);
                }
                arrayList.clear();
                break;
        }
    }
}
