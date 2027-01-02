// default package

import android.util.LruCache;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class boi extends LruCache {
    public final /* synthetic */ cu6 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public boi(cu6 cu6Var) {
        super(20);
        this.a = cu6Var;
    }

    @Override // android.util.LruCache
    public final /* bridge */ /* synthetic */ void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) this.a.g;
        Integer num = (Integer) obj;
        if (z) {
            c7i.h(arrayList);
            arrayList.add(num);
        }
    }
}
