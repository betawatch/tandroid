// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class d58 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f58 b;

    public /* synthetic */ d58(f58 f58Var, byte b) {
        this.a = b;
        this.b = f58Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f58 f58Var = this.b;
        switch (b) {
            case 0:
                f58Var.invalidate();
                f58Var.b();
                break;
            default:
                ArrayList arrayList = f58Var.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((cd9) obj).y(true);
                }
                arrayList.clear();
                break;
        }
    }
}
