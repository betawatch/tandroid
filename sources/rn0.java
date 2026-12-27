// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class rn0 {
    public static final Matrix a = new Matrix();
    public static final RectF b = new RectF();
    public static final RectF c = new RectF();
    public static final ArrayList d = new ArrayList();
    public static final Matrix e = new Matrix();
    public static int f;

    public static void a(av5 av5Var, Canvas canvas, RectF rectF, View view, ViewGroup viewGroup) {
        b(av5Var, canvas, rectF, view, viewGroup, e38.d4);
    }

    public static void b(av5 av5Var, Canvas canvas, RectF rectF, View view, ViewGroup viewGroup, int i) {
        if (i <= 0 || av5Var == null) {
            return;
        }
        RectF rectF2 = c;
        if (ipe.c(view, viewGroup, rectF2)) {
            float f2 = rectF2.left;
            float f3 = rectF2.top;
            RectF rectF3 = b;
            rectF3.set(rectF);
            rectF3.offset(-f2, -f3);
            boolean z = (f2 == 0.0f && f3 == 0.0f) ? false : true;
            boolean z2 = i != 255;
            if (z) {
                canvas.save();
                canvas.translate(f2, f3);
            }
            if (z2) {
                canvas.saveLayerAlpha(rectF3, i);
            }
            av5Var.e(canvas, rectF3);
            if (z2) {
                canvas.restore();
            }
            if (z) {
                canvas.restore();
            }
        }
    }

    public static void c(Canvas canvas, RectF rectF, View view, g42 g42Var) {
        if (view.getVisibility() != 0 || view.getAlpha() <= 0.0f) {
            return;
        }
        int i = f;
        ArrayList arrayList = d;
        if (i == arrayList.size()) {
            arrayList.add(new RectF());
        }
        int i2 = f;
        f = i2 + 1;
        RectF rectF2 = (RectF) arrayList.get(i2);
        int save = canvas.save();
        try {
            canvas.translate(view.getLeft(), view.getTop());
            rectF2.set(rectF);
            rectF2.offset(-view.getLeft(), -view.getTop());
            Matrix matrix = view.getMatrix();
            if (!matrix.isIdentity()) {
                canvas.concat(matrix);
                Matrix matrix2 = e;
                if (matrix.invert(matrix2)) {
                    matrix2.mapRect(rectF2);
                }
            }
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            if (scrollX != 0 || scrollY != 0) {
                canvas.translate(-scrollX, -scrollY);
                rectF2.offset(scrollX, scrollY);
            }
            float alpha = view.getAlpha();
            if (alpha < 1.0f) {
                canvas.saveLayerAlpha(rectF2, (int) (alpha * 255.0f));
            }
            g42Var.a(canvas, rectF2);
        } finally {
            canvas.restoreToCount(save);
            f--;
        }
    }

    public static void d(ab5 ab5Var, View view) {
        Bitmap bitmap;
        if (ab5Var == null || view == null || view.getWidth() == 0 || view.getHeight() == 0 || (bitmap = ab5Var.f) == null || bitmap.isRecycled() || bitmap.getWidth() == 0 || bitmap.getHeight() == 0) {
            return;
        }
        Matrix matrix = a;
        matrix.reset();
        matrix.setScale(view.getWidth() / bitmap.getWidth(), view.getHeight() / bitmap.getHeight());
        ab5Var.c(matrix);
    }

    public static qn0 e(eo0 eo0Var, int i, int i2) {
        return new qn0(i, i2, eo0Var);
    }
}
