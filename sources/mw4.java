// default package

import android.graphics.Bitmap;
import android.util.LruCache;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class mw4 extends LruCache {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mw4(int i, byte b) {
        super(i);
        this.a = b;
    }

    @Override // android.util.LruCache
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                String str = (String) obj;
                Bitmap bitmap = (Bitmap) obj2;
                if (!bitmap.isRecycled() && !nw4.f0.containsKey(str)) {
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
                return ((r25) obj2).d;
            case 2:
                vj8 vj8Var = (vj8) obj2;
                return Math.max(1, ak8.a(vj8Var.q) + ak8.a(vj8Var.o) + ak8.a(vj8Var.n) + ak8.a(vj8Var.m) + ak8.a(vj8Var.l) + ak8.a(vj8Var.k) + ak8.a(vj8Var.j));
            default:
                return super.sizeOf(obj, obj2);
        }
    }
}
