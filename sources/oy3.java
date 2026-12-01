// default package

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class oy3 implements Runnable {
    public final ArrayList a;
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    public oy3(List list, int i, Throwable th) {
        b2f.a(list, "initCallbacks cannot be null");
        this.a = new ArrayList(list);
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        if (this.b != 1) {
            while (i < size) {
                ((ny3) arrayList.get(i)).getClass();
                i++;
            }
        } else {
            while (i < size) {
                ((ny3) arrayList.get(i)).a();
                i++;
            }
        }
    }
}
