// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class t38 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v38 b;

    public /* synthetic */ t38(v38 v38Var, byte b) {
        this.a = b;
        this.b = v38Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v38 v38Var = this.b;
        switch (b) {
            case 0:
                v38Var.invalidate();
                v38Var.b();
                break;
            default:
                ArrayList arrayList = v38Var.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((pa9) obj).y(true);
                }
                arrayList.clear();
                break;
        }
    }
}
