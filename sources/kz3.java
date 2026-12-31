// default package

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class kz3 implements Runnable {
    public final ArrayList a;
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    public kz3(List list, int i, Throwable th) {
        e7i.a(list, "initCallbacks cannot be null");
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
                ((jz3) arrayList.get(i)).getClass();
                i++;
            }
        } else {
            while (i < size) {
                ((jz3) arrayList.get(i)).a();
                i++;
            }
        }
    }
}
