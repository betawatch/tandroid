// default package

import android.util.LruCache;
import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class lmf extends LruCache {
    public final /* synthetic */ yx6 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lmf(yx6 yx6Var) {
        super(20);
        this.a = yx6Var;
    }

    @Override // android.util.LruCache
    public final /* bridge */ /* synthetic */ void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = this.a.g;
        Integer num = (Integer) obj;
        if (z) {
            v2f.h(arrayList);
            arrayList.add(num);
        }
    }
}
