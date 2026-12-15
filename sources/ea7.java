// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ea7 extends FrameLayout {
    public final Matrix a;
    public final float[] b;
    private final Path c;
    public final /* synthetic */ j58 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ea7(j58 j58Var, Context context) {
        super(context);
        this.d = j58Var;
        this.a = new Matrix();
        this.b = new float[8];
        this.c = new Path();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        yd2 cell;
        ImageReceiver photoImage;
        j58 j58Var = this.d;
        fa7 fa7Var = j58Var.t0;
        if (view != j58Var.y0) {
            return super.drawChild(canvas, view, j);
        }
        cell = j58Var.getCell();
        int i = 0;
        if (cell == null || (photoImage = cell.getPhotoImage()) == null) {
            return false;
        }
        Matrix matrix = this.a;
        matrix.reset();
        float max = Math.max(photoImage.N0 / j58Var.A0, photoImage.O0 / j58Var.B0);
        matrix.postScale((j58Var.A0 / j58Var.y0.getWidth()) * max, (j58Var.B0 / j58Var.y0.getHeight()) * max);
        matrix.postTranslate((photoImage.r() + (cell.getX() + fa7Var.getX())) - ((j58Var.A0 * max) / 2.0f), (photoImage.s() + (cell.getY() + fa7Var.getY())) - ((j58Var.B0 * max) / 2.0f));
        j58Var.y0.setTransform(matrix);
        canvas.save();
        this.c.rewind();
        bm.P.set(cell.getX() + fa7Var.getX() + photoImage.L0, cell.getY() + fa7Var.getY() + photoImage.M0, photoImage.w() + cell.getX() + fa7Var.getX(), photoImage.x() + cell.getY() + fa7Var.getY());
        while (true) {
            int[] iArr = photoImage.X0;
            int length = iArr.length;
            float[] fArr = this.b;
            if (i >= length) {
                this.c.addRoundRect(bm.P, fArr, Path.Direction.CW);
                canvas.clipPath(this.c);
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            }
            int i2 = i << 1;
            float f = iArr[i];
            fArr[i2] = f;
            fArr[i2 + 1] = f;
            i++;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        j58 j58Var = this.d;
        fa7 fa7Var = j58Var.t0;
        int measuredWidth = fa7Var.getMeasuredWidth();
        for (int i5 = 0; i5 < fa7Var.getChildCount(); i5++) {
            View childAt = fa7Var.getChildAt(i5);
            int left = childAt.getLeft();
            childAt.getRight();
            if (childAt instanceof yd2) {
                yd2 yd2Var = (yd2) childAt;
                left = childAt.getLeft() + yd2Var.getBoundsLeft();
                childAt.getLeft();
                yd2Var.getBoundsRight();
            } else if (childAt instanceof lm1) {
                lm1 lm1Var = (lm1) childAt;
                left = childAt.getLeft() + lm1Var.getBoundsLeft();
                childAt.getLeft();
                lm1Var.getBoundsRight();
            }
            measuredWidth = Math.min(left, measuredWidth);
        }
        fa7Var.layout(-measuredWidth, 0, fa7Var.getMeasuredWidth() - measuredWidth, fa7Var.getMeasuredHeight());
        TextureView textureView = j58Var.y0;
        if (textureView != null) {
            textureView.layout(0, 0, getMeasuredWidth(), fa7Var.getMeasuredHeight());
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int left;
        int boundsRight;
        j58 j58Var = this.d;
        fa7 fa7Var = j58Var.t0;
        fa7Var.measure(i, 0);
        TextureView textureView = j58Var.y0;
        if (textureView != null) {
            textureView.measure(View.MeasureSpec.makeMeasureSpec(fa7Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(fa7Var.getMeasuredHeight(), TLObject.FLAG_30));
        }
        int measuredWidth = fa7Var.getMeasuredWidth();
        int i3 = 0;
        for (int i4 = 0; i4 < fa7Var.getChildCount(); i4++) {
            View childAt = fa7Var.getChildAt(i4);
            int left2 = childAt.getLeft();
            int right = childAt.getRight();
            if (childAt instanceof yd2) {
                yd2 yd2Var = (yd2) childAt;
                left2 = childAt.getLeft() + yd2Var.getBoundsLeft();
                left = childAt.getLeft();
                boundsRight = yd2Var.getBoundsRight();
            } else if (childAt instanceof lm1) {
                lm1 lm1Var = (lm1) childAt;
                left2 = childAt.getLeft() + lm1Var.getBoundsLeft();
                left = childAt.getLeft();
                boundsRight = lm1Var.getBoundsRight();
            } else {
                measuredWidth = Math.min(left2, measuredWidth);
                i3 = Math.max(right, i3);
            }
            right = boundsRight + left;
            measuredWidth = Math.min(left2, measuredWidth);
            i3 = Math.max(right, i3);
        }
        setMeasuredDimension(i3 - measuredWidth, fa7Var.getMeasuredHeight());
    }
}
