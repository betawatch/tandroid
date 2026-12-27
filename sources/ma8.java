// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ma8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oa8 b;

    public /* synthetic */ ma8(oa8 oa8Var, byte b) {
        this.a = b;
        this.b = oa8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oa8 oa8Var = this.b;
        switch (b) {
            case 0:
                oa8Var.invalidate();
                oa8Var.b();
                break;
            default:
                ArrayList arrayList = oa8Var.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((qi9) obj).y(true);
                }
                arrayList.clear();
                break;
        }
    }
}
