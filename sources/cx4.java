// default package

import android.graphics.Bitmap;
import android.util.LruCache;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class cx4 extends LruCache {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cx4(int i, byte b) {
        super(i);
        this.a = b;
    }

    @Override // android.util.LruCache
    public final void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                String str = (String) obj;
                Bitmap bitmap = (Bitmap) obj2;
                if (!bitmap.isRecycled() && !dx4.f0.containsKey(str)) {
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
                return ((h35) obj2).d;
            case 2:
                kl8 kl8Var = (kl8) obj2;
                return Math.max(1, pl8.a(kl8Var.q) + pl8.a(kl8Var.o) + pl8.a(kl8Var.n) + pl8.a(kl8Var.m) + pl8.a(kl8Var.l) + pl8.a(kl8Var.k) + pl8.a(kl8Var.j));
            default:
                return super.sizeOf(obj, obj2);
        }
    }
}
