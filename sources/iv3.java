// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ iv3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void a(int i, boolean z) {
        wa waVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ((kv3) obj).b;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    ((iv3) obj2).a(i, z);
                }
                break;
            case 1:
                d25 d25Var = (d25) obj;
                d25Var.h++;
                d25Var.j += z ? 1 : -1;
                break;
            case 2:
                ((Runnable) obj).run();
                break;
            default:
                xwc xwcVar = (xwc) obj;
                opa opaVar = xwcVar.w;
                if ((i == 1 || i == 3) && (waVar = xwcVar.a) != null) {
                    xwcVar.s = z;
                    waVar.removeCallbacks(opaVar);
                    opaVar.run();
                    break;
                }
                break;
        }
    }
}
