// default package

import android.util.LruCache;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class klf extends LruCache {
    public final /* synthetic */ gx6 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public klf(gx6 gx6Var) {
        super(20);
        this.a = gx6Var;
    }

    @Override // android.util.LruCache
    public final /* bridge */ /* synthetic */ void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = this.a.g;
        Integer num = (Integer) obj;
        if (z) {
            w1f.h(arrayList);
            arrayList.add(num);
        }
    }
}
