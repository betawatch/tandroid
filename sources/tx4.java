// default package

import android.graphics.Bitmap;
import android.util.LruCache;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class tx4 extends LruCache {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tx4(int i, byte b) {
        super(i);
        this.a = b;
    }

    @Override // android.util.LruCache
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                String str = (String) obj;
                Bitmap bitmap = (Bitmap) obj2;
                if (!bitmap.isRecycled() && !ux4.f0.containsKey(str)) {
                    bitmap.recycle();
                    break;
                }
                break;
            default:
                super.entryRemoved(z, obj, obj2, obj3);
                break;
        }
    }

    @Override // android.util.LruCache
    public final int sizeOf(Object obj, Object obj2) {
        switch (this.a) {
            case 1:
                return ((x45) obj2).d;
            case 2:
                hn8 hn8Var = (hn8) obj2;
                return Math.max(1, mn8.a(hn8Var.q) + mn8.a(hn8Var.o) + mn8.a(hn8Var.n) + mn8.a(hn8Var.m) + mn8.a(hn8Var.l) + mn8.a(hn8Var.k) + mn8.a(hn8Var.j));
            default:
                return super.sizeOf(obj, obj2);
        }
    }
}
