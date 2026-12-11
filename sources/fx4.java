// default package

import android.graphics.Bitmap;
import android.util.LruCache;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class fx4 extends LruCache {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fx4(int i, byte b) {
        super(i);
        this.a = b;
    }

    @Override // android.util.LruCache
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                String str = (String) obj;
                Bitmap bitmap = (Bitmap) obj2;
                if (!bitmap.isRecycled() && !gx4.f0.containsKey(str)) {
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
                hm8 hm8Var = (hm8) obj2;
                return Math.max(1, mm8.a(hm8Var.q) + mm8.a(hm8Var.o) + mm8.a(hm8Var.n) + mm8.a(hm8Var.m) + mm8.a(hm8Var.l) + mm8.a(hm8Var.k) + mm8.a(hm8Var.j));
            default:
                return super.sizeOf(obj, obj2);
        }
    }
}
