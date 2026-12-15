// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hw3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hw3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void a(int i, boolean z) {
        za zaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ((jw3) obj).b;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    ((hw3) obj2).a(i, z);
                }
                break;
            case 1:
                m45 m45Var = (m45) obj;
                m45Var.h++;
                m45Var.j += z ? 1 : -1;
                break;
            case 2:
                ((Runnable) obj).run();
                break;
            default:
                k1d k1dVar = (k1d) obj;
                bua buaVar = k1dVar.w;
                if ((i == 1 || i == 3) && (zaVar = k1dVar.a) != null) {
                    k1dVar.s = z;
                    zaVar.removeCallbacks(buaVar);
                    buaVar.run();
                    break;
                }
                break;
        }
    }
}
