// default package

import android.util.LruCache;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ikf extends LruCache {
    public final /* synthetic */ iw6 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ikf(iw6 iw6Var) {
        super(20);
        this.a = iw6Var;
    }

    @Override // android.util.LruCache
    public final /* bridge */ /* synthetic */ void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = this.a.g;
        Integer num = (Integer) obj;
        if (z) {
            r0f.h(arrayList);
            arrayList.add(num);
        }
    }
}
