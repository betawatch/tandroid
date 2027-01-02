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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class t47 extends FrameLayout {
    public final Matrix a;
    public final float[] b;
    private final Path c;
    public final /* synthetic */ j08 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t47(j08 j08Var, Context context) {
        super(context);
        this.d = j08Var;
        this.a = new Matrix();
        this.b = new float[8];
        this.c = new Path();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        nb2 cell;
        ImageReceiver photoImage;
        j08 j08Var = this.d;
        u47 u47Var = j08Var.w0;
        if (view != j08Var.B0) {
            return super.drawChild(canvas, view, j);
        }
        cell = j08Var.getCell();
        int i = 0;
        if (cell == null || (photoImage = cell.getPhotoImage()) == null) {
            return false;
        }
        Matrix matrix = this.a;
        matrix.reset();
        float max = Math.max(photoImage.Q0 / j08Var.D0, photoImage.R0 / j08Var.E0);
        matrix.postScale((j08Var.D0 / j08Var.B0.getWidth()) * max, (j08Var.E0 / j08Var.B0.getHeight()) * max);
        matrix.postTranslate((photoImage.q() + (cell.getX() + u47Var.getX())) - ((j08Var.D0 * max) / 2.0f), (photoImage.r() + (cell.getY() + u47Var.getY())) - ((j08Var.E0 * max) / 2.0f));
        j08Var.B0.setTransform(matrix);
        canvas.save();
        this.c.rewind();
        pm.P.set(cell.getX() + u47Var.getX() + photoImage.O0, cell.getY() + u47Var.getY() + photoImage.P0, photoImage.v() + cell.getX() + u47Var.getX(), photoImage.w() + cell.getY() + u47Var.getY());
        while (true) {
            int[] iArr = photoImage.a1;
            int length = iArr.length;
            float[] fArr = this.b;
            if (i >= length) {
                this.c.addRoundRect(pm.P, fArr, Path.Direction.CW);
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
        j08 j08Var = this.d;
        u47 u47Var = j08Var.w0;
        int measuredWidth = u47Var.getMeasuredWidth();
        for (int i5 = 0; i5 < u47Var.getChildCount(); i5++) {
            View childAt = u47Var.getChildAt(i5);
            int left = childAt.getLeft();
            childAt.getRight();
            if (childAt instanceof nb2) {
                nb2 nb2Var = (nb2) childAt;
                left = childAt.getLeft() + nb2Var.getBoundsLeft();
                childAt.getLeft();
                nb2Var.getBoundsRight();
            } else if (childAt instanceof pl1) {
                pl1 pl1Var = (pl1) childAt;
                left = childAt.getLeft() + pl1Var.getBoundsLeft();
                childAt.getLeft();
                pl1Var.getBoundsRight();
            }
            measuredWidth = Math.min(left, measuredWidth);
        }
        u47Var.layout(-measuredWidth, 0, u47Var.getMeasuredWidth() - measuredWidth, u47Var.getMeasuredHeight());
        TextureView textureView = j08Var.B0;
        if (textureView != null) {
            textureView.layout(0, 0, getMeasuredWidth(), u47Var.getMeasuredHeight());
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int left;
        int boundsRight;
        j08 j08Var = this.d;
        u47 u47Var = j08Var.w0;
        u47Var.measure(i, 0);
        TextureView textureView = j08Var.B0;
        if (textureView != null) {
            textureView.measure(View.MeasureSpec.makeMeasureSpec(u47Var.getMeasuredWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(u47Var.getMeasuredHeight(), TLObject.FLAG_30));
        }
        int measuredWidth = u47Var.getMeasuredWidth();
        int i3 = 0;
        for (int i4 = 0; i4 < u47Var.getChildCount(); i4++) {
            View childAt = u47Var.getChildAt(i4);
            int left2 = childAt.getLeft();
            int right = childAt.getRight();
            if (childAt instanceof nb2) {
                nb2 nb2Var = (nb2) childAt;
                left2 = childAt.getLeft() + nb2Var.getBoundsLeft();
                left = childAt.getLeft();
                boundsRight = nb2Var.getBoundsRight();
            } else if (childAt instanceof pl1) {
                pl1 pl1Var = (pl1) childAt;
                left2 = childAt.getLeft() + pl1Var.getBoundsLeft();
                left = childAt.getLeft();
                boundsRight = pl1Var.getBoundsRight();
            } else {
                measuredWidth = Math.min(left2, measuredWidth);
                i3 = Math.max(right, i3);
            }
            right = boundsRight + left;
            measuredWidth = Math.min(left2, measuredWidth);
            i3 = Math.max(right, i3);
        }
        setMeasuredDimension(i3 - measuredWidth, u47Var.getMeasuredHeight());
    }
}
