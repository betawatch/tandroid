// default package

import android.util.LruCache;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ddi extends LruCache {
    public final /* synthetic */ az6 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ddi(az6 az6Var) {
        super(20);
        this.a = az6Var;
    }

    @Override // android.util.LruCache
    public final /* bridge */ /* synthetic */ void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) this.a.g;
        Integer num = (Integer) obj;
        if (z) {
            dvh.h(arrayList);
            arrayList.add(num);
        }
    }
}
