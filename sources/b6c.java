// default package

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.graphics.drawable.shapes.RoundRectShape;
import android.util.StateSet;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class b6c {
    public static final int a = j6c.X5;
    public static float[] b;

    public static float[] a(float... fArr) {
        return fArr.length == 0 ? new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f} : fArr.length == 1 ? new float[]{cm.M(fArr[0]), cm.M(fArr[0]), cm.M(fArr[0]), cm.M(fArr[0]), cm.M(fArr[0]), cm.M(fArr[0]), cm.M(fArr[0]), cm.M(fArr[0])} : fArr.length == 2 ? new float[]{cm.M(fArr[0]), cm.M(fArr[0]), cm.M(fArr[0]), cm.M(fArr[0]), cm.M(fArr[1]), cm.M(fArr[1]), cm.M(fArr[1]), cm.M(fArr[1])} : fArr.length == 3 ? new float[]{cm.M(fArr[0]), cm.M(fArr[0]), cm.M(fArr[1]), cm.M(fArr[1]), cm.M(fArr[2]), cm.M(fArr[2]), cm.M(fArr[2]), cm.M(fArr[2])} : fArr.length < 8 ? new float[]{cm.M(fArr[0]), cm.M(fArr[0]), cm.M(fArr[1]), cm.M(fArr[1]), cm.M(fArr[2]), cm.M(fArr[2]), cm.M(fArr[3]), cm.M(fArr[3])} : new float[]{cm.M(fArr[0]), cm.M(fArr[1]), cm.M(fArr[2]), cm.M(fArr[3]), cm.M(fArr[4]), cm.M(fArr[5]), cm.M(fArr[6]), cm.M(fArr[7])};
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
            fArr2[1] = Math.min(1.0f, Math.max(0.0f, f + (j6c.I.o() ? 0.25f : -0.25f)));
            float[] fArr3 = b;
            fArr3[2] = Math.min(1.0f, Math.max(0.0f, fArr3[2] + (j6c.I.o() ? 0.05f : -0.05f)));
        } else {
            fArr2[2] = Math.min(1.0f, Math.max(0.0f, fArr2[2] + (j6c.I.o() ? 0.1f : -0.1f)));
        }
        return Color.HSVToColor(v18.K1, b);
    }

    public static w2a c(or5 or5Var, int i) {
        ColorStateList colorStateList = new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i});
        or5 or5Var2 = new or5();
        if (or5.c == null) {
            Paint paint = new Paint(1);
            or5.c = paint;
            paint.setColor(-1);
        }
        or5Var2.b = or5.c;
        return new w2a(colorStateList, or5Var, or5Var2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static w2a d(int i, int i2, float... fArr) {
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
        return new w2a(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i2}), colorDrawable, shapeDrawable);
    }

    public static w2a e(int i, float... fArr) {
        return d(i, b(i), fArr);
    }

    public static w2a f(int i, float... fArr) {
        return e(j6c.v0(null, i, false), fArr);
    }
}
