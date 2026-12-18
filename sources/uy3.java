// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class uy3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uy3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void a(int i, boolean z) {
        za zaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ((wy3) obj).b;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    ((uy3) obj2).a(i, z);
                }
                break;
            case 1:
                b95 b95Var = (b95) obj;
                b95Var.h++;
                b95Var.j += z ? 1 : -1;
                break;
            case 2:
                ((Runnable) obj).run();
                break;
            default:
                vbd vbdVar = (vbd) obj;
                x1b x1bVar = vbdVar.w;
                if ((i == 1 || i == 3) && (zaVar = vbdVar.a) != null) {
                    vbdVar.s = z;
                    zaVar.removeCallbacks(x1bVar);
                    x1bVar.run();
                    break;
                }
                break;
        }
    }
}
