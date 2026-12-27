// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class c05 implements f15 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c05(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // f15
    public final Object apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                g05 g05Var = (g05) obj2;
                e4e e4eVar = (e4e) obj;
                if (e4eVar == null) {
                    return null;
                }
                if ((g05Var.b & 2048) == 0 || !zo2.f(e4eVar.g)) {
                    return e4eVar;
                }
                return null;
            case 1:
                zu7 zu7Var = (zu7) obj2;
                e4e e4eVar2 = (e4e) obj;
                if (e4eVar2 == null) {
                    return null;
                }
                if ((zu7Var.b & 1024) == 0 || !zo2.f(e4eVar2.g)) {
                    return e4eVar2;
                }
                return null;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                int height = bitmap.getHeight();
                int width = bitmap.getWidth();
                o06 o06Var = (o06) ((y4b) obj2).c;
                if (!o06Var.a(Math.max(height, width))) {
                    return bitmap;
                }
                if (o06Var.a(height)) {
                    height--;
                }
                if (o06Var.a(width)) {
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
