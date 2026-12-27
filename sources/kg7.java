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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class kg7 extends FrameLayout {
    public final Matrix a;
    public final float[] b;
    private final Path c;
    public final /* synthetic */ kc8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kg7(kc8 kc8Var, Context context) {
        super(context);
        this.d = kc8Var;
        this.a = new Matrix();
        this.b = new float[8];
        this.c = new Path();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        vf2 cell;
        ImageReceiver photoImage;
        kc8 kc8Var = this.d;
        lg7 lg7Var = kc8Var.w0;
        if (view != kc8Var.B0) {
            return super.drawChild(canvas, view, j);
        }
        cell = kc8Var.getCell();
        int i = 0;
        if (cell == null || (photoImage = cell.getPhotoImage()) == null) {
            return false;
        }
        Matrix matrix = this.a;
        matrix.reset();
        float max = Math.max(photoImage.Q0 / kc8Var.D0, photoImage.R0 / kc8Var.E0);
        matrix.postScale((kc8Var.D0 / kc8Var.B0.getWidth()) * max, (kc8Var.E0 / kc8Var.B0.getHeight()) * max);
        matrix.postTranslate((photoImage.q() + (cell.getX() + lg7Var.getX())) - ((kc8Var.D0 * max) / 2.0f), (photoImage.r() + (cell.getY() + lg7Var.getY())) - ((kc8Var.E0 * max) / 2.0f));
        kc8Var.B0.setTransform(matrix);
        canvas.save();
        this.c.rewind();
        an.P.set(cell.getX() + lg7Var.getX() + photoImage.O0, cell.getY() + lg7Var.getY() + photoImage.P0, photoImage.v() + cell.getX() + lg7Var.getX(), photoImage.w() + cell.getY() + lg7Var.getY());
        while (true) {
            int[] iArr = photoImage.a1;
            int length = iArr.length;
            float[] fArr = this.b;
            if (i >= length) {
                this.c.addRoundRect(an.P, fArr, Path.Direction.CW);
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
        kc8 kc8Var = this.d;
        lg7 lg7Var = kc8Var.w0;
        int measuredWidth = lg7Var.getMeasuredWidth();
        for (int i5 = 0; i5 < lg7Var.getChildCount(); i5++) {
            View childAt = lg7Var.getChildAt(i5);
            int left = childAt.getLeft();
            childAt.getRight();
            if (childAt instanceof vf2) {
                vf2 vf2Var = (vf2) childAt;
                left = childAt.getLeft() + vf2Var.getBoundsLeft();
                childAt.getLeft();
                vf2Var.getBoundsRight();
            } else if (childAt instanceof yn1) {
                yn1 yn1Var = (yn1) childAt;
                left = childAt.getLeft() + yn1Var.getBoundsLeft();
                childAt.getLeft();
                yn1Var.getBoundsRight();
            }
            measuredWidth = Math.min(left, measuredWidth);
        }
        lg7Var.layout(-measuredWidth, 0, lg7Var.getMeasuredWidth() - measuredWidth, lg7Var.getMeasuredHeight());
        TextureView textureView = kc8Var.B0;
        if (textureView != null) {
            textureView.layout(0, 0, getMeasuredWidth(), lg7Var.getMeasuredHeight());
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int left;
        int boundsRight;
        kc8 kc8Var = this.d;
        lg7 lg7Var = kc8Var.w0;
        lg7Var.measure(i, 0);
        TextureView textureView = kc8Var.B0;
        if (textureView != null) {
            textureView.measure(View.MeasureSpec.makeMeasureSpec(lg7Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(lg7Var.getMeasuredHeight(), TLObject.FLAG_30));
        }
        int measuredWidth = lg7Var.getMeasuredWidth();
        int i3 = 0;
        for (int i4 = 0; i4 < lg7Var.getChildCount(); i4++) {
            View childAt = lg7Var.getChildAt(i4);
            int left2 = childAt.getLeft();
            int right = childAt.getRight();
            if (childAt instanceof vf2) {
                vf2 vf2Var = (vf2) childAt;
                left2 = childAt.getLeft() + vf2Var.getBoundsLeft();
                left = childAt.getLeft();
                boundsRight = vf2Var.getBoundsRight();
            } else if (childAt instanceof yn1) {
                yn1 yn1Var = (yn1) childAt;
                left2 = childAt.getLeft() + yn1Var.getBoundsLeft();
                left = childAt.getLeft();
                boundsRight = yn1Var.getBoundsRight();
            } else {
                measuredWidth = Math.min(left2, measuredWidth);
                i3 = Math.max(right, i3);
            }
            right = boundsRight + left;
            measuredWidth = Math.min(left2, measuredWidth);
            i3 = Math.max(right, i3);
        }
        setMeasuredDimension(i3 - measuredWidth, lg7Var.getMeasuredHeight());
    }
}
