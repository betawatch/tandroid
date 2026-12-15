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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class da7 extends FrameLayout {
    public final Matrix a;
    public final float[] b;
    private final Path c;
    public final /* synthetic */ i58 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public da7(i58 i58Var, Context context) {
        super(context);
        this.d = i58Var;
        this.a = new Matrix();
        this.b = new float[8];
        this.c = new Path();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        yd2 cell;
        ImageReceiver photoImage;
        i58 i58Var = this.d;
        ea7 ea7Var = i58Var.t0;
        if (view != i58Var.y0) {
            return super.drawChild(canvas, view, j);
        }
        cell = i58Var.getCell();
        int i = 0;
        if (cell == null || (photoImage = cell.getPhotoImage()) == null) {
            return false;
        }
        Matrix matrix = this.a;
        matrix.reset();
        float max = Math.max(photoImage.N0 / i58Var.A0, photoImage.O0 / i58Var.B0);
        matrix.postScale((i58Var.A0 / i58Var.y0.getWidth()) * max, (i58Var.B0 / i58Var.y0.getHeight()) * max);
        matrix.postTranslate((photoImage.r() + (cell.getX() + ea7Var.getX())) - ((i58Var.A0 * max) / 2.0f), (photoImage.s() + (cell.getY() + ea7Var.getY())) - ((i58Var.B0 * max) / 2.0f));
        i58Var.y0.setTransform(matrix);
        canvas.save();
        this.c.rewind();
        bm.P.set(cell.getX() + ea7Var.getX() + photoImage.L0, cell.getY() + ea7Var.getY() + photoImage.M0, photoImage.w() + cell.getX() + ea7Var.getX(), photoImage.x() + cell.getY() + ea7Var.getY());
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
        i58 i58Var = this.d;
        ea7 ea7Var = i58Var.t0;
        int measuredWidth = ea7Var.getMeasuredWidth();
        for (int i5 = 0; i5 < ea7Var.getChildCount(); i5++) {
            View childAt = ea7Var.getChildAt(i5);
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
        ea7Var.layout(-measuredWidth, 0, ea7Var.getMeasuredWidth() - measuredWidth, ea7Var.getMeasuredHeight());
        TextureView textureView = i58Var.y0;
        if (textureView != null) {
            textureView.layout(0, 0, getMeasuredWidth(), ea7Var.getMeasuredHeight());
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int left;
        int boundsRight;
        i58 i58Var = this.d;
        ea7 ea7Var = i58Var.t0;
        ea7Var.measure(i, 0);
        TextureView textureView = i58Var.y0;
        if (textureView != null) {
            textureView.measure(View.MeasureSpec.makeMeasureSpec(ea7Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ea7Var.getMeasuredHeight(), TLObject.FLAG_30));
        }
        int measuredWidth = ea7Var.getMeasuredWidth();
        int i3 = 0;
        for (int i4 = 0; i4 < ea7Var.getChildCount(); i4++) {
            View childAt = ea7Var.getChildAt(i4);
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
        setMeasuredDimension(i3 - measuredWidth, ea7Var.getMeasuredHeight());
    }
}
