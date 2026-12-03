// default package

import android.util.LruCache;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class kmf extends LruCache {
    public final /* synthetic */ xx6 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kmf(xx6 xx6Var) {
        super(20);
        this.a = xx6Var;
    }

    @Override // android.util.LruCache
    public final /* bridge */ /* synthetic */ void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = this.a.g;
        Integer num = (Integer) obj;
        if (z) {
            u2f.h(arrayList);
            arrayList.add(num);
        }
    }
}
