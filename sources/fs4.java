// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class fs4 implements gt4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fs4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // gt4
    public final Object apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                js4 js4Var = (js4) obj2;
                n5c n5cVar = (n5c) obj;
                if (n5cVar == null) {
                    return null;
                }
                if ((js4Var.b & 2048) == 0 || !bl2.e(n5cVar.g)) {
                    return n5cVar;
                }
                return null;
            case 1:
                kk7 kk7Var = (kk7) obj2;
                n5c n5cVar2 = (n5c) obj;
                if (n5cVar2 == null) {
                    return null;
                }
                if ((kk7Var.b & 1024) == 0 || !bl2.e(n5cVar2.g)) {
                    return n5cVar2;
                }
                return null;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                int height = bitmap.getHeight();
                int width = bitmap.getWidth();
                oq5 oq5Var = (oq5) ((ao4) obj2).c;
                if (!oq5Var.a(Math.max(height, width))) {
                    return bitmap;
                }
                if (oq5Var.a(height)) {
                    height--;
                }
                if (oq5Var.a(width)) {
                    width--;
                }
                return yz.p(Bitmap.createScaledBitmap(bitmap, width, height, true));
            default:
                Bitmap bitmap2 = (Bitmap) obj;
                int width2 = bitmap2.getWidth();
                int i = ((ed) obj2).b;
                if (width2 > i || bitmap2.getHeight() > i) {
                    float f = i;
                    float width3 = bitmap2.getWidth();
                    float height2 = bitmap2.getHeight();
                    float min = Math.min(f / width3, f / height2);
                    bitmap2 = Bitmap.createScaledBitmap(bitmap2, (int) (width3 * min), (int) (height2 * min), true);
                }
                return yz.p(bitmap2);
        }
    }
}
