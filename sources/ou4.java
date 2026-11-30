// default package

import android.graphics.Bitmap;
import android.util.LruCache;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class ou4 extends LruCache {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ou4(int i, byte b) {
        super(i);
        this.a = b;
    }

    @Override // android.util.LruCache
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                String str = (String) obj;
                Bitmap bitmap = (Bitmap) obj2;
                if (!bitmap.isRecycled() && !pu4.f0.containsKey(str)) {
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
                return ((f05) obj2).d;
            case 2:
                sg8 sg8Var = (sg8) obj2;
                return Math.max(1, xg8.a(sg8Var.q) + xg8.a(sg8Var.o) + xg8.a(sg8Var.n) + xg8.a(sg8Var.m) + xg8.a(sg8Var.l) + xg8.a(sg8Var.k) + xg8.a(sg8Var.j));
            default:
                return super.sizeOf(obj, obj2);
        }
    }
}
