// default package

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.graphics.drawable.shapes.RoundRectShape;
import android.util.StateSet;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class d8c {
    public static final int a = l8c.X5;
    public static float[] b;

    public static float[] a(float... fArr) {
        return fArr.length == 0 ? new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f} : fArr.length == 1 ? new float[]{cn.M(fArr[0]), cn.M(fArr[0]), cn.M(fArr[0]), cn.M(fArr[0]), cn.M(fArr[0]), cn.M(fArr[0]), cn.M(fArr[0]), cn.M(fArr[0])} : fArr.length == 2 ? new float[]{cn.M(fArr[0]), cn.M(fArr[0]), cn.M(fArr[0]), cn.M(fArr[0]), cn.M(fArr[1]), cn.M(fArr[1]), cn.M(fArr[1]), cn.M(fArr[1])} : fArr.length == 3 ? new float[]{cn.M(fArr[0]), cn.M(fArr[0]), cn.M(fArr[1]), cn.M(fArr[1]), cn.M(fArr[2]), cn.M(fArr[2]), cn.M(fArr[2]), cn.M(fArr[2])} : fArr.length < 8 ? new float[]{cn.M(fArr[0]), cn.M(fArr[0]), cn.M(fArr[1]), cn.M(fArr[1]), cn.M(fArr[2]), cn.M(fArr[2]), cn.M(fArr[3]), cn.M(fArr[3])} : new float[]{cn.M(fArr[0]), cn.M(fArr[1]), cn.M(fArr[2]), cn.M(fArr[3]), cn.M(fArr[4]), cn.M(fArr[5]), cn.M(fArr[6]), cn.M(fArr[7])};
    }

    public static int b(int i) {
        float[] fArr = b;
        if (fArr == null) {
            fArr = new float[3];
            b = fArr;
        }
        Color.colorToHSV(i, fArr);
        float[] fArr2 = b;
        float f = fArr2[1];
        if (f > 0.01f) {
            fArr2[1] = Math.min(1.0f, Math.max(0.0f, f + (l8c.I.o() ? 0.25f : -0.25f)));
            float[] fArr3 = b;
            fArr3[2] = Math.min(1.0f, Math.max(0.0f, fArr3[2] + (l8c.I.o() ? 0.05f : -0.05f)));
        } else {
            fArr2[2] = Math.min(1.0f, Math.max(0.0f, fArr2[2] + (l8c.I.o() ? 0.1f : -0.1f)));
        }
        return Color.HSVToColor(j38.K1, b);
    }

    public static l4a c(vs5 vs5Var, int i) {
        ColorStateList colorStateList = new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i});
        vs5 vs5Var2 = new vs5();
        if (vs5.c == null) {
            Paint paint = new Paint(1);
            vs5.c = paint;
            paint.setColor(-1);
        }
        vs5Var2.b = vs5.c;
        return new l4a(colorStateList, vs5Var, vs5Var2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static l4a d(int i, int i2, float... fArr) {
        ColorDrawable colorDrawable;
        ShapeDrawable shapeDrawable;
        if (i != 0) {
            int i3 = 0;
            while (true) {
                if (i3 >= Math.min(8, fArr.length)) {
                    colorDrawable = new ColorDrawable(i);
                    break;
                }
                if (fArr[i3] > 0.0f) {
                    ShapeDrawable shapeDrawable2 = new ShapeDrawable(new RoundRectShape(a(fArr), null, null));
                    shapeDrawable2.getPaint().setColor(i);
                    colorDrawable = shapeDrawable2;
                    break;
                }
                i3++;
            }
        } else {
            colorDrawable = null;
        }
        int i4 = 0;
        while (true) {
            if (i4 >= Math.min(8, fArr.length)) {
                shapeDrawable = new ShapeDrawable(new RectShape());
                shapeDrawable.getPaint().setColor(-1);
                break;
            }
            if (fArr[i4] > 0.0f) {
                shapeDrawable = new ShapeDrawable(new RoundRectShape(a(fArr), null, null));
                shapeDrawable.getPaint().setColor(-1);
                break;
            }
            i4++;
        }
        return new l4a(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i2}), colorDrawable, shapeDrawable);
    }

    public static l4a e(int i, float... fArr) {
        return d(i, b(i), fArr);
    }

    public static l4a f(int i, float... fArr) {
        return e(l8c.v0(null, i, false), fArr);
    }
}
