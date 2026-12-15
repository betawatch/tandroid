// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class o38 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q38 b;

    public /* synthetic */ o38(q38 q38Var, byte b) {
        this.a = b;
        this.b = q38Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q38 q38Var = this.b;
        switch (b) {
            case 0:
                q38Var.invalidate();
                q38Var.b();
                break;
            default:
                ArrayList arrayList = q38Var.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((gb9) obj).y(true);
                }
                arrayList.clear();
                break;
        }
    }
}
