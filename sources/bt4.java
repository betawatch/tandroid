// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class bt4 implements cu4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bt4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // cu4
    public final Object apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ft4 ft4Var = (ft4) obj2;
                u6c u6cVar = (u6c) obj;
                if (u6cVar == null) {
                    return null;
                }
                if ((ft4Var.b & 2048) == 0 || !ul2.e(u6cVar.g)) {
                    return u6cVar;
                }
                return null;
            case 1:
                ll7 ll7Var = (ll7) obj2;
                u6c u6cVar2 = (u6c) obj;
                if (u6cVar2 == null) {
                    return null;
                }
                if ((ll7Var.b & 1024) == 0 || !ul2.e(u6cVar2.g)) {
                    return u6cVar2;
                }
                return null;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                int height = bitmap.getHeight();
                int width = bitmap.getWidth();
                kr5 kr5Var = (kr5) ((jl4) obj2).c;
                if (!kr5Var.a(Math.max(height, width))) {
                    return bitmap;
                }
                if (kr5Var.a(height)) {
                    height--;
                }
                if (kr5Var.a(width)) {
                    width--;
                }
                return hy.r(Bitmap.createScaledBitmap(bitmap, width, height, true));
            default:
                Bitmap bitmap2 = (Bitmap) obj;
                int width2 = bitmap2.getWidth();
                int i = ((dd) obj2).b;
                if (width2 > i || bitmap2.getHeight() > i) {
                    float f = i;
                    float width3 = bitmap2.getWidth();
                    float height2 = bitmap2.getHeight();
                    float min = Math.min(f / width3, f / height2);
                    bitmap2 = Bitmap.createScaledBitmap(bitmap2, (int) (width3 * min), (int) (height2 * min), true);
                }
                return hy.r(bitmap2);
        }
    }
}
