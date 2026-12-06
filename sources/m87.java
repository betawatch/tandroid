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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class m87 extends FrameLayout {
    public final Matrix a;
    public final float[] b;
    private final Path c;
    public final /* synthetic */ h38 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m87(h38 h38Var, Context context) {
        super(context);
        this.d = h38Var;
        this.a = new Matrix();
        this.b = new float[8];
        this.c = new Path();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        qd2 cell;
        ImageReceiver photoImage;
        h38 h38Var = this.d;
        n87 n87Var = h38Var.t0;
        if (view != h38Var.y0) {
            return super.drawChild(canvas, view, j);
        }
        cell = h38Var.getCell();
        int i = 0;
        if (cell == null || (photoImage = cell.getPhotoImage()) == null) {
            return false;
        }
        Matrix matrix = this.a;
        matrix.reset();
        float max = Math.max(photoImage.N0 / h38Var.A0, photoImage.O0 / h38Var.B0);
        matrix.postScale((h38Var.A0 / h38Var.y0.getWidth()) * max, (h38Var.B0 / h38Var.y0.getHeight()) * max);
        matrix.postTranslate((photoImage.r() + (cell.getX() + n87Var.getX())) - ((h38Var.A0 * max) / 2.0f), (photoImage.s() + (cell.getY() + n87Var.getY())) - ((h38Var.B0 * max) / 2.0f));
        h38Var.y0.setTransform(matrix);
        canvas.save();
        this.c.rewind();
        ul.P.set(cell.getX() + n87Var.getX() + photoImage.L0, cell.getY() + n87Var.getY() + photoImage.M0, photoImage.w() + cell.getX() + n87Var.getX(), photoImage.x() + cell.getY() + n87Var.getY());
        while (true) {
            int[] iArr = photoImage.X0;
            int length = iArr.length;
            float[] fArr = this.b;
            if (i >= length) {
                this.c.addRoundRect(ul.P, fArr, Path.Direction.CW);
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
        h38 h38Var = this.d;
        n87 n87Var = h38Var.t0;
        int measuredWidth = n87Var.getMeasuredWidth();
        for (int i5 = 0; i5 < n87Var.getChildCount(); i5++) {
            View childAt = n87Var.getChildAt(i5);
            int left = childAt.getLeft();
            childAt.getRight();
            if (childAt instanceof qd2) {
                qd2 qd2Var = (qd2) childAt;
                left = childAt.getLeft() + qd2Var.getBoundsLeft();
                childAt.getLeft();
                qd2Var.getBoundsRight();
            } else if (childAt instanceof km1) {
                km1 km1Var = (km1) childAt;
                left = childAt.getLeft() + km1Var.getBoundsLeft();
                childAt.getLeft();
                km1Var.getBoundsRight();
            }
            measuredWidth = Math.min(left, measuredWidth);
        }
        n87Var.layout(-measuredWidth, 0, n87Var.getMeasuredWidth() - measuredWidth, n87Var.getMeasuredHeight());
        TextureView textureView = h38Var.y0;
        if (textureView != null) {
            textureView.layout(0, 0, getMeasuredWidth(), n87Var.getMeasuredHeight());
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int left;
        int boundsRight;
        h38 h38Var = this.d;
        n87 n87Var = h38Var.t0;
        n87Var.measure(i, 0);
        TextureView textureView = h38Var.y0;
        if (textureView != null) {
            textureView.measure(View.MeasureSpec.makeMeasureSpec(n87Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(n87Var.getMeasuredHeight(), TLObject.FLAG_30));
        }
        int measuredWidth = n87Var.getMeasuredWidth();
        int i3 = 0;
        for (int i4 = 0; i4 < n87Var.getChildCount(); i4++) {
            View childAt = n87Var.getChildAt(i4);
            int left2 = childAt.getLeft();
            int right = childAt.getRight();
            if (childAt instanceof qd2) {
                qd2 qd2Var = (qd2) childAt;
                left2 = childAt.getLeft() + qd2Var.getBoundsLeft();
                left = childAt.getLeft();
                boundsRight = qd2Var.getBoundsRight();
            } else if (childAt instanceof km1) {
                km1 km1Var = (km1) childAt;
                left2 = childAt.getLeft() + km1Var.getBoundsLeft();
                left = childAt.getLeft();
                boundsRight = km1Var.getBoundsRight();
            } else {
                measuredWidth = Math.min(left2, measuredWidth);
                i3 = Math.max(right, i3);
            }
            right = boundsRight + left;
            measuredWidth = Math.min(left2, measuredWidth);
            i3 = Math.max(right, i3);
        }
        setMeasuredDimension(i3 - measuredWidth, n87Var.getMeasuredHeight());
    }
}
