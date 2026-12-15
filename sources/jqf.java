// default package

import android.util.LruCache;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class jqf extends LruCache {
    public final /* synthetic */ d07 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jqf(d07 d07Var) {
        super(20);
        this.a = d07Var;
    }

    @Override // android.util.LruCache
    public final /* bridge */ /* synthetic */ void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = this.a.g;
        Integer num = (Integer) obj;
        if (z) {
            z6f.h(arrayList);
            arrayList.add(num);
        }
    }
}
