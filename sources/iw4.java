// default package

import android.graphics.Bitmap;
import android.util.LruCache;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class iw4 extends LruCache {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ iw4(int i, byte b) {
        super(i);
        this.a = b;
    }

    @Override // android.util.LruCache
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                String str = (String) obj;
                Bitmap bitmap = (Bitmap) obj2;
                if (!bitmap.isRecycled() && !jw4.i0.containsKey(str)) {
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
                return ((x35) obj2).d;
            case 2:
                return ((Bitmap) obj2).getByteCount() / 1024;
            case 3:
                zj8 zj8Var = (zj8) obj2;
                return Math.max(1, ek8.a(zj8Var.q) + ek8.a(zj8Var.o) + ek8.a(zj8Var.n) + ek8.a(zj8Var.m) + ek8.a(zj8Var.l) + ek8.a(zj8Var.k) + ek8.a(zj8Var.j));
            default:
                return super.sizeOf(obj, obj2);
        }
    }
}
