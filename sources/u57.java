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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class u57 extends FrameLayout {
    public final Matrix a;
    public final float[] b;
    private final Path c;
    public final /* synthetic */ cz7 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u57(cz7 cz7Var, Context context) {
        super(context);
        this.d = cz7Var;
        this.a = new Matrix();
        this.b = new float[8];
        this.c = new Path();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        bd2 cell;
        ImageReceiver photoImage;
        cz7 cz7Var = this.d;
        v57 v57Var = cz7Var.t0;
        if (view != cz7Var.y0) {
            return super.drawChild(canvas, view, j);
        }
        cell = cz7Var.getCell();
        int i = 0;
        if (cell == null || (photoImage = cell.getPhotoImage()) == null) {
            return false;
        }
        Matrix matrix = this.a;
        matrix.reset();
        float max = Math.max(photoImage.N0 / cz7Var.A0, photoImage.O0 / cz7Var.B0);
        matrix.postScale((cz7Var.A0 / cz7Var.y0.getWidth()) * max, (cz7Var.B0 / cz7Var.y0.getHeight()) * max);
        matrix.postTranslate((photoImage.r() + (cell.getX() + v57Var.getX())) - ((cz7Var.A0 * max) / 2.0f), (photoImage.s() + (cell.getY() + v57Var.getY())) - ((cz7Var.B0 * max) / 2.0f));
        cz7Var.y0.setTransform(matrix);
        canvas.save();
        this.c.rewind();
        hm.P.set(cell.getX() + v57Var.getX() + photoImage.L0, cell.getY() + v57Var.getY() + photoImage.M0, photoImage.w() + cell.getX() + v57Var.getX(), photoImage.x() + cell.getY() + v57Var.getY());
        while (true) {
            int[] iArr = photoImage.X0;
            int length = iArr.length;
            float[] fArr = this.b;
            if (i >= length) {
                this.c.addRoundRect(hm.P, fArr, Path.Direction.CW);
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
        cz7 cz7Var = this.d;
        v57 v57Var = cz7Var.t0;
        int measuredWidth = v57Var.getMeasuredWidth();
        for (int i5 = 0; i5 < v57Var.getChildCount(); i5++) {
            View childAt = v57Var.getChildAt(i5);
            int left = childAt.getLeft();
            childAt.getRight();
            if (childAt instanceof bd2) {
                bd2 bd2Var = (bd2) childAt;
                left = childAt.getLeft() + bd2Var.getBoundsLeft();
                childAt.getLeft();
                bd2Var.getBoundsRight();
            } else if (childAt instanceof dm1) {
                dm1 dm1Var = (dm1) childAt;
                left = childAt.getLeft() + dm1Var.getBoundsLeft();
                childAt.getLeft();
                dm1Var.getBoundsRight();
            }
            measuredWidth = Math.min(left, measuredWidth);
        }
        v57Var.layout(-measuredWidth, 0, v57Var.getMeasuredWidth() - measuredWidth, v57Var.getMeasuredHeight());
        TextureView textureView = cz7Var.y0;
        if (textureView != null) {
            textureView.layout(0, 0, getMeasuredWidth(), v57Var.getMeasuredHeight());
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int left;
        int boundsRight;
        cz7 cz7Var = this.d;
        v57 v57Var = cz7Var.t0;
        v57Var.measure(i, 0);
        TextureView textureView = cz7Var.y0;
        if (textureView != null) {
            textureView.measure(View.MeasureSpec.makeMeasureSpec(v57Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(v57Var.getMeasuredHeight(), TLObject.FLAG_30));
        }
        int measuredWidth = v57Var.getMeasuredWidth();
        int i3 = 0;
        for (int i4 = 0; i4 < v57Var.getChildCount(); i4++) {
            View childAt = v57Var.getChildAt(i4);
            int left2 = childAt.getLeft();
            int right = childAt.getRight();
            if (childAt instanceof bd2) {
                bd2 bd2Var = (bd2) childAt;
                left2 = childAt.getLeft() + bd2Var.getBoundsLeft();
                left = childAt.getLeft();
                boundsRight = bd2Var.getBoundsRight();
            } else if (childAt instanceof dm1) {
                dm1 dm1Var = (dm1) childAt;
                left2 = childAt.getLeft() + dm1Var.getBoundsLeft();
                left = childAt.getLeft();
                boundsRight = dm1Var.getBoundsRight();
            } else {
                measuredWidth = Math.min(left2, measuredWidth);
                i3 = Math.max(right, i3);
            }
            right = boundsRight + left;
            measuredWidth = Math.min(left2, measuredWidth);
            i3 = Math.max(right, i3);
        }
        setMeasuredDimension(i3 - measuredWidth, v57Var.getMeasuredHeight());
    }
}
