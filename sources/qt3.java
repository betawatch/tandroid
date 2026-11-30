// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qt3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qt3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void a(int i, boolean z) {
        va vaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ((st3) obj).b;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    ((qt3) obj2).a(i, z);
                }
                break;
            case 1:
                sz4 sz4Var = (sz4) obj;
                sz4Var.h++;
                sz4Var.j += z ? 1 : -1;
                break;
            case 2:
                ((Runnable) obj).run();
                break;
            default:
                otc otcVar = (otc) obj;
                pxa pxaVar = otcVar.w;
                if ((i == 1 || i == 3) && (vaVar = otcVar.a) != null) {
                    otcVar.s = z;
                    vaVar.removeCallbacks(pxaVar);
                    pxaVar.run();
                    break;
                }
                break;
        }
    }
}
