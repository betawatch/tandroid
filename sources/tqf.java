// default package

import android.util.LruCache;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class tqf extends LruCache {
    public final /* synthetic */ g07 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tqf(g07 g07Var) {
        super(20);
        this.a = g07Var;
    }

    @Override // android.util.LruCache
    public final /* bridge */ /* synthetic */ void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = this.a.g;
        Integer num = (Integer) obj;
        if (z) {
            j7f.h(arrayList);
            arrayList.add(num);
        }
    }
}
