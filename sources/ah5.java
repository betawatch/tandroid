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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ah5 extends FrameLayout {
    public final g94 a;
    public final yg5 b;
    public final TextView c;
    public final x76 d;
    public final ave e;
    public final u76 f;
    public final Paint[] h;
    public ValueAnimator n;

    public ah5(Context context, ave aveVar) {
        super(context);
        this.e = aveVar;
        LinearLayout j = s98.j(context, 1);
        g94 g94Var = new g94(context, 1, 0, (byte) 1);
        this.a = g94Var;
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int i = eve.vk;
        canvas.drawColor(im2.f(0.5f, eve.u0(i, aveVar), eve.u0(eve.b5, aveVar)));
        g94Var.setBackgroundBitmap(createBitmap);
        rt4 rt4Var = g94Var.b;
        rt4Var.z = i;
        rt4Var.A = eve.uk;
        rt4Var.b();
        j.addView(g94Var, f2i.r(jq7.p2, jq7.p2, 1));
        yg5 yg5Var = new yg5(this, context);
        this.b = yg5Var;
        this.h = new Paint[20];
        a(0.0f);
        hta htaVar = yg5Var.a;
        htaVar.q = false;
        htaVar.J = false;
        htaVar.K = true;
        htaVar.H = true;
        htaVar.l = new h12(this, (byte) 3);
        htaVar.c();
        g94Var.setStarParticlesView(yg5Var);
        TextView textView = new TextView(context);
        this.c = textView;
        qm8.w(textView, 1, 22.0f);
        int i2 = eve.A6;
        fwe.X(textView, i2, aveVar);
        textView.setGravity(1);
        j.addView(textView, f2i.t(-2, -2, 1, 24, -8, 24, 0));
        u76 u76Var = new u76(this);
        this.f = u76Var;
        x76 x76Var = new x76(context, u76Var, aveVar);
        this.d = x76Var;
        x76Var.setTextSize(1, 15.0f);
        x76Var.setGravity(17);
        fwe.X(x76Var, i2, aveVar);
        x76Var.setMovementMethod(LinkMovementMethod.getInstance());
        fwe.G(x76Var, eve.D6, aveVar);
        x76Var.setImportantForAccessibility(2);
        j.addView(x76Var, f2i.d(-1, -2.0f, 17, 24.0f, 8.0f, 24.0f, 18.0f));
        setClipChildren(false);
        addView(yg5Var, f2i.e(-1, 234, 48));
        addView(j);
        setWillNotDraw(false);
    }

    public final void a(float f) {
        int i = eve.uk;
        ave aveVar = this.e;
        int u0 = eve.u0(i, aveVar);
        int u02 = eve.u0(eve.vk, aveVar);
        int f2 = im2.f(f, u0, -371690);
        int f3 = im2.f(f, u02, -14281);
        int i2 = 0;
        while (true) {
            Paint[] paintArr = this.h;
            if (i2 >= paintArr.length) {
                return;
            }
            paintArr[i2] = new Paint(1);
            paintArr[i2].setColorFilter(new PorterDuffColorFilter(im2.f(i2 / (paintArr.length - 1), f2, f3), PorterDuff.Mode.SRC_IN));
            i2++;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        u76 u76Var = this.f;
        if (u76Var != null) {
            canvas.save();
            x76 x76Var = this.d;
            canvas.translate(x76Var.getLeft(), x76Var.getTop());
            if (u76Var.h(canvas)) {
                invalidate();
            }
            canvas.restore();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        g94 g94Var = this.a;
        yg5 yg5Var = this.b;
        yg5Var.setTranslationY(((g94Var.getMeasuredHeight() / 2.0f) + g94Var.getTop()) - (yg5Var.getMeasuredHeight() / 2.0f));
    }

    public void setBoostViaGifsText(jlb jlbVar) {
        setOutlineProvider(new jk((byte) 5));
        setClipToOutline(true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        marginLayoutParams.topMargin = -pm.M(6.0f);
        setLayoutParams(marginLayoutParams);
        int i = eve.U6;
        ave aveVar = this.e;
        fwe.h(i, aveVar, this);
        this.c.setText(md6.a0("BoostingBoostsViaGifts", null, 2131753517, new Object[0]));
        String a0 = md6.a0(null, null, lc2.V(jlbVar) ? 2131753465 : 2131753460, new Object[0]);
        x76 x76Var = this.d;
        x76Var.setText(a0);
        fwe.X(x76Var, eve.l5, aveVar);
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
        g94 g94Var = this.a;
        final float f = g94Var.b.l;
        final float f2 = z ? 1.0f : 0.0f;
        this.n = ValueAnimator.ofFloat(0.0f, 1.0f);
        final float[] fArr = {0.0f};
        pm.r(g94Var.i0);
        g94Var.a();
        g94Var.l();
        this.n.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: wg5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                ah5 ah5Var = ah5.this;
                float[] fArr2 = fArr;
                float f3 = f;
                float f4 = f2;
                boolean z2 = z;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f5 = floatValue - fArr2[0];
                fArr2[0] = floatValue;
                ah5Var.a.b.l = pm.V1(f3, f4, floatValue);
                rt4 rt4Var = ah5Var.a.b;
                rt4Var.f = (f5 * 360.0f * (z2 ? 1 : -1)) + rt4Var.f;
                ah5Var.a.b.b();
                ah5Var.a(ah5Var.a.b.l);
            }
        });
        this.n.addListener(new zg5(this, fArr, f, f2, z));
        this.n.setDuration(680L);
        this.n.setInterpolator(q33.h);
        this.n.start();
    }
}
