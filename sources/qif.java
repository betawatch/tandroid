// default package

import android.util.LruCache;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class qif extends LruCache {
    public final /* synthetic */ fv6 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qif(fv6 fv6Var) {
        super(20);
        this.a = fv6Var;
    }

    @Override // android.util.LruCache
    public final /* bridge */ /* synthetic */ void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = this.a.g;
        Integer num = (Integer) obj;
        if (z) {
            vye.h(arrayList);
            arrayList.add(num);
        }
    }
}
