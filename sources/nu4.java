// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class nu4 implements pv4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nu4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // pv4
    public final Object apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ru4 ru4Var = (ru4) obj2;
                bac bacVar = (bac) obj;
                if (bacVar == null) {
                    return null;
                }
                if ((ru4Var.b & 2048) == 0 || !rm2.e(bacVar.g)) {
                    return bacVar;
                }
                return null;
            case 1:
                yn7 yn7Var = (yn7) obj2;
                bac bacVar2 = (bac) obj;
                if (bacVar2 == null) {
                    return null;
                }
                if ((yn7Var.b & 1024) == 0 || !rm2.e(bacVar2.g)) {
                    return bacVar2;
                }
                return null;
            case 2:
                Bitmap bitmap = (Bitmap) obj;
                int height = bitmap.getHeight();
                int width = bitmap.getWidth();
                yt5 yt5Var = (yt5) ((kt4) obj2).c;
                if (!yt5Var.a(Math.max(height, width))) {
                    return bitmap;
                }
                if (yt5Var.a(height)) {
                    height--;
                }
                if (yt5Var.a(width)) {
                    width--;
                }
                return gz.r(Bitmap.createScaledBitmap(bitmap, width, height, true));
            default:
                Bitmap bitmap2 = (Bitmap) obj;
                int width2 = bitmap2.getWidth();
                int i = ((qd) obj2).b;
                if (width2 > i || bitmap2.getHeight() > i) {
                    float f = i;
                    float width3 = bitmap2.getWidth();
                    float height2 = bitmap2.getHeight();
                    float min = Math.min(f / width3, f / height2);
                    bitmap2 = Bitmap.createScaledBitmap(bitmap2, (int) (width3 * min), (int) (height2 * min), true);
                }
                return gz.r(bitmap2);
        }
    }
}
