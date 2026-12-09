// default package

import android.graphics.Bitmap;
import android.util.LruCache;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class hx4 extends LruCache {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hx4(int i, byte b) {
        super(i);
        this.a = b;
    }

    @Override // android.util.LruCache
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                String str = (String) obj;
                Bitmap bitmap = (Bitmap) obj2;
                if (!bitmap.isRecycled() && !ix4.f0.containsKey(str)) {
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
                return ((m45) obj2).d;
            case 2:
                rm8 rm8Var = (rm8) obj2;
                return Math.max(1, wm8.a(rm8Var.q) + wm8.a(rm8Var.o) + wm8.a(rm8Var.n) + wm8.a(rm8Var.m) + wm8.a(rm8Var.l) + wm8.a(rm8Var.k) + wm8.a(rm8Var.j));
            default:
                return super.sizeOf(obj, obj2);
        }
    }
}
