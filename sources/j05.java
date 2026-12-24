// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class j05 implements m15 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j05(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // m15
    public final Object apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                n05 n05Var = (n05) obj2;
                nmc nmcVar = (nmc) obj;
                if (nmcVar == null) {
                    return null;
                }
                if ((n05Var.b & 2048) == 0 || !ip2.f(nmcVar.g)) {
                    return nmcVar;
                }
                return null;
            case 1:
                rv7 rv7Var = (rv7) obj2;
                nmc nmcVar2 = (nmc) obj;
                if (nmcVar2 == null) {
                    return null;
                }
                if ((rv7Var.b & 1024) == 0 || !ip2.f(nmcVar2.g)) {
                    return nmcVar2;
                }
                return null;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                int height = bitmap.getHeight();
                int width = bitmap.getWidth();
                y06 y06Var = (y06) ((e6b) obj2).c;
                if (!y06Var.a(Math.max(height, width))) {
                    return bitmap;
                }
                if (y06Var.a(height)) {
                    height--;
                }
                if (y06Var.a(width)) {
                    width--;
                }
                return m00.r(Bitmap.createScaledBitmap(bitmap, width, height, true));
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
                return m00.r(bitmap2);
        }
    }
}
