// default package

import android.util.LruCache;
import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class kmf extends LruCache {
    public final /* synthetic */ zx6 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kmf(zx6 zx6Var) {
        super(20);
        this.a = zx6Var;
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
