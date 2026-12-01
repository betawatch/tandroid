// default package

import android.graphics.Bitmap;
import android.util.LruCache;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class uv4 extends LruCache {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uv4(int i, byte b) {
        super(i);
        this.a = b;
    }

    @Override // android.util.LruCache
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                String str = (String) obj;
                Bitmap bitmap = (Bitmap) obj2;
                if (!bitmap.isRecycled() && !vv4.f0.containsKey(str)) {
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
                return ((y15) obj2).d;
            case 2:
                ej8 ej8Var = (ej8) obj2;
                return Math.max(1, jj8.a(ej8Var.q) + jj8.a(ej8Var.o) + jj8.a(ej8Var.n) + jj8.a(ej8Var.m) + jj8.a(ej8Var.l) + jj8.a(ej8Var.k) + jj8.a(ej8Var.j));
            default:
                return super.sizeOf(obj, obj2);
        }
    }
}
