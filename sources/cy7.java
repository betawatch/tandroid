// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cy7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ey7 b;

    public /* synthetic */ cy7(ey7 ey7Var, byte b) {
        this.a = b;
        this.b = ey7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ey7 ey7Var = this.b;
        switch (b) {
            case 0:
                ey7Var.invalidate();
                ey7Var.b();
                break;
            default:
                ArrayList arrayList = ey7Var.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((p59) obj).x(true);
                }
                arrayList.clear();
                break;
        }
    }
}
