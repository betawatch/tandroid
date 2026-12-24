// default package

import android.util.LruCache;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class fuf extends LruCache {
    public final /* synthetic */ l17 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fuf(l17 l17Var) {
        super(20);
        this.a = l17Var;
    }

    @Override // android.util.LruCache
    public final /* bridge */ /* synthetic */ void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = this.a.g;
        Integer num = (Integer) obj;
        if (z) {
            saf.h(arrayList);
            arrayList.add(num);
        }
    }
}
