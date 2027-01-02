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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ic8 extends y34 {
    public final ala A0;
    public final int B0;
    public boolean C0;
    public final un D0;
    public final ks5 E0;
    public final Bitmap F0;
    public boolean G0;
    public boolean H0;
    public final Rect I0;
    public final Rect J0;
    public final Paint K0;
    private Path L0;
    public op6 M0;
    public final TLObject v0;
    public final String w0;
    public final int x0;
    public boolean y0;
    public final un z0;

    public ic8(Context context, PointF pointF, ala alaVar, String str, int i) {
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
        this.A0 = alaVar;
        ks5 ks5Var = new ks5(this, context);
        this.E0 = ks5Var;
        addView(ks5Var, f2i.c(-1.0f, -1));
        q33 q33Var = q33.h;
        this.z0 = new un(ks5Var, 0L, 500L, q33Var);
        this.D0 = new un(ks5Var, 0L, 350L, q33Var);
        this.B0 = i;
        Bitmap q = s5b.q(new ra3(str, (byte) 5), 1920, 1920, 0, false);
        this.F0 = q;
        if (q != null) {
            s(q);
        }
        k();
    }

    private String getImageFilter() {
        Point point = pm.q;
        int round = Math.round((Math.min(point.x, point.y) * 0.8f) / pm.p);
        return vd4.p(round, round, "_");
    }

    @Override // y34
    public final x34 a() {
        return new hc8(this, getContext());
    }

    public int getAnchor() {
        return this.x0;
    }

    public ala getBaseSize() {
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

    @Override // y34
    public z69 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new z69();
        }
        float scaleX = viewGroup.getScaleX();
        float M = (pm.M(64.0f) / scaleX) + (getScale() * getMeasuredWidth());
        float M2 = (pm.M(64.0f) / scaleX) + (getScale() * getMeasuredHeight());
        float M3 = (pm.M(64.0f) / scaleX) + (getScale() * getMeasuredWidth());
        getMeasuredHeight();
        getScale();
        pm.M(64.0f);
        float e = dja.e(M, 2.0f, getPositionX(), scaleX);
        return new z69(e, dja.e(M2, 2.0f, getPositionY(), scaleX), ((M3 * scaleX) + e) - e, M2 * scaleX);
    }

    @Override // y34
    public final void k() {
        ala alaVar = this.A0;
        float f = alaVar.a / 2.0f;
        float f2 = alaVar.b / 2.0f;
        op6 op6Var = this.M0;
        if (op6Var != null) {
            f *= op6Var.e;
            f2 *= op6Var.f;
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
        ala alaVar = this.A0;
        float f = alaVar.a;
        float f2 = alaVar.b;
        op6 op6Var = this.M0;
        if (op6Var != null) {
            f *= op6Var.e;
            f2 *= op6Var.f;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) f, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) f2, TLObject.FLAG_30));
    }

    public final String q(int i) {
        TLObject tLObject = this.v0;
        if (tLObject instanceof TLRPC.Photo) {
            qnc y = sc4.y(((TLRPC.Photo) tLObject).sizes, 1000, false, null, false);
            try {
                sc4.I(i);
                return sc4.M(y, null, true, true).getAbsolutePath();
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
        ks5 ks5Var = this.E0;
        if (ks5Var != null) {
            ks5Var.invalidate();
        }
    }

    public final void s(Bitmap bitmap) {
        if (this.H0 || this.G0 || bitmap == null || Build.VERSION.SDK_INT < 24) {
            return;
        }
        f20 f20Var = new f20();
        f20Var.a = true;
        r0h a = tbi.a(new ybb(f20Var));
        this.G0 = true;
        a.d(tr5.a(this.B0, bitmap)).addOnSuccessListener(new ws7(this, (byte) 15)).addOnFailureListener(new n78((Object) this, (Object) bitmap, (byte) 6));
    }

    public final void t(boolean z) {
        boolean z2 = !this.C0;
        this.C0 = z2;
        if (!z) {
            this.D0.g(z2, true);
        }
        ks5 ks5Var = this.E0;
        if (ks5Var != null) {
            ks5Var.invalidate();
        }
    }

    public ic8(Context context, PointF pointF, ala alaVar, TLObject tLObject) {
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
        this.A0 = alaVar;
        ks5 ks5Var = new ks5(this, context);
        this.E0 = ks5Var;
        addView(ks5Var, f2i.c(-1.0f, -1));
        q33 q33Var = q33.h;
        this.z0 = new un(ks5Var, 0L, 500L, q33Var);
        this.D0 = new un(ks5Var, 0L, 350L, q33Var);
        k();
    }
}
