// default package

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class rz3 implements Runnable {
    public final ArrayList a;
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    public rz3(List list, int i, Throwable th) {
        r5f.a(list, "initCallbacks cannot be null");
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
                ((qz3) arrayList.get(i)).getClass();
                i++;
            }
        } else {
            while (i < size) {
                ((qz3) arrayList.get(i)).a();
                i++;
            }
        }
    }
}
