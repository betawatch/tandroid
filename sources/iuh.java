// default package

import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class iuh {
    public static aeb a(int i) {
        try {
            aeb aebVar = new aeb();
            tdb tdbVar = new tdb(256.0f, 256.0f, 204.8f);
            aebVar.a.add(tdbVar);
            aebVar.b.put(tdbVar, new Paint(1));
            aebVar.d = 512;
            aebVar.e = 512;
            aebVar.d(0.65f, i, null);
            return aebVar;
        } catch (Exception e) {
            xc4.g(e, true);
            return null;
        }
    }

    public static aeb b(int i) {
        Path path = new Path();
        path.addRect(0.0f, 0.0f, 512.0f, 512.0f, Path.Direction.CW);
        path.close();
        aeb aebVar = new aeb();
        aebVar.a.add(path);
        aebVar.b.put(path, new Paint(1));
        aebVar.d = 512;
        aebVar.e = 512;
        aebVar.d(1.0f, i, null);
        return aebVar;
    }

    public static aeb c(float f, int i) {
        aeb g = beb.g(R.raw.map_placeholder, -65536);
        if (g != null) {
            g.d(f, i, null);
        }
        return g;
    }

    public static aeb d(dsb dsbVar, int i, float f) {
        return e(dsbVar, i, f, null);
    }

    public static aeb e(dsb dsbVar, int i, float f, ave aveVar) {
        int i2;
        int i3;
        if (dsbVar == null) {
            return null;
        }
        int size = dsbVar.thumbs.size();
        for (int i4 = 0; i4 < size; i4++) {
            qnc qncVar = dsbVar.thumbs.get(i4);
            if (qncVar instanceof tnc) {
                int size2 = dsbVar.attributes.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    esb esbVar = dsbVar.attributes.get(i5);
                    if ((esbVar instanceof lsb) || (esbVar instanceof psb)) {
                        i2 = esbVar.w;
                        i3 = esbVar.h;
                        break;
                    }
                }
                i2 = 512;
                i3 = 512;
                if (i2 == 0 || i3 == 0) {
                    return null;
                }
                aeb i6 = beb.i((int) (i2 * 1.0f), (int) (i3 * 1.0f), ((tnc) qncVar).svgPath);
                if (i6 != null) {
                    i6.d(f, i, aveVar);
                }
                return i6;
            }
        }
        return null;
    }

    public static aeb f(ArrayList arrayList, int i, float f, boolean z) {
        int size = arrayList.size();
        int i2 = 512;
        tnc tncVar = null;
        int i3 = 512;
        for (int i4 = 0; i4 < size; i4++) {
            qnc qncVar = (qnc) arrayList.get(i4);
            if (qncVar instanceof tnc) {
                tncVar = (tnc) qncVar;
            } else if ((qncVar instanceof unc) && z) {
                i2 = qncVar.w;
                i3 = qncVar.h;
            }
        }
        if (tncVar == null || i2 == 0 || i3 == 0) {
            return null;
        }
        aeb i5 = beb.i(i2, i3, tncVar.svgPath);
        if (i5 != null) {
            i5.d(f, i, null);
        }
        return i5;
    }
}
