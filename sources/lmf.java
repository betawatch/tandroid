// default package

import android.util.LruCache;
import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
