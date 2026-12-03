// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class ut4 implements vu4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ut4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // vu4
    public final Object apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                yt4 yt4Var = (yt4) obj2;
                m7c m7cVar = (m7c) obj;
                if (m7cVar == null) {
                    return null;
                }
                if ((yt4Var.b & 2048) == 0 || !im2.e(m7cVar.g)) {
                    return m7cVar;
                }
                return null;
            case 1:
                am7 am7Var = (am7) obj2;
                m7c m7cVar2 = (m7c) obj;
                if (m7cVar2 == null) {
                    return null;
                }
                if ((am7Var.b & 1024) == 0 || !im2.e(m7cVar2.g)) {
                    return m7cVar2;
                }
                return null;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                int height = bitmap.getHeight();
                int width = bitmap.getWidth();
                es5 es5Var = (es5) ((dm4) obj2).c;
                if (!es5Var.a(Math.max(height, width))) {
                    return bitmap;
                }
                if (es5Var.a(height)) {
                    height--;
                }
                if (es5Var.a(width)) {
                    width--;
                }
                return uy.r(Bitmap.createScaledBitmap(bitmap, width, height, true));
            default:
                Bitmap bitmap2 = (Bitmap) obj;
                int width2 = bitmap2.getWidth();
                int i = ((ld) obj2).b;
                if (width2 > i || bitmap2.getHeight() > i) {
                    float f = i;
                    float width3 = bitmap2.getWidth();
                    float height2 = bitmap2.getHeight();
                    float min = Math.min(f / width3, f / height2);
                    bitmap2 = Bitmap.createScaledBitmap(bitmap2, (int) (width3 * min), (int) (height2 * min), true);
                }
                return uy.r(bitmap2);
        }
    }
}
