// default package

import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class aw3 {
    public static czb a(int i) {
        try {
            czb czbVar = new czb();
            vyb vybVar = new vyb(256.0f, 256.0f, 204.8f);
            czbVar.a.add(vybVar);
            czbVar.b.put(vybVar, new Paint(1));
            czbVar.d = 512;
            czbVar.e = 512;
            czbVar.d(0.65f, i, null);
            return czbVar;
        } catch (Exception e) {
            lk4.g(e, true);
            return null;
        }
    }

    public static czb b(int i) {
        Path path = new Path();
        path.addRect(0.0f, 0.0f, 512.0f, 512.0f, Path.Direction.CW);
        path.close();
        czb czbVar = new czb();
        czbVar.a.add(path);
        czbVar.b.put(path, new Paint(1));
        czbVar.d = 512;
        czbVar.e = 512;
        czbVar.d(1.0f, i, null);
        return czbVar;
    }

    public static czb c(float f, int i) {
        czb g = dzb.g(R.raw.map_placeholder, -65536);
        if (g != null) {
            g.d(f, i, null);
        }
        return g;
    }

    public static czb d(ArrayList arrayList, int i, float f, boolean z) {
        int size = arrayList.size();
        int i2 = 512;
        TLRPC.TL_photoPathSize tL_photoPathSize = null;
        int i3 = 512;
        for (int i4 = 0; i4 < size; i4++) {
            TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) arrayList.get(i4);
            if (photoSize instanceof TLRPC.TL_photoPathSize) {
                tL_photoPathSize = (TLRPC.TL_photoPathSize) photoSize;
            } else if ((photoSize instanceof TLRPC.TL_photoSize) && z) {
                i2 = photoSize.w;
                i3 = photoSize.h;
            }
        }
        if (tL_photoPathSize == null || i2 == 0 || i3 == 0) {
            return null;
        }
        czb i5 = dzb.i(i2, i3, tL_photoPathSize.svgPath);
        if (i5 != null) {
            i5.d(f, i, null);
        }
        return i5;
    }

    public static czb e(TLRPC.Document document, int i, float f) {
        return f(document, i, f, null);
    }

    public static czb f(TLRPC.Document document, int i, float f, bqd bqdVar) {
        int i2;
        int i3;
        if (document == null) {
            return null;
        }
        int size = document.thumbs.size();
        for (int i4 = 0; i4 < size; i4++) {
            TLRPC.PhotoSize photoSize = document.thumbs.get(i4);
            if (photoSize instanceof TLRPC.TL_photoPathSize) {
                int size2 = document.attributes.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i5);
                    if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                        i2 = documentAttribute.w;
                        i3 = documentAttribute.h;
                        break;
                    }
                }
                i2 = 512;
                i3 = 512;
                if (i2 == 0 || i3 == 0) {
                    return null;
                }
                czb i6 = dzb.i((int) (i2 * 1.0f), (int) (i3 * 1.0f), ((TLRPC.TL_photoPathSize) photoSize).svgPath);
                if (i6 != null) {
                    i6.d(f, i, bqdVar);
                }
                return i6;
            }
        }
        return null;
    }
}
