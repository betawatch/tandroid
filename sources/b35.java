// default package

import android.graphics.Bitmap;
import android.util.LruCache;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class b35 extends LruCache {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b35(int i, byte b) {
        super(i);
        this.a = b;
    }

    @Override // android.util.LruCache
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                String str = (String) obj;
                Bitmap bitmap = (Bitmap) obj2;
                if (!bitmap.isRecycled() && !c35.i0.containsKey(str)) {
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
                return ((wa5) obj2).d;
            case 2:
                pu8 pu8Var = (pu8) obj2;
                return Math.max(1, uu8.a(pu8Var.q) + uu8.a(pu8Var.o) + uu8.a(pu8Var.n) + uu8.a(pu8Var.m) + uu8.a(pu8Var.l) + uu8.a(pu8Var.k) + uu8.a(pu8Var.j));
            default:
                return super.sizeOf(obj, obj2);
        }
    }
}
