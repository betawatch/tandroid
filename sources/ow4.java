// default package

import android.graphics.Bitmap;
import android.util.LruCache;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class ow4 extends LruCache {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ow4(int i, byte b) {
        super(i);
        this.a = b;
    }

    @Override // android.util.LruCache
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                String str = (String) obj;
                Bitmap bitmap = (Bitmap) obj2;
                if (!bitmap.isRecycled() && !pw4.f0.containsKey(str)) {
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
                return ((t25) obj2).d;
            case 2:
                wj8 wj8Var = (wj8) obj2;
                return Math.max(1, bk8.a(wj8Var.q) + bk8.a(wj8Var.o) + bk8.a(wj8Var.n) + bk8.a(wj8Var.m) + bk8.a(wj8Var.l) + bk8.a(wj8Var.k) + bk8.a(wj8Var.j));
            default:
                return super.sizeOf(obj, obj2);
        }
    }
}
