// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class h38 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j38 b;

    public /* synthetic */ h38(j38 j38Var, byte b) {
        this.a = b;
        this.b = j38Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j38 j38Var = this.b;
        switch (b) {
            case 0:
                j38Var.invalidate();
                j38Var.b();
                break;
            default:
                ArrayList arrayList = j38Var.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((ab9) obj).y(true);
                }
                arrayList.clear();
                break;
        }
    }
}
