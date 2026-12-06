// default package

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.graphics.drawable.shapes.RoundRectShape;
import android.util.StateSet;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class jvb {
    public static final int a = svb.d6;
    public static float[] b;

    public static float[] a(float... fArr) {
        return fArr.length == 0 ? new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f} : fArr.length == 1 ? new float[]{ul.M(fArr[0]), ul.M(fArr[0]), ul.M(fArr[0]), ul.M(fArr[0]), ul.M(fArr[0]), ul.M(fArr[0]), ul.M(fArr[0]), ul.M(fArr[0])} : fArr.length == 2 ? new float[]{ul.M(fArr[0]), ul.M(fArr[0]), ul.M(fArr[0]), ul.M(fArr[0]), ul.M(fArr[1]), ul.M(fArr[1]), ul.M(fArr[1]), ul.M(fArr[1])} : fArr.length == 3 ? new float[]{ul.M(fArr[0]), ul.M(fArr[0]), ul.M(fArr[1]), ul.M(fArr[1]), ul.M(fArr[2]), ul.M(fArr[2]), ul.M(fArr[2]), ul.M(fArr[2])} : fArr.length < 8 ? new float[]{ul.M(fArr[0]), ul.M(fArr[0]), ul.M(fArr[1]), ul.M(fArr[1]), ul.M(fArr[2]), ul.M(fArr[2]), ul.M(fArr[3]), ul.M(fArr[3])} : new float[]{ul.M(fArr[0]), ul.M(fArr[1]), ul.M(fArr[2]), ul.M(fArr[3]), ul.M(fArr[4]), ul.M(fArr[5]), ul.M(fArr[6]), ul.M(fArr[7])};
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
            fArr2[1] = Math.min(1.0f, Math.max(0.0f, f + (svb.I.o() ? 0.25f : -0.25f)));
            float[] fArr3 = b;
            fArr3[2] = Math.min(1.0f, Math.max(0.0f, fArr3[2] + (svb.I.o() ? 0.05f : -0.05f)));
        } else {
            fArr2[2] = Math.min(1.0f, Math.max(0.0f, fArr2[2] + (svb.I.o() ? 0.1f : -0.1f)));
        }
        return Color.HSVToColor(yt7.K1, b);
    }

    public static kg0 c(nw9 nw9Var, int i) {
        ColorStateList colorStateList = new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i});
        nw9 nw9Var2 = new nw9((byte) 1);
        if (nw9.c == null) {
            Paint paint = new Paint(1);
            nw9.c = paint;
            paint.setColor(-1);
        }
        nw9Var2.b = nw9.c;
        return new kg0(colorStateList, nw9Var, nw9Var2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static kg0 d(int i, int i2, float... fArr) {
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
        return new kg0(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i2}), colorDrawable, shapeDrawable);
    }

    public static kg0 e(int i, float... fArr) {
        return d(i, b(i), fArr);
    }

    public static kg0 f(int i, float... fArr) {
        return e(svb.x0(null, i, false), fArr);
    }
}
