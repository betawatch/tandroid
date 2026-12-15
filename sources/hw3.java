// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                o45 o45Var = (o45) obj;
                o45Var.h++;
                o45Var.j += z ? 1 : -1;
                break;
            case 2:
                ((Runnable) obj).run();
                break;
            default:
                m1d m1dVar = (m1d) obj;
                dua duaVar = m1dVar.w;
                if ((i == 1 || i == 3) && (zaVar = m1dVar.a) != null) {
                    m1dVar.s = z;
                    zaVar.removeCallbacks(duaVar);
                    duaVar.run();
                    break;
                }
                break;
        }
    }
}
