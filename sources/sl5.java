// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.method.LinkMovementMethod;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class sl5 extends FrameLayout {
    public final dc4 a;
    public final pl5 b;
    public final TextView c;
    public final dd6 d;
    public final rxb e;
    public final ad6 f;
    public final Paint[] h;
    public ValueAnimator n;

    public sl5(Context context, rxb rxbVar) {
        super(context);
        this.e = rxbVar;
        LinearLayout i = ms9.i(context, 1);
        dc4 dc4Var = new dc4(context, 1, 0, (byte) 1);
        this.a = dc4Var;
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int i2 = vxb.vk;
        canvas.drawColor(hp2.f(0.5f, vxb.u0(i2, rxbVar), vxb.u0(vxb.b5, rxbVar)));
        dc4Var.setBackgroundBitmap(createBitmap);
        uw4 uw4Var = dc4Var.b;
        uw4Var.z = i2;
        uw4Var.A = vxb.uk;
        uw4Var.b();
        i.addView(dc4Var, x2f.r(ov7.p2, ov7.p2, 1));
        pl5 pl5Var = new pl5(this, context);
        this.b = pl5Var;
        this.h = new Paint[20];
        a(0.0f);
        v4b v4bVar = pl5Var.a;
        v4bVar.q = false;
        v4bVar.J = false;
        v4bVar.K = true;
        v4bVar.H = true;
        v4bVar.l = new d32(this, (byte) 3);
        v4bVar.c();
        dc4Var.setStarParticlesView(pl5Var);
        TextView textView = new TextView(context);
        this.c = textView;
        zs8.w(textView, 1, 22.0f);
        int i3 = vxb.A6;
        xyb.X(textView, i3, rxbVar);
        textView.setGravity(1);
        i.addView(textView, x2f.t(-2, -2, 1, 24, -8, 24, 0));
        ad6 ad6Var = new ad6(this);
        this.f = ad6Var;
        dd6 dd6Var = new dd6(context, ad6Var, rxbVar);
        this.d = dd6Var;
        dd6Var.setTextSize(1, 15.0f);
        dd6Var.setGravity(17);
        xyb.X(dd6Var, i3, rxbVar);
        dd6Var.setMovementMethod(LinkMovementMethod.getInstance());
        xyb.G(dd6Var, vxb.D6, rxbVar);
        dd6Var.setImportantForAccessibility(2);
        i.addView(dd6Var, x2f.d(-1, -2.0f, 17, 24.0f, 8.0f, 24.0f, 18.0f));
        setClipChildren(false);
        addView(pl5Var, x2f.e(-1, ov7.J3, 48));
        addView(i);
        setWillNotDraw(false);
    }

    public final void a(float f) {
        int i = vxb.uk;
        rxb rxbVar = this.e;
        int u0 = vxb.u0(i, rxbVar);
        int u02 = vxb.u0(vxb.vk, rxbVar);
        int f2 = hp2.f(f, u0, -371690);
        int f3 = hp2.f(f, u02, -14281);
        int i2 = 0;
        while (true) {
            Paint[] paintArr = this.h;
            if (i2 >= paintArr.length) {
                return;
            }
            paintArr[i2] = new Paint(1);
            paintArr[i2].setColorFilter(new PorterDuffColorFilter(hp2.f(i2 / (paintArr.length - 1), f2, f3), PorterDuff.Mode.SRC_IN));
            i2++;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ad6 ad6Var = this.f;
        if (ad6Var != null) {
            canvas.save();
            dd6 dd6Var = this.d;
            canvas.translate(dd6Var.getLeft(), dd6Var.getTop());
            if (ad6Var.g(canvas)) {
                invalidate();
            }
            canvas.restore();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        dc4 dc4Var = this.a;
        pl5 pl5Var = this.b;
        pl5Var.setTranslationY(((dc4Var.getMeasuredHeight() / 2.0f) + dc4Var.getTop()) - (pl5Var.getMeasuredHeight() / 2.0f));
    }

    public void setBoostViaGifsText(TLRPC.Chat chat) {
        setOutlineProvider(new ql5());
        setClipToOutline(true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        marginLayoutParams.topMargin = -bm.M(6.0f);
        setLayoutParams(marginLayoutParams);
        int i = vxb.U6;
        rxb rxbVar = this.e;
        xyb.h(i, rxbVar, this);
        this.c.setText(fi6.a0("BoostingBoostsViaGifts", null, 2131753549, new Object[0]));
        String a0 = fi6.a0(null, null, bf2.V(chat) ? 2131753497 : 2131753492, new Object[0]);
        dd6 dd6Var = this.d;
        dd6Var.setText(a0);
        xyb.X(dd6Var, vxb.l5, rxbVar);
    }

    public void setPaused(boolean z) {
        this.a.setPaused(z);
        this.b.setPaused(z);
    }

    public void setStars(final boolean z) {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        dc4 dc4Var = this.a;
        final float f = dc4Var.b.l;
        final float f2 = z ? 1.0f : 0.0f;
        this.n = ValueAnimator.ofFloat(0.0f, 1.0f);
        final float[] fArr = {0.0f};
        bm.r(dc4Var.f0);
        dc4Var.a();
        dc4Var.l();
        this.n.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: nl5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                sl5 sl5Var = sl5.this;
                float[] fArr2 = fArr;
                float f3 = f;
                float f4 = f2;
                boolean z2 = z;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f5 = floatValue - fArr2[0];
                fArr2[0] = floatValue;
                sl5Var.a.b.l = bm.U1(f3, f4, floatValue);
                uw4 uw4Var = sl5Var.a.b;
                uw4Var.f = (f5 * 360.0f * (z2 ? 1 : -1)) + uw4Var.f;
                sl5Var.a.b.b();
                sl5Var.a(sl5Var.a.b.l);
            }
        });
        this.n.addListener(new rl5(this, fArr, f, f2, z));
        this.n.setDuration(680L);
        this.n.setInterpolator(f73.h);
        this.n.start();
    }
}
