// default package

import android.util.LruCache;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class cjf extends LruCache {
    public final /* synthetic */ zv6 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cjf(zv6 zv6Var) {
        super(20);
        this.a = zv6Var;
    }

    @Override // android.util.LruCache
    public final /* bridge */ /* synthetic */ void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = this.a.g;
        Integer num = (Integer) obj;
        if (z) {
            hze.h(arrayList);
            arrayList.add(num);
        }
    }
}
