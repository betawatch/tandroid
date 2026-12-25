// default package

import android.util.LruCache;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class g2g extends LruCache {
    public final /* synthetic */ q57 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2g(q57 q57Var) {
        super(20);
        this.a = q57Var;
    }

    @Override // android.util.LruCache
    public final /* bridge */ /* synthetic */ void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) this.a.g;
        Integer num = (Integer) obj;
        if (z) {
            rjf.h(arrayList);
            arrayList.add(num);
        }
    }
}
