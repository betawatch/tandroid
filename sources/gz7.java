// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gz7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iz7 b;

    public /* synthetic */ gz7(iz7 iz7Var, byte b) {
        this.a = b;
        this.b = iz7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iz7 iz7Var = this.b;
        switch (b) {
            case 0:
                iz7Var.invalidate();
                iz7Var.b();
                break;
            default:
                ArrayList arrayList = iz7Var.e;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((r69) obj).x(true);
                }
                arrayList.clear();
                break;
        }
    }
}
