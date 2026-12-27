// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class rn0 {
    public static final Matrix a = new Matrix();
    public static final RectF b = new RectF();
    public static final RectF c = new RectF();
    public static final ArrayList d = new ArrayList();
    public static final Matrix e = new Matrix();
    public static int f;

    public static void a(yu5 yu5Var, Canvas canvas, RectF rectF, View view, ViewGroup viewGroup) {
        b(yu5Var, canvas, rectF, view, viewGroup, q28.d4);
    }

    public static void b(yu5 yu5Var, Canvas canvas, RectF rectF, View view, ViewGroup viewGroup, int i) {
        if (i <= 0 || yu5Var == null) {
            return;
        }
        RectF rectF2 = c;
        if (tne.c(view, viewGroup, rectF2)) {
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
            yu5Var.e(canvas, rectF3);
            if (z2) {
                canvas.restore();
            }
            if (z) {
                canvas.restore();
            }
        }
    }

    public static void c(Canvas canvas, RectF rectF, View view, f42 f42Var) {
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
            f42Var.a(canvas, rectF2);
        } finally {
            canvas.restoreToCount(save);
            f--;
        }
    }

    public static void d(za5 za5Var, View view) {
        Bitmap bitmap;
        if (za5Var == null || view == null || view.getWidth() == 0 || view.getHeight() == 0 || (bitmap = za5Var.f) == null || bitmap.isRecycled() || bitmap.getWidth() == 0 || bitmap.getHeight() == 0) {
            return;
        }
        Matrix matrix = a;
        matrix.reset();
        matrix.setScale(view.getWidth() / bitmap.getWidth(), view.getHeight() / bitmap.getHeight());
        za5Var.c(matrix);
    }

    public static qn0 e(eo0 eo0Var, int i, int i2) {
        return new qn0(i, i2, eo0Var);
    }
}
