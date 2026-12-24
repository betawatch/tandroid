// default package

import android.graphics.Bitmap;
import android.util.LruCache;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class cy4 extends LruCache {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cy4(int i, byte b) {
        super(i);
        this.a = b;
    }

    @Override // android.util.LruCache
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                String str = (String) obj;
                Bitmap bitmap = (Bitmap) obj2;
                if (!bitmap.isRecycled() && !dy4.f0.containsKey(str)) {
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
                return ((l55) obj2).d;
            case 2:
                return ((Bitmap) obj2).getByteCount() / 1024;
            case 3:
                dp8 dp8Var = (dp8) obj2;
                return Math.max(1, ip8.a(dp8Var.q) + ip8.a(dp8Var.o) + ip8.a(dp8Var.n) + ip8.a(dp8Var.m) + ip8.a(dp8Var.l) + ip8.a(dp8Var.k) + ip8.a(dp8Var.j));
            default:
                return super.sizeOf(obj, obj2);
        }
    }
}
