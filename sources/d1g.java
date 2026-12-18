// default package

import android.util.LruCache;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class d1g extends LruCache {
    public final /* synthetic */ t47 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1g(t47 t47Var) {
        super(20);
        this.a = t47Var;
    }

    @Override // android.util.LruCache
    public final /* bridge */ /* synthetic */ void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) this.a.g;
        Integer num = (Integer) obj;
        if (z) {
            mif.h(arrayList);
            arrayList.add(num);
        }
    }
}
