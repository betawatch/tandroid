// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class hd0 extends FrameLayout {
    public float H;
    public float I;
    public float J;
    public float K;
    public float L;
    public float M;
    public float N;
    public float O;
    public float P;
    public float Q;
    public dd0 R;
    public final /* synthetic */ id0 S;
    public long a;
    public TLRPC.Document b;
    public final gd0 c;
    public final ac5 d;
    public final ac5 e;
    public float f;
    public dd0 h;
    public boolean n;
    public final PorterDuffColorFilter r;
    public final hn s;
    public boolean w;
    public float x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd0(id0 id0Var, Activity activity) {
        super(activity);
        this.S = id0Var;
        this.d = new ac5();
        this.e = new ac5();
        this.f = 1.0f;
        this.r = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
        this.s = new hn(200L, this, i83.g);
        this.x = -1.0f;
        this.L = Float.NaN;
        gd0 gd0Var = new gd0((byte) 0, activity, this);
        this.c = gd0Var;
        gd0Var.getImageReceiver().M(1);
        gd0Var.getImageReceiver().V0 = true;
        setClipChildren(false);
        addView(gd0Var, zdf.e(70, 70, 17));
    }

    public final void a(Canvas canvas, float f, float f2, float f3, float f4, Paint paint) {
        float f5 = this.s.c;
        if (f5 == 0.0f) {
            canvas.drawCircle(f, f2, f4, paint);
            return;
        }
        float U1 = cm.U1(f3, 0.0f, f5);
        RectF rectF = cm.P;
        rectF.set(f - f4, f2 - f4, f + f4, f2 + f4);
        canvas.drawRoundRect(rectF, U1, U1, paint);
    }

    public final void b(dd0 dd0Var, boolean z) {
        dd0 dd0Var2 = this.h;
        if (dd0Var2 != null) {
            this.e.d(dd0Var2.c, dd0Var2.d, dd0Var2.e, dd0Var2.f);
            this.f = 0.0f;
            this.S.n = true;
        }
        this.h = dd0Var;
        this.n = z;
        v18.e().k(v18.w4, new Object[0]);
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        hd0 hd0Var;
        Canvas canvas2;
        this.H = getMeasuredWidth() / 2.0f;
        this.I = getMeasuredHeight() / 2.0f;
        id0 id0Var = this.S;
        float measuredWidth = id0Var.W ? getMeasuredWidth() * 0.3f : cm.M(50.0f);
        float f = this.w ? 1.0f : 0.0f;
        hn hnVar = this.s;
        hnVar.e(false, f);
        float f2 = this.x;
        if (f2 >= 0.0f) {
            hnVar.e(true, f2);
        }
        float U1 = cm.U1(measuredWidth, getMeasuredWidth() / 2.0f, hnVar.c);
        this.y = U1;
        this.y = cm.U1(U1, cm.M(21.0f), id0Var.Q);
        this.H = cm.U1(this.H, (getMeasuredWidth() - cm.M(12.0f)) - cm.M(21.0f), id0Var.Q);
        canvas.save();
        canvas.clipRect(0.0f, (-r2) / 2.0f, getMeasuredWidth(), (((id0Var.d - id0Var.c) / 2.0f) * id0Var.I) + getMeasuredHeight());
        dd0 dd0Var = this.h;
        if (dd0Var != null) {
            int i = dd0Var.c;
            int i2 = dd0Var.d;
            int i3 = dd0Var.e;
            int i4 = dd0Var.f;
            ac5 ac5Var = this.d;
            ac5Var.d(i, i2, i3, i4);
            Paint paint = ac5Var.c;
            float f3 = this.H;
            float f4 = this.y;
            float f5 = this.I;
            ac5Var.b(f3 - f4, f5 - f4, f3 + f4, f5 + f4);
            if (this.f != 1.0f) {
                float f6 = this.H;
                float f7 = this.y;
                float f8 = f6 - f7;
                float f9 = this.I;
                float f10 = f9 - f7;
                float f11 = f6 + f7;
                float f12 = f9 + f7;
                ac5 ac5Var2 = this.e;
                ac5Var2.b(f8, f10, f11, f12);
                Paint paint2 = ac5Var2.c;
                paint2.setAlpha(v18.d4);
                hd0Var = this;
                hd0Var.a(canvas, this.H, this.I, measuredWidth, this.y, paint2);
                paint.setAlpha((int) (hd0Var.f * 255.0f));
                hd0Var.a(canvas, hd0Var.H, hd0Var.I, measuredWidth, hd0Var.y, paint);
                float f13 = hd0Var.f + 0.064f;
                hd0Var.f = f13;
                if (f13 > 1.0f) {
                    hd0Var.f = 1.0f;
                }
                hd0Var.invalidate();
                canvas2 = canvas;
            } else {
                hd0Var = this;
                paint.setAlpha(v18.d4);
                canvas2 = canvas;
                hd0Var.a(canvas2, hd0Var.H, hd0Var.I, measuredWidth, hd0Var.y, paint);
            }
        } else {
            hd0Var = this;
            canvas2 = canvas;
        }
        float U12 = cm.U1(cm.X1(hnVar.c, id0Var.W ? (int) ((measuredWidth * 2.0f) * 0.7f) : cm.M(70.0f), (int) (hd0Var.getMeasuredWidth() * 0.7f)), (int) (cm.M(42.0f) * 0.7f), id0Var.Q) / 2.0f;
        gd0 gd0Var = hd0Var.c;
        rm rmVar = gd0Var.e;
        if (rmVar == null) {
            ImageReceiver imageReceiver = gd0Var.a;
            float f14 = hd0Var.H - U12;
            float f15 = hd0Var.I - U12;
            float f16 = U12 * 2.0f;
            imageReceiver.h0(f14, f15, f16, f16);
            gd0Var.a.p0((int) (f16 * 0.13f));
            gd0Var.a.g(canvas2);
            return;
        }
        im imVar = rmVar.k;
        if (imVar != null) {
            imVar.p0((int) (2.0f * U12 * 0.13f));
        }
        rm rmVar2 = gd0Var.e;
        float f17 = hd0Var.H;
        float f18 = hd0Var.I;
        rmVar2.setBounds((int) (f17 - U12), (int) (f18 - U12), (int) (f17 + U12), (int) (f18 + U12));
        gd0Var.e.setColorFilter(hd0Var.r);
        gd0Var.e.draw(canvas2);
    }

    public long getDuration() {
        gd0 gd0Var = this.c;
        ImageReceiver imageReceiver = gd0Var.getImageReceiver();
        rm rmVar = gd0Var.e;
        if (rmVar != null) {
            imageReceiver = rmVar.k;
        }
        if (imageReceiver == null || imageReceiver.x() == null) {
            return 5000L;
        }
        return imageReceiver.x().n();
    }

    public ImageReceiver getImageReceiver() {
        gd0 gd0Var = this.c;
        ImageReceiver imageReceiver = gd0Var.getImageReceiver();
        rm rmVar = gd0Var.e;
        if (rmVar == null) {
            return imageReceiver;
        }
        im imVar = rmVar.k;
        rmVar.setColorFilter(this.r);
        return imVar;
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        this.S.fragmentView.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.S.W) {
            super.onMeasure(i, i2);
        } else {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(140.0f), TLObject.FLAG_30));
        }
    }

    public void setExpanded(boolean z) {
        im imVar;
        if (this.w == z) {
            return;
        }
        this.w = z;
        if (z) {
            gd0 gd0Var = this.c;
            rm rmVar = gd0Var.e;
            if (rmVar != null && (imVar = rmVar.k) != null) {
                imVar.v0(false);
            }
            gd0Var.a.v0(false);
        }
        v18.e().k(v18.w4, new Object[0]);
        invalidate();
    }
}
