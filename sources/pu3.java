// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pu3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pu3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void a(int i, boolean z) {
        va vaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ((ru3) obj).b;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    ((pu3) obj2).a(i, z);
                }
                break;
            case 1:
                k15 k15Var = (k15) obj;
                k15Var.h++;
                k15Var.j += z ? 1 : -1;
                break;
            case 2:
                ((Runnable) obj).run();
                break;
            default:
                cwc cwcVar = (cwc) obj;
                zoa zoaVar = cwcVar.w;
                if ((i == 1 || i == 3) && (vaVar = cwcVar.a) != null) {
                    cwcVar.s = z;
                    vaVar.removeCallbacks(zoaVar);
                    zoaVar.run();
                    break;
                }
                break;
        }
    }
}
