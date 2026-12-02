// default package

import android.graphics.Bitmap;
import android.util.LruCache;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class tv4 extends LruCache {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tv4(int i, byte b) {
        super(i);
        this.a = b;
    }

    @Override // android.util.LruCache
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                String str = (String) obj;
                Bitmap bitmap = (Bitmap) obj2;
                if (!bitmap.isRecycled() && !uv4.f0.containsKey(str)) {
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
                return ((x15) obj2).d;
            case 2:
                gj8 gj8Var = (gj8) obj2;
                return Math.max(1, lj8.a(gj8Var.q) + lj8.a(gj8Var.o) + lj8.a(gj8Var.n) + lj8.a(gj8Var.m) + lj8.a(gj8Var.l) + lj8.a(gj8Var.k) + lj8.a(gj8Var.j));
            default:
                return super.sizeOf(obj, obj2);
        }
    }
}
