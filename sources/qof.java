// default package

import android.util.LruCache;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class qof extends LruCache {
    public final /* synthetic */ iz6 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qof(iz6 iz6Var) {
        super(20);
        this.a = iz6Var;
    }

    @Override // android.util.LruCache
    public final /* bridge */ /* synthetic */ void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = this.a.g;
        Integer num = (Integer) obj;
        if (z) {
            f5f.h(arrayList);
            arrayList.add(num);
        }
    }
}
