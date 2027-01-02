// default package

import android.graphics.Bitmap;
import android.util.LruCache;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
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
                if (!bitmap.isRecycled() && !pu4.i0.containsKey(str)) {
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
                return ((b25) obj2).d;
            case 2:
                return ((Bitmap) obj2).getByteCount() / 1024;
            case 3:
                fh8 fh8Var = (fh8) obj2;
                return Math.max(1, kh8.a(fh8Var.q) + kh8.a(fh8Var.o) + kh8.a(fh8Var.n) + kh8.a(fh8Var.m) + kh8.a(fh8Var.l) + kh8.a(fh8Var.k) + kh8.a(fh8Var.j));
            default:
                return super.sizeOf(obj, obj2);
        }
    }
}
