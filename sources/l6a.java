// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class l6a extends cb4 {
    public final Bitmap A0;
    public final Rect B0;
    public final Rect C0;
    public float D0;
    private final Path E0;
    public boolean F0;
    public boolean G0;
    public final go H0;
    public final int v0;
    public boolean w0;
    public final go x0;
    public final w4b y0;
    public final TextureView z0;

    public l6a(Context context, PointF pointF, w4b w4bVar, String str) {
        super(context, pointF);
        this.v0 = -1;
        this.w0 = false;
        Rect rect = new Rect();
        this.B0 = rect;
        this.C0 = new Rect();
        this.D0 = 1.0f;
        this.E0 = new Path();
        this.F0 = true;
        this.G0 = true;
        c93 c93Var = c93.h;
        this.H0 = new go(this, 0L, 350L, c93Var);
        new Paint(1).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        setRotation(0.0f);
        setScale(1.0f);
        this.y0 = w4bVar;
        Bitmap decodeFile = BitmapFactory.decodeFile(str);
        this.A0 = decodeFile;
        if (decodeFile != null) {
            this.D0 = decodeFile.getWidth() / decodeFile.getHeight();
            rect.set(0, 0, decodeFile.getWidth(), decodeFile.getHeight());
        }
        TextureView textureView = new TextureView(context);
        this.z0 = textureView;
        addView(textureView, hyg.c(-1.0f, -1));
        this.x0 = new go(this, 0L, 500L, c93Var);
        k();
        setWillNotDraw(false);
    }

    @Override // cb4
    public final bb4 a() {
        return new hk9(this, getContext());
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        Rect rect;
        Bitmap bitmap;
        if (!this.F0) {
            return false;
        }
        if (view != this.z0) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float e = this.x0.e(this.w0);
        canvas.scale(1.0f - (e * 2.0f), 1.0f, getMeasuredWidth() / 2.0f, 0.0f);
        canvas.skew(0.0f, jl4.h(1.0f, e, 4.0f * e, 0.25f));
        float e2 = this.H0.e(this.G0);
        float width = (view.getWidth() / 2.0f) + view.getX();
        float height = (view.getHeight() / 2.0f) + view.getY();
        float min = Math.min(view.getWidth() / 2.0f, view.getHeight() / 2.0f);
        Rect rect2 = this.B0;
        Rect rect3 = this.C0;
        Bitmap bitmap2 = this.A0;
        if (e2 < 1.0f) {
            bitmap = bitmap2;
            rect = rect3;
            canvas.saveLayerAlpha(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight(), 128, 31);
            this.E0.rewind();
            this.E0.addCircle(width, height, min, Path.Direction.CW);
            canvas.clipPath(this.E0);
            if (bitmap != null) {
                rect.set(0, 0, view.getWidth(), view.getHeight());
                canvas.drawBitmap(bitmap, rect2, rect, (Paint) null);
            }
            super.drawChild(canvas, view, j);
            canvas.restore();
        } else {
            rect = rect3;
            bitmap = bitmap2;
        }
        canvas.save();
        this.E0.rewind();
        this.E0.addCircle(width, height, min * e2, Path.Direction.CW);
        canvas.clipPath(this.E0);
        if (bitmap != null) {
            rect.set(0, 0, view.getWidth(), view.getHeight());
            canvas.drawBitmap(bitmap, rect2, rect, (Paint) null);
        }
        boolean drawChild = ((getParent() instanceof va4) && ((va4) getParent()).a) ? true : super.drawChild(canvas, view, j);
        canvas.restore();
        canvas.restore();
        return drawChild;
    }

    public int getAnchor() {
        return this.v0;
    }

    public w4b getBaseSize() {
        return this.y0;
    }

    @Override // cb4
    public nm9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new nm9();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (an.M(64.0f) / scaleX) + (getScale() * getMeasuredWidth());
        float M2 = (an.M(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float u = dd9.u(M, 2.0f, getPositionX(), scaleX);
        return new nm9(u, dd9.u(M2, 2.0f, getPositionY(), scaleX), ((M * scaleX) + u) - u, M2 * scaleX);
    }

    @Override // cb4
    public final void k() {
        w4b w4bVar = this.y0;
        float f = w4bVar.a / 2.0f;
        float f2 = w4bVar.b / 2.0f;
        setX(getPositionX() - f);
        setY(getPositionY() - f2);
        m();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        TextureView textureView = this.z0;
        if (textureView != null) {
            int measuredHeight = ((i4 - i2) - textureView.getMeasuredHeight()) / 2;
            int measuredWidth = ((i3 - i) - textureView.getMeasuredWidth()) / 2;
            textureView.layout(measuredWidth, measuredHeight, textureView.getMeasuredWidth() + measuredWidth, textureView.getMeasuredHeight() + measuredHeight);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        w4b w4bVar = this.y0;
        int i3 = (int) w4bVar.a;
        int i4 = (int) w4bVar.b;
        TextureView textureView = this.z0;
        if (textureView != null) {
            float f = this.D0;
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(f >= 1.0f ? (int) (f * i4) : i3, TLObject.FLAG_30);
            float f2 = this.D0;
            textureView.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(f2 >= 1.0f ? i4 : (int) (i3 / f2), TLObject.FLAG_30));
        }
        setMeasuredDimension(i3, i4);
    }

    public void setDraw(boolean z) {
        if (this.F0 != z) {
            this.F0 = z;
            invalidate();
        }
    }
}
