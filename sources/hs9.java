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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class hs9 extends m54 {
    public float A0;
    private final Path B0;
    public boolean C0;
    public boolean D0;
    public final mn E0;
    public final int s0;
    public boolean t0;
    public final mn u0;
    public final kpa v0;
    public final TextureView w0;
    public final Bitmap x0;
    public final Rect y0;
    public final Rect z0;

    public hs9(Context context, PointF pointF, kpa kpaVar, String str) {
        super(context, pointF);
        this.s0 = -1;
        this.t0 = false;
        Rect rect = new Rect();
        this.y0 = rect;
        this.z0 = new Rect();
        this.A0 = 1.0f;
        this.B0 = new Path();
        this.C0 = true;
        this.D0 = true;
        r53 r53Var = r53.h;
        this.E0 = new mn(this, 0L, 350L, r53Var);
        new Paint(1).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        setRotation(0.0f);
        setScale(1.0f);
        this.v0 = kpaVar;
        Bitmap decodeFile = BitmapFactory.decodeFile(str);
        this.x0 = decodeFile;
        if (decodeFile != null) {
            this.A0 = decodeFile.getWidth() / decodeFile.getHeight();
            rect.set(0, 0, decodeFile.getWidth(), decodeFile.getHeight());
        }
        TextureView textureView = new TextureView(context);
        this.w0 = textureView;
        addView(textureView, dve.c(-1.0f, -1));
        this.u0 = new mn(this, 0L, 500L, r53Var);
        k();
        setWillNotDraw(false);
    }

    @Override // m54
    public final l54 a() {
        return new h69(this, getContext());
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        Rect rect;
        Bitmap bitmap;
        if (!this.C0) {
            return false;
        }
        if (view != this.w0) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float d = this.u0.d(this.t0);
        canvas.scale(1.0f - (d * 2.0f), 1.0f, getMeasuredWidth() / 2.0f, 0.0f);
        canvas.skew(0.0f, te4.z(1.0f, d, 4.0f * d, 0.25f));
        float d2 = this.E0.d(this.D0);
        float width = (view.getWidth() / 2.0f) + view.getX();
        float height = (view.getHeight() / 2.0f) + view.getY();
        float min = Math.min(view.getWidth() / 2.0f, view.getHeight() / 2.0f);
        Rect rect2 = this.y0;
        Rect rect3 = this.z0;
        Bitmap bitmap2 = this.x0;
        if (d2 < 1.0f) {
            bitmap = bitmap2;
            rect = rect3;
            canvas.saveLayerAlpha(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight(), 128, 31);
            this.B0.rewind();
            this.B0.addCircle(width, height, min, Path.Direction.CW);
            canvas.clipPath(this.B0);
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
        this.B0.rewind();
        this.B0.addCircle(width, height, min * d2, Path.Direction.CW);
        canvas.clipPath(this.B0);
        if (bitmap != null) {
            rect.set(0, 0, view.getWidth(), view.getHeight());
            canvas.drawBitmap(bitmap, rect2, rect, (Paint) null);
        }
        boolean drawChild = ((getParent() instanceof f54) && ((f54) getParent()).a) ? true : super.drawChild(canvas, view, j);
        canvas.restore();
        canvas.restore();
        return drawChild;
    }

    public int getAnchor() {
        return this.s0;
    }

    public kpa getBaseSize() {
        return this.v0;
    }

    @Override // m54
    public p89 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new p89();
        }
        float scaleX = viewGroup.getScaleX();
        float L = (hm.L(64.0f) / scaleX) + (getScale() * getMeasuredWidth());
        float L2 = (hm.L(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float e = mk9.e(L, 2.0f, getPositionX(), scaleX);
        return new p89(e, mk9.e(L2, 2.0f, getPositionY(), scaleX), ((L * scaleX) + e) - e, L2 * scaleX);
    }

    @Override // m54
    public final void k() {
        kpa kpaVar = this.v0;
        float f = kpaVar.a / 2.0f;
        float f2 = kpaVar.b / 2.0f;
        setX(getPositionX() - f);
        setY(getPositionY() - f2);
        m();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        TextureView textureView = this.w0;
        if (textureView != null) {
            int measuredHeight = ((i4 - i2) - textureView.getMeasuredHeight()) / 2;
            int measuredWidth = ((i3 - i) - textureView.getMeasuredWidth()) / 2;
            textureView.layout(measuredWidth, measuredHeight, textureView.getMeasuredWidth() + measuredWidth, textureView.getMeasuredHeight() + measuredHeight);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        kpa kpaVar = this.v0;
        int i3 = (int) kpaVar.a;
        int i4 = (int) kpaVar.b;
        TextureView textureView = this.w0;
        if (textureView != null) {
            float f = this.A0;
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(f >= 1.0f ? (int) (f * i4) : i3, TLObject.FLAG_30);
            float f2 = this.A0;
            textureView.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(f2 >= 1.0f ? i4 : (int) (i3 / f2), TLObject.FLAG_30));
        }
        setMeasuredDimension(i3, i4);
    }

    public void setDraw(boolean z) {
        if (this.C0 != z) {
            this.C0 = z;
            invalidate();
        }
    }
}
