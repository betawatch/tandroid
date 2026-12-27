// default package

import android.util.LruCache;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class glh extends LruCache {
    public final /* synthetic */ k57 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public glh(k57 k57Var) {
        super(20);
        this.a = k57Var;
    }

    @Override // android.util.LruCache
    public final /* bridge */ /* synthetic */ void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) this.a.g;
        Integer num = (Integer) obj;
        if (z) {
            t2h.h(arrayList);
            arrayList.add(num);
        }
    }
}
