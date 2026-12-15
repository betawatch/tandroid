// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class l38 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n38 b;

    public /* synthetic */ l38(n38 n38Var, byte b) {
        this.a = b;
        this.b = n38Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n38 n38Var = this.b;
        switch (b) {
            case 0:
                n38Var.invalidate();
                n38Var.b();
                break;
            default:
                ArrayList arrayList = n38Var.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((db9) obj).y(true);
                }
                arrayList.clear();
                break;
        }
    }
}
