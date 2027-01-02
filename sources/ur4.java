// default package

import android.graphics.Bitmap;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class ur4 implements xs4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ur4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // xs4
    public final Object apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                yr4 yr4Var = (yr4) obj2;
                h8f h8fVar = (h8f) obj;
                if (h8fVar == null) {
                    return null;
                }
                if ((yr4Var.b & 2048) == 0 || !dk2.f(h8fVar.g)) {
                    return h8fVar;
                }
                return null;
            case 1:
                l36 l36Var = (l36) obj2;
                Map.Entry entry = (Map.Entry) obj;
                l36Var.getClass();
                entry.getClass();
                return new rm6(entry, l36Var);
            case 2:
                ui7 ui7Var = (ui7) obj2;
                h8f h8fVar2 = (h8f) obj;
                if (h8fVar2 == null) {
                    return null;
                }
                if ((ui7Var.b & 1024) == 0 || !dk2.f(h8fVar2.g)) {
                    return h8fVar2;
                }
                return null;
            case 3:
                Bitmap bitmap = (Bitmap) obj;
                int height = bitmap.getHeight();
                int width = bitmap.getWidth();
                up5 up5Var = (up5) ((lq8) obj2).c;
                if (!up5Var.a(Math.max(height, width))) {
                    return bitmap;
                }
                if (up5Var.a(height)) {
                    height--;
                }
                if (up5Var.a(width)) {
                    width--;
                }
                return qz.r(Bitmap.createScaledBitmap(bitmap, width, height, true));
            default:
                Bitmap bitmap2 = (Bitmap) obj;
                int width2 = bitmap2.getWidth();
                int i = ((pe) obj2).b;
                if (width2 > i || bitmap2.getHeight() > i) {
                    float f = i;
                    float width3 = bitmap2.getWidth();
                    float height2 = bitmap2.getHeight();
                    float min = Math.min(f / width3, f / height2);
                    bitmap2 = Bitmap.createScaledBitmap(bitmap2, (int) (width3 * min), (int) (height2 * min), true);
                }
                return qz.r(bitmap2);
        }
    }
}
