// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gw3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gw3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void a(int i, boolean z) {
        za zaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ((iw3) obj).b;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    ((gw3) obj2).a(i, z);
                }
                break;
            case 1:
                l45 l45Var = (l45) obj;
                l45Var.h++;
                l45Var.j += z ? 1 : -1;
                break;
            case 2:
                ((Runnable) obj).run();
                break;
            default:
                i1d i1dVar = (i1d) obj;
                aua auaVar = i1dVar.w;
                if ((i == 1 || i == 3) && (zaVar = i1dVar.a) != null) {
                    i1dVar.s = z;
                    zaVar.removeCallbacks(auaVar);
                    auaVar.run();
                    break;
                }
                break;
        }
    }
}
