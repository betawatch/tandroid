// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class eu4 implements fv4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ eu4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // fv4
    public final Object apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                iu4 iu4Var = (iu4) obj2;
                b9c b9cVar = (b9c) obj;
                if (b9cVar == null) {
                    return null;
                }
                if ((iu4Var.b & 2048) == 0 || !im2.e(b9cVar.g)) {
                    return b9cVar;
                }
                return null;
            case 1:
                mm7 mm7Var = (mm7) obj2;
                b9c b9cVar2 = (b9c) obj;
                if (b9cVar2 == null) {
                    return null;
                }
                if ((mm7Var.b & 1024) == 0 || !im2.e(b9cVar2.g)) {
                    return b9cVar2;
                }
                return null;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                int height = bitmap.getHeight();
                int width = bitmap.getWidth();
                ns5 ns5Var = (ns5) ((nm4) obj2).c;
                if (!ns5Var.a(Math.max(height, width))) {
                    return bitmap;
                }
                if (ns5Var.a(height)) {
                    height--;
                }
                if (ns5Var.a(width)) {
                    width--;
                }
                return vy.r(Bitmap.createScaledBitmap(bitmap, width, height, true));
            default:
                Bitmap bitmap2 = (Bitmap) obj;
                int width2 = bitmap2.getWidth();
                int i = ((md) obj2).b;
                if (width2 > i || bitmap2.getHeight() > i) {
                    float f = i;
                    float width3 = bitmap2.getWidth();
                    float height2 = bitmap2.getHeight();
                    float min = Math.min(f / width3, f / height2);
                    bitmap2 = Bitmap.createScaledBitmap(bitmap2, (int) (width3 * min), (int) (height2 * min), true);
                }
                return vy.r(bitmap2);
        }
    }
}
