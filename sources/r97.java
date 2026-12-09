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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class r97 extends FrameLayout {
    public final Matrix a;
    public final float[] b;
    private final Path c;
    public final /* synthetic */ o48 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r97(o48 o48Var, Context context) {
        super(context);
        this.d = o48Var;
        this.a = new Matrix();
        this.b = new float[8];
        this.c = new Path();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        vd2 cell;
        ImageReceiver photoImage;
        o48 o48Var = this.d;
        s97 s97Var = o48Var.t0;
        if (view != o48Var.y0) {
            return super.drawChild(canvas, view, j);
        }
        cell = o48Var.getCell();
        int i = 0;
        if (cell == null || (photoImage = cell.getPhotoImage()) == null) {
            return false;
        }
        Matrix matrix = this.a;
        matrix.reset();
        float max = Math.max(photoImage.N0 / o48Var.A0, photoImage.O0 / o48Var.B0);
        matrix.postScale((o48Var.A0 / o48Var.y0.getWidth()) * max, (o48Var.B0 / o48Var.y0.getHeight()) * max);
        matrix.postTranslate((photoImage.r() + (cell.getX() + s97Var.getX())) - ((o48Var.A0 * max) / 2.0f), (photoImage.s() + (cell.getY() + s97Var.getY())) - ((o48Var.B0 * max) / 2.0f));
        o48Var.y0.setTransform(matrix);
        canvas.save();
        this.c.rewind();
        bm.P.set(cell.getX() + s97Var.getX() + photoImage.L0, cell.getY() + s97Var.getY() + photoImage.M0, photoImage.w() + cell.getX() + s97Var.getX(), photoImage.x() + cell.getY() + s97Var.getY());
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
        o48 o48Var = this.d;
        s97 s97Var = o48Var.t0;
        int measuredWidth = s97Var.getMeasuredWidth();
        for (int i5 = 0; i5 < s97Var.getChildCount(); i5++) {
            View childAt = s97Var.getChildAt(i5);
            int left = childAt.getLeft();
            childAt.getRight();
            if (childAt instanceof vd2) {
                vd2 vd2Var = (vd2) childAt;
                left = childAt.getLeft() + vd2Var.getBoundsLeft();
                childAt.getLeft();
                vd2Var.getBoundsRight();
            } else if (childAt instanceof pm1) {
                pm1 pm1Var = (pm1) childAt;
                left = childAt.getLeft() + pm1Var.getBoundsLeft();
                childAt.getLeft();
                pm1Var.getBoundsRight();
            }
            measuredWidth = Math.min(left, measuredWidth);
        }
        s97Var.layout(-measuredWidth, 0, s97Var.getMeasuredWidth() - measuredWidth, s97Var.getMeasuredHeight());
        TextureView textureView = o48Var.y0;
        if (textureView != null) {
            textureView.layout(0, 0, getMeasuredWidth(), s97Var.getMeasuredHeight());
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int left;
        int boundsRight;
        o48 o48Var = this.d;
        s97 s97Var = o48Var.t0;
        s97Var.measure(i, 0);
        TextureView textureView = o48Var.y0;
        if (textureView != null) {
            textureView.measure(View.MeasureSpec.makeMeasureSpec(s97Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(s97Var.getMeasuredHeight(), TLObject.FLAG_30));
        }
        int measuredWidth = s97Var.getMeasuredWidth();
        int i3 = 0;
        for (int i4 = 0; i4 < s97Var.getChildCount(); i4++) {
            View childAt = s97Var.getChildAt(i4);
            int left2 = childAt.getLeft();
            int right = childAt.getRight();
            if (childAt instanceof vd2) {
                vd2 vd2Var = (vd2) childAt;
                left2 = childAt.getLeft() + vd2Var.getBoundsLeft();
                left = childAt.getLeft();
                boundsRight = vd2Var.getBoundsRight();
            } else if (childAt instanceof pm1) {
                pm1 pm1Var = (pm1) childAt;
                left2 = childAt.getLeft() + pm1Var.getBoundsLeft();
                left = childAt.getLeft();
                boundsRight = pm1Var.getBoundsRight();
            } else {
                measuredWidth = Math.min(left2, measuredWidth);
                i3 = Math.max(right, i3);
            }
            right = boundsRight + left;
            measuredWidth = Math.min(left2, measuredWidth);
            i3 = Math.max(right, i3);
        }
        setMeasuredDimension(i3 - measuredWidth, s97Var.getMeasuredHeight());
    }
}
