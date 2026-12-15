// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ew3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ew3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void a(int i, boolean z) {
        za zaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ((gw3) obj).b;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    ((ew3) obj2).a(i, z);
                }
                break;
            case 1:
                j45 j45Var = (j45) obj;
                j45Var.h++;
                j45Var.j += z ? 1 : -1;
                break;
            case 2:
                ((Runnable) obj).run();
                break;
            default:
                z0d z0dVar = (z0d) obj;
                xta xtaVar = z0dVar.w;
                if ((i == 1 || i == 3) && (zaVar = z0dVar.a) != null) {
                    z0dVar.s = z;
                    zaVar.removeCallbacks(xtaVar);
                    xtaVar.run();
                    break;
                }
                break;
        }
    }
}
