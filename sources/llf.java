// default package

import android.util.LruCache;
import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
