// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jv3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void a(int i, boolean z) {
        wa waVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ((lv3) obj).b;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    ((jv3) obj2).a(i, z);
                }
                break;
            case 1:
                f25 f25Var = (f25) obj;
                f25Var.h++;
                f25Var.j += z ? 1 : -1;
                break;
            case 2:
                ((Runnable) obj).run();
                break;
            default:
                ywc ywcVar = (ywc) obj;
                ppa ppaVar = ywcVar.w;
                if ((i == 1 || i == 3) && (waVar = ywcVar.a) != null) {
                    ywcVar.s = z;
                    waVar.removeCallbacks(ppaVar);
                    ppaVar.run();
                    break;
                }
                break;
        }
    }
}
