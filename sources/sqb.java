// default package

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.graphics.drawable.shapes.RoundRectShape;
import android.util.StateSet;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class sqb {
    public static final int a = brb.d6;
    public static float[] b;

    public static float[] a(float... fArr) {
        return fArr.length == 0 ? new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f} : fArr.length == 1 ? new float[]{hm.L(fArr[0]), hm.L(fArr[0]), hm.L(fArr[0]), hm.L(fArr[0]), hm.L(fArr[0]), hm.L(fArr[0]), hm.L(fArr[0]), hm.L(fArr[0])} : fArr.length == 2 ? new float[]{hm.L(fArr[0]), hm.L(fArr[0]), hm.L(fArr[0]), hm.L(fArr[0]), hm.L(fArr[1]), hm.L(fArr[1]), hm.L(fArr[1]), hm.L(fArr[1])} : fArr.length == 3 ? new float[]{hm.L(fArr[0]), hm.L(fArr[0]), hm.L(fArr[1]), hm.L(fArr[1]), hm.L(fArr[2]), hm.L(fArr[2]), hm.L(fArr[2]), hm.L(fArr[2])} : fArr.length < 8 ? new float[]{hm.L(fArr[0]), hm.L(fArr[0]), hm.L(fArr[1]), hm.L(fArr[1]), hm.L(fArr[2]), hm.L(fArr[2]), hm.L(fArr[3]), hm.L(fArr[3])} : new float[]{hm.L(fArr[0]), hm.L(fArr[1]), hm.L(fArr[2]), hm.L(fArr[3]), hm.L(fArr[4]), hm.L(fArr[5]), hm.L(fArr[6]), hm.L(fArr[7])};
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
            fArr2[1] = Math.min(1.0f, Math.max(0.0f, f + (brb.I.o() ? 0.25f : -0.25f)));
            float[] fArr3 = b;
            fArr3[2] = Math.min(1.0f, Math.max(0.0f, fArr3[2] + (brb.I.o() ? 0.05f : -0.05f)));
        } else {
            fArr2[2] = Math.min(1.0f, Math.max(0.0f, fArr2[2] + (brb.I.o() ? 0.1f : -0.1f)));
        }
        return Color.HSVToColor(op7.K1, b);
    }

    public static hg0 c(ds9 ds9Var, int i) {
        ColorStateList colorStateList = new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i});
        ds9 ds9Var2 = new ds9((byte) 1);
        if (ds9.c == null) {
            Paint paint = new Paint(1);
            ds9.c = paint;
            paint.setColor(-1);
        }
        ds9Var2.b = ds9.c;
        return new hg0(colorStateList, ds9Var, ds9Var2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static hg0 d(int i, int i2, float... fArr) {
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
        return new hg0(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i2}), colorDrawable, shapeDrawable);
    }

    public static hg0 e(int i, float... fArr) {
        return d(i, b(i), fArr);
    }

    public static hg0 f(int i, float... fArr) {
        return e(brb.w0(null, i, false), fArr);
    }
}
