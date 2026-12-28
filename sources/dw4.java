// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class dw4 implements gx4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dw4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // gx4
    public final Object apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                hw4 hw4Var = (hw4) obj2;
                swe sweVar = (swe) obj;
                if (sweVar == null) {
                    return null;
                }
                if ((hw4Var.b & 2048) == 0 || !lm2.f(sweVar.g)) {
                    return sweVar;
                }
                return null;
            case 1:
                ko7 ko7Var = (ko7) obj2;
                swe sweVar2 = (swe) obj;
                if (sweVar2 == null) {
                    return null;
                }
                if ((ko7Var.b & 1024) == 0 || !lm2.f(sweVar2.g)) {
                    return sweVar2;
                }
                return null;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                int height = bitmap.getHeight();
                int width = bitmap.getWidth();
                av5 av5Var = (av5) ((cj9) obj2).c;
                if (!av5Var.a(Math.max(height, width))) {
                    return bitmap;
                }
                if (av5Var.a(height)) {
                    height--;
                }
                if (av5Var.a(width)) {
                    width--;
                }
                return vz.r(Bitmap.createScaledBitmap(bitmap, width, height, true));
            default:
                Bitmap bitmap2 = (Bitmap) obj;
                int width2 = bitmap2.getWidth();
                int i = ((ne) obj2).b;
                if (width2 > i || bitmap2.getHeight() > i) {
                    float f = i;
                    float width3 = bitmap2.getWidth();
                    float height2 = bitmap2.getHeight();
                    float min = Math.min(f / width3, f / height2);
                    bitmap2 = Bitmap.createScaledBitmap(bitmap2, (int) (width3 * min), (int) (height2 * min), true);
                }
                return vz.r(bitmap2);
        }
    }
}
