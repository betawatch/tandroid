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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class np9 extends y34 {
    public final Bitmap A0;
    public final Rect B0;
    public final Rect C0;
    public float D0;
    private final Path E0;
    public boolean F0;
    public boolean G0;
    public final un H0;
    public final int v0;
    public boolean w0;
    public final un x0;
    public final ala y0;
    public final TextureView z0;

    public np9(Context context, PointF pointF, ala alaVar, String str) {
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
        q33 q33Var = q33.h;
        this.H0 = new un(this, 0L, 350L, q33Var);
        new Paint(1).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        setRotation(0.0f);
        setScale(1.0f);
        this.y0 = alaVar;
        Bitmap decodeFile = BitmapFactory.decodeFile(str);
        this.A0 = decodeFile;
        if (decodeFile != null) {
            this.D0 = decodeFile.getWidth() / decodeFile.getHeight();
            rect.set(0, 0, decodeFile.getWidth(), decodeFile.getHeight());
        }
        TextureView textureView = new TextureView(context);
        this.z0 = textureView;
        addView(textureView, f2i.c(-1.0f, -1));
        this.x0 = new un(this, 0L, 500L, q33Var);
        k();
        setWillNotDraw(false);
    }

    @Override // y34
    public final x34 a() {
        return new z49(this, getContext());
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
        canvas.skew(0.0f, vd4.g(1.0f, e, 4.0f * e, 0.25f));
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
        boolean drawChild = ((getParent() instanceof r34) && ((r34) getParent()).a) ? true : super.drawChild(canvas, view, j);
        canvas.restore();
        canvas.restore();
        return drawChild;
    }

    public int getAnchor() {
        return this.v0;
    }

    public ala getBaseSize() {
        return this.y0;
    }

    @Override // y34
    public z69 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new z69();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (pm.M(64.0f) / scaleX) + (getScale() * getMeasuredWidth());
        float M2 = (pm.M(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float e = dja.e(M, 2.0f, getPositionX(), scaleX);
        return new z69(e, dja.e(M2, 2.0f, getPositionY(), scaleX), ((M * scaleX) + e) - e, M2 * scaleX);
    }

    @Override // y34
    public final void k() {
        ala alaVar = this.y0;
        float f = alaVar.a / 2.0f;
        float f2 = alaVar.b / 2.0f;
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
        ala alaVar = this.y0;
        int i3 = (int) alaVar.a;
        int i4 = (int) alaVar.b;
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
