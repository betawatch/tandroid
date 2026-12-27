// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class np8 extends cb4 {
    public final w4b A0;
    public final int B0;
    public boolean C0;
    public final go D0;
    public final ye6 E0;
    public final Bitmap F0;
    public boolean G0;
    public boolean H0;
    public final Rect I0;
    public final Rect J0;
    public final Paint K0;
    private Path L0;
    public x07 M0;
    public final TLObject v0;
    public final String w0;
    public final int x0;
    public boolean y0;
    public final go z0;

    public np8(Context context, PointF pointF, w4b w4bVar, String str, int i) {
        super(context, pointF);
        this.x0 = -1;
        this.y0 = false;
        this.C0 = false;
        new Paint(3);
        this.I0 = new Rect();
        this.J0 = new Rect();
        this.K0 = new Paint(3);
        setRotation(0.0f);
        setScale(1.0f);
        this.w0 = str;
        this.A0 = w4bVar;
        ye6 ye6Var = new ye6(this, context);
        this.E0 = ye6Var;
        addView(ye6Var, hyg.c(-1.0f, -1));
        c93 c93Var = c93.h;
        this.z0 = new go(ye6Var, 0L, 500L, c93Var);
        this.D0 = new go(ye6Var, 0L, 350L, c93Var);
        this.B0 = i;
        Bitmap q = vqb.q(new gg3(str, (byte) 5), 1920, 1920, 0, false);
        this.F0 = q;
        if (q != null) {
            s(q);
        }
        k();
    }

    private String getImageFilter() {
        Point point = an.q;
        int round = Math.round((Math.min(point.x, point.y) * 0.8f) / an.p);
        return jl4.o(round, round, "_");
    }

    @Override // cb4
    public final bb4 a() {
        return new mp8(this, getContext());
    }

    public int getAnchor() {
        return this.x0;
    }

    public w4b getBaseSize() {
        return this.A0;
    }

    public int getContentHeight() {
        Bitmap bitmap = this.F0;
        if (bitmap == null) {
            return 1;
        }
        return bitmap.getHeight();
    }

    public int getContentWidth() {
        Bitmap bitmap = this.F0;
        if (bitmap == null) {
            return 1;
        }
        return bitmap.getWidth();
    }

    public int getOrientation() {
        return this.B0;
    }

    public Bitmap getSegmentedOutBitmap() {
        return null;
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
        float M3 = (an.M(64.0f) / scaleX) + (getScale() * getMeasuredWidth());
        getMeasuredHeight();
        getScale();
        an.M(64.0f);
        float u = dd9.u(M, 2.0f, getPositionX(), scaleX);
        return new nm9(u, dd9.u(M2, 2.0f, getPositionY(), scaleX), ((M3 * scaleX) + u) - u, M2 * scaleX);
    }

    @Override // cb4
    public final void k() {
        w4b w4bVar = this.A0;
        float f = w4bVar.a / 2.0f;
        float f2 = w4bVar.b / 2.0f;
        x07 x07Var = this.M0;
        if (x07Var != null) {
            f *= x07Var.e;
            f2 *= x07Var.f;
        }
        setX(getPositionX() - f);
        setY(getPositionY() - f2);
        m();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        w4b w4bVar = this.A0;
        float f = w4bVar.a;
        float f2 = w4bVar.b;
        x07 x07Var = this.M0;
        if (x07Var != null) {
            f *= x07Var.e;
            f2 *= x07Var.f;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) f, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) f2, TLObject.FLAG_30));
    }

    public final String q(int i) {
        TLObject tLObject = this.v0;
        if (tLObject instanceof TLRPC.Photo) {
            TLRPC.PhotoSize y = gk4.y(((TLRPC.Photo) tLObject).sizes, 1000, false, null, false);
            try {
                gk4.I(i);
                return gk4.M(y, null, true, true).getAbsolutePath();
            } catch (Exception unused) {
            }
        }
        return this.w0;
    }

    public final void r(boolean z) {
        boolean z2 = !this.y0;
        this.y0 = z2;
        if (!z) {
            this.z0.g(z2, true);
        }
        ye6 ye6Var = this.E0;
        if (ye6Var != null) {
            ye6Var.invalidate();
        }
    }

    public final void s(Bitmap bitmap) {
        if (this.H0 || this.G0 || bitmap == null || Build.VERSION.SDK_INT < 24) {
            return;
        }
        a30 a30Var = new a30();
        a30Var.a = true;
        txf a = b6h.a(new zwb(a30Var));
        this.G0 = true;
        a.d(n26.a(this.B0, bitmap)).addOnSuccessListener(new yb8(this, (byte) 9)).addOnFailureListener(new hk8((Object) this, (Object) bitmap, (byte) 6));
    }

    public final void t(boolean z) {
        boolean z2 = !this.C0;
        this.C0 = z2;
        if (!z) {
            this.D0.g(z2, true);
        }
        ye6 ye6Var = this.E0;
        if (ye6Var != null) {
            ye6Var.invalidate();
        }
    }

    public np8(Context context, PointF pointF, w4b w4bVar, TLObject tLObject) {
        super(context, pointF);
        this.x0 = -1;
        this.y0 = false;
        this.C0 = false;
        new Paint(3);
        this.I0 = new Rect();
        this.J0 = new Rect();
        this.K0 = new Paint(3);
        setRotation(0.0f);
        setScale(1.0f);
        this.v0 = tLObject;
        this.A0 = w4bVar;
        ye6 ye6Var = new ye6(this, context);
        this.E0 = ye6Var;
        addView(ye6Var, hyg.c(-1.0f, -1));
        c93 c93Var = c93.h;
        this.z0 = new go(ye6Var, 0L, 500L, c93Var);
        this.D0 = new go(ye6Var, 0L, 350L, c93Var);
        k();
    }
}
