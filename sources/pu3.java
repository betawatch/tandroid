// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pu3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pu3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void a(int i, boolean z) {
        wa waVar;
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
                o05 o05Var = (o05) obj;
                o05Var.h++;
                o05Var.j += z ? 1 : -1;
                break;
            case 2:
                ((Runnable) obj).run();
                break;
            default:
                ytc ytcVar = (ytc) obj;
                mpa mpaVar = ytcVar.w;
                if ((i == 1 || i == 3) && (waVar = ytcVar.a) != null) {
                    ytcVar.s = z;
                    waVar.removeCallbacks(mpaVar);
                    mpaVar.run();
                    break;
                }
                break;
        }
    }
}
