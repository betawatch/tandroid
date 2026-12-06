// default package

import android.util.LruCache;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class fof extends LruCache {
    public final /* synthetic */ py6 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fof(py6 py6Var) {
        super(20);
        this.a = py6Var;
    }

    @Override // android.util.LruCache
    public final /* bridge */ /* synthetic */ void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = this.a.g;
        Integer num = (Integer) obj;
        if (z) {
            r4f.h(arrayList);
            arrayList.add(num);
        }
    }
}
