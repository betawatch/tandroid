// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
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
                q4c q4cVar = (q4c) obj;
                if (q4cVar == null) {
                    return null;
                }
                if ((js4Var.b & 2048) == 0 || !yl2.e(q4cVar.g)) {
                    return q4cVar;
                }
                return null;
            case 1:
                dk7 dk7Var = (dk7) obj2;
                q4c q4cVar2 = (q4c) obj;
                if (q4cVar2 == null) {
                    return null;
                }
                if ((dk7Var.b & 1024) == 0 || !yl2.e(q4cVar2.g)) {
                    return q4cVar2;
                }
                return null;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                int height = bitmap.getHeight();
                int width = bitmap.getWidth();
                gq5 gq5Var = (gq5) ((pk4) obj2).c;
                if (!gq5Var.a(Math.max(height, width))) {
                    return bitmap;
                }
                if (gq5Var.a(height)) {
                    height--;
                }
                if (gq5Var.a(width)) {
                    width--;
                }
                return y00.p(Bitmap.createScaledBitmap(bitmap, width, height, true));
            default:
                Bitmap bitmap2 = (Bitmap) obj;
                int width2 = bitmap2.getWidth();
                int i = ((ee) obj2).b;
                if (width2 > i || bitmap2.getHeight() > i) {
                    float f = i;
                    float width3 = bitmap2.getWidth();
                    float height2 = bitmap2.getHeight();
                    float min = Math.min(f / width3, f / height2);
                    bitmap2 = Bitmap.createScaledBitmap(bitmap2, (int) (width3 * min), (int) (height2 * min), true);
                }
                return y00.p(bitmap2);
        }
    }
}
