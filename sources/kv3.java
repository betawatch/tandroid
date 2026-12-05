// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kv3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void a(int i, boolean z) {
        wa waVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ((mv3) obj).b;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    ((kv3) obj2).a(i, z);
                }
                break;
            case 1:
                n25 n25Var = (n25) obj;
                n25Var.h++;
                n25Var.j += z ? 1 : -1;
                break;
            case 2:
                ((Runnable) obj).run();
                break;
            default:
                pyc pycVar = (pyc) obj;
                wqa wqaVar = pycVar.w;
                if ((i == 1 || i == 3) && (waVar = pycVar.a) != null) {
                    pycVar.s = z;
                    waVar.removeCallbacks(wqaVar);
                    wqaVar.run();
                    break;
                }
                break;
        }
    }
}
