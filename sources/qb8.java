// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qb8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sb8 b;

    public /* synthetic */ qb8(sb8 sb8Var, byte b) {
        this.a = b;
        this.b = sb8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sb8 sb8Var = this.b;
        switch (b) {
            case 0:
                sb8Var.invalidate();
                sb8Var.b();
                break;
            default:
                ArrayList arrayList = sb8Var.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((vj9) obj).y(true);
                }
                arrayList.clear();
                break;
        }
    }
}
