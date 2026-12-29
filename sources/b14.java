// default package

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class b14 implements Runnable {
    public final ArrayList a;
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    public b14(List list, int i, Throwable th) {
        azh.a(list, "initCallbacks cannot be null");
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
                ((a14) arrayList.get(i)).getClass();
                i++;
            }
        } else {
            while (i < size) {
                ((a14) arrayList.get(i)).a();
                i++;
            }
        }
    }
}
