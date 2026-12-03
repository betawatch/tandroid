// default package

import android.util.LruCache;
import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
