// default package

import android.util.LruCache;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ioi extends LruCache {
    public final /* synthetic */ kw6 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ioi(kw6 kw6Var) {
        super(20);
        this.a = kw6Var;
    }

    @Override // android.util.LruCache
    public final /* bridge */ /* synthetic */ void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) this.a.g;
        Integer num = (Integer) obj;
        if (z) {
            z6i.h(arrayList);
            arrayList.add(num);
        }
    }
}
