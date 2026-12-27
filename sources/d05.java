// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class d05 implements g15 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d05(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // g15
    public final Object apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                h05 h05Var = (h05) obj2;
                r5e r5eVar = (r5e) obj;
                if (r5eVar == null) {
                    return null;
                }
                if ((h05Var.b & 2048) == 0 || !ap2.f(r5eVar.g)) {
                    return r5eVar;
                }
                return null;
            case 1:
                nv7 nv7Var = (nv7) obj2;
                r5e r5eVar2 = (r5e) obj;
                if (r5eVar2 == null) {
                    return null;
                }
                if ((nv7Var.b & 1024) == 0 || !ap2.f(r5eVar2.g)) {
                    return r5eVar2;
                }
                return null;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                int height = bitmap.getHeight();
                int width = bitmap.getWidth();
                q06 q06Var = (q06) ((x5b) obj2).c;
                if (!q06Var.a(Math.max(height, width))) {
                    return bitmap;
                }
                if (q06Var.a(height)) {
                    height--;
                }
                if (q06Var.a(width)) {
                    width--;
                }
                return k00.r(Bitmap.createScaledBitmap(bitmap, width, height, true));
            default:
                Bitmap bitmap2 = (Bitmap) obj;
                int width2 = bitmap2.getWidth();
                int i = ((re) obj2).b;
                if (width2 > i || bitmap2.getHeight() > i) {
                    float f = i;
                    float width3 = bitmap2.getWidth();
                    float height2 = bitmap2.getHeight();
                    float min = Math.min(f / width3, f / height2);
                    bitmap2 = Bitmap.createScaledBitmap(bitmap2, (int) (width3 * min), (int) (height2 * min), true);
                }
                return k00.r(bitmap2);
        }
    }
}
