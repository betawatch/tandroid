// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gx7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ix7 b;

    public /* synthetic */ gx7(ix7 ix7Var, byte b) {
        this.a = b;
        this.b = ix7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ix7 ix7Var = this.b;
        switch (b) {
            case 0:
                ix7Var.invalidate();
                ix7Var.b();
                break;
            default:
                ArrayList arrayList = ix7Var.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((q49) obj).x(true);
                }
                arrayList.clear();
                break;
        }
    }
}
