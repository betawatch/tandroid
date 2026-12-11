// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class lu4 implements nv4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lu4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // nv4
    public final Object apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                pu4 pu4Var = (pu4) obj2;
                v9c v9cVar = (v9c) obj;
                if (v9cVar == null) {
                    return null;
                }
                if ((pu4Var.b & 2048) == 0 || !rm2.e(v9cVar.g)) {
                    return v9cVar;
                }
                return null;
            case 1:
                ln7 ln7Var = (ln7) obj2;
                v9c v9cVar2 = (v9c) obj;
                if (v9cVar2 == null) {
                    return null;
                }
                if ((ln7Var.b & 1024) == 0 || !rm2.e(v9cVar2.g)) {
                    return v9cVar2;
                }
                return null;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                int height = bitmap.getHeight();
                int width = bitmap.getWidth();
                xt5 xt5Var = (xt5) ((it4) obj2).c;
                if (!xt5Var.a(Math.max(height, width))) {
                    return bitmap;
                }
                if (xt5Var.a(height)) {
                    height--;
                }
                if (xt5Var.a(width)) {
                    width--;
                }
                return ez.r(Bitmap.createScaledBitmap(bitmap, width, height, true));
            default:
                Bitmap bitmap2 = (Bitmap) obj;
                int width2 = bitmap2.getWidth();
                int i = ((pd) obj2).b;
                if (width2 > i || bitmap2.getHeight() > i) {
                    float f = i;
                    float width3 = bitmap2.getWidth();
                    float height2 = bitmap2.getHeight();
                    float min = Math.min(f / width3, f / height2);
                    bitmap2 = Bitmap.createScaledBitmap(bitmap2, (int) (width3 * min), (int) (height2 * min), true);
                }
                return ez.r(bitmap2);
        }
    }
}
