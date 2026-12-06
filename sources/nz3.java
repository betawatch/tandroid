// default package

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class nz3 implements Runnable {
    public final ArrayList a;
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    public nz3(List list, int i, Throwable th) {
        w4f.a(list, "initCallbacks cannot be null");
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
                ((mz3) arrayList.get(i)).getClass();
                i++;
            }
        } else {
            while (i < size) {
                ((mz3) arrayList.get(i)).a();
                i++;
            }
        }
    }
}
