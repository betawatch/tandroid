// default package

import android.util.LruCache;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class p3g extends LruCache {
    public final /* synthetic */ f67 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p3g(f67 f67Var) {
        super(20);
        this.a = f67Var;
    }

    @Override // android.util.LruCache
    public final /* bridge */ /* synthetic */ void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) this.a.g;
        Integer num = (Integer) obj;
        if (z) {
            zkf.h(arrayList);
            arrayList.add(num);
        }
    }
}
