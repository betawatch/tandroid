// default package

import android.util.LruCache;
import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class llf extends LruCache {
    public final /* synthetic */ fx6 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public llf(fx6 fx6Var) {
        super(20);
        this.a = fx6Var;
    }

    @Override // android.util.LruCache
    public final /* bridge */ /* synthetic */ void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = this.a.g;
        Integer num = (Integer) obj;
        if (z) {
            x1f.h(arrayList);
            arrayList.add(num);
        }
    }
}
