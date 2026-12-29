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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class am5 extends FrameLayout {
    public final zc4 a;
    public final yl5 b;
    public final TextView c;
    public final od6 d;
    public final ule e;
    public final ld6 f;
    public final Paint[] h;
    public ValueAnimator n;

    public am5(Context context, ule uleVar) {
        super(context);
        this.e = uleVar;
        LinearLayout j = y69.j(context, 1);
        zc4 zc4Var = new zc4(context, 1, 0, (byte) 1);
        this.a = zc4Var;
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int i = yle.vk;
        canvas.drawColor(so2.f(0.5f, yle.u0(i, uleVar), yle.u0(yle.b5, uleVar)));
        zc4Var.setBackgroundBitmap(createBitmap);
        by4 by4Var = zc4Var.b;
        by4Var.z = i;
        by4Var.A = yle.uk;
        by4Var.b();
        j.addView(zc4Var, euh.r(ex7.p2, ex7.p2, 1));
        yl5 yl5Var = new yl5(this, context);
        this.b = yl5Var;
        this.h = new Paint[20];
        a(0.0f);
        b5b b5bVar = yl5Var.a;
        b5bVar.q = false;
        b5bVar.J = false;
        b5bVar.K = true;
        b5bVar.H = true;
        b5bVar.l = new y22(this, (byte) 3);
        b5bVar.c();
        zc4Var.setStarParticlesView(yl5Var);
        TextView textView = new TextView(context);
        this.c = textView;
        nu8.w(textView, 1, 22.0f);
        int i2 = yle.A6;
        ane.X(textView, i2, uleVar);
        textView.setGravity(1);
        j.addView(textView, euh.t(-2, -2, 1, 24, -8, 24, 0));
        ld6 ld6Var = new ld6(this);
        this.f = ld6Var;
        od6 od6Var = new od6(context, ld6Var, uleVar);
        this.d = od6Var;
        od6Var.setTextSize(1, 15.0f);
        od6Var.setGravity(17);
        ane.X(od6Var, i2, uleVar);
        od6Var.setMovementMethod(LinkMovementMethod.getInstance());
        ane.G(od6Var, yle.D6, uleVar);
        od6Var.setImportantForAccessibility(2);
        j.addView(od6Var, euh.d(-1, -2.0f, 17, 24.0f, 8.0f, 24.0f, 18.0f));
        setClipChildren(false);
        addView(yl5Var, euh.e(-1, 234, 48));
        addView(j);
        setWillNotDraw(false);
    }

    public final void a(float f) {
        int i = yle.uk;
        ule uleVar = this.e;
        int u0 = yle.u0(i, uleVar);
        int u02 = yle.u0(yle.vk, uleVar);
        int f2 = so2.f(f, u0, -371690);
        int f3 = so2.f(f, u02, -14281);
        int i2 = 0;
        while (true) {
            Paint[] paintArr = this.h;
            if (i2 >= paintArr.length) {
                return;
            }
            paintArr[i2] = new Paint(1);
            paintArr[i2].setColorFilter(new PorterDuffColorFilter(so2.f(i2 / (paintArr.length - 1), f2, f3), PorterDuff.Mode.SRC_IN));
            i2++;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ld6 ld6Var = this.f;
        if (ld6Var != null) {
            canvas.save();
            od6 od6Var = this.d;
            canvas.translate(od6Var.getLeft(), od6Var.getTop());
            if (ld6Var.g(canvas)) {
                invalidate();
            }
            canvas.restore();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        zc4 zc4Var = this.a;
        yl5 yl5Var = this.b;
        yl5Var.setTranslationY(((zc4Var.getMeasuredHeight() / 2.0f) + zc4Var.getTop()) - (yl5Var.getMeasuredHeight() / 2.0f));
    }

    public void setBoostViaGifsText(bxb bxbVar) {
        setOutlineProvider(new hk((byte) 5));
        setClipToOutline(true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        marginLayoutParams.topMargin = -nm.M(6.0f);
        setLayoutParams(marginLayoutParams);
        int i = yle.U6;
        ule uleVar = this.e;
        ane.h(i, uleVar, this);
        this.c.setText(fj6.a0("BoostingBoostsViaGifts", null, 2131753517, new Object[0]));
        String a0 = fj6.a0(null, null, qe2.V(bxbVar) ? 2131753465 : 2131753460, new Object[0]);
        od6 od6Var = this.d;
        od6Var.setText(a0);
        ane.X(od6Var, yle.l5, uleVar);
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
        zc4 zc4Var = this.a;
        final float f = zc4Var.b.l;
        final float f2 = z ? 1.0f : 0.0f;
        this.n = ValueAnimator.ofFloat(0.0f, 1.0f);
        final float[] fArr = {0.0f};
        nm.r(zc4Var.i0);
        zc4Var.a();
        zc4Var.l();
        this.n.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: wl5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                am5 am5Var = am5.this;
                float[] fArr2 = fArr;
                float f3 = f;
                float f4 = f2;
                boolean z2 = z;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f5 = floatValue - fArr2[0];
                fArr2[0] = floatValue;
                am5Var.a.b.l = nm.V1(f3, f4, floatValue);
                by4 by4Var = am5Var.a.b;
                by4Var.f = (f5 * 360.0f * (z2 ? 1 : -1)) + by4Var.f;
                am5Var.a.b.b();
                am5Var.a(am5Var.a.b.l);
            }
        });
        this.n.addListener(new zl5(this, fArr, f, f2, z));
        this.n.setDuration(680L);
        this.n.setInterpolator(i63.h);
        this.n.start();
    }
}
