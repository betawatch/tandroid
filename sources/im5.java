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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class im5 extends FrameLayout {
    public final dc4 a;
    public final fm5 b;
    public final TextView c;
    public final ud6 d;
    public final k0c e;
    public final rd6 f;
    public final Paint[] h;
    public ValueAnimator n;

    public im5(Context context, k0c k0cVar) {
        super(context);
        this.e = k0cVar;
        LinearLayout i = nu9.i(context, 1);
        dc4 dc4Var = new dc4(context, 1, 0, (byte) 1);
        this.a = dc4Var;
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int i2 = p0c.vk;
        canvas.drawColor(fp2.f(0.5f, p0c.u0(i2, k0cVar), p0c.u0(p0c.b5, k0cVar)));
        dc4Var.setBackgroundBitmap(createBitmap);
        ex4 ex4Var = dc4Var.b;
        ex4Var.z = i2;
        ex4Var.A = p0c.uk;
        ex4Var.b();
        i.addView(dc4Var, o6f.r(xw7.p2, xw7.p2, 1));
        fm5 fm5Var = new fm5(this, context);
        this.b = fm5Var;
        this.h = new Paint[20];
        a(0.0f);
        u6b u6bVar = fm5Var.a;
        u6bVar.q = false;
        u6bVar.J = false;
        u6bVar.K = true;
        u6bVar.H = true;
        u6bVar.l = new w22(this, (byte) 3);
        u6bVar.c();
        dc4Var.setStarParticlesView(fm5Var);
        TextView textView = new TextView(context);
        this.c = textView;
        vu8.w(textView, 1, 22.0f);
        int i3 = p0c.A6;
        r1c.X(textView, i3, k0cVar);
        textView.setGravity(1);
        i.addView(textView, o6f.t(-2, -2, 1, 24, -8, 24, 0));
        rd6 rd6Var = new rd6(this);
        this.f = rd6Var;
        ud6 ud6Var = new ud6(context, rd6Var, k0cVar);
        this.d = ud6Var;
        ud6Var.setTextSize(1, 15.0f);
        ud6Var.setGravity(17);
        r1c.X(ud6Var, i3, k0cVar);
        ud6Var.setMovementMethod(LinkMovementMethod.getInstance());
        r1c.G(ud6Var, p0c.D6, k0cVar);
        ud6Var.setImportantForAccessibility(2);
        i.addView(ud6Var, o6f.d(-1, -2.0f, 17, 24.0f, 8.0f, 24.0f, 18.0f));
        setClipChildren(false);
        addView(fm5Var, o6f.e(-1, 234, 48));
        addView(i);
        setWillNotDraw(false);
    }

    public final void a(float f) {
        int i = p0c.uk;
        k0c k0cVar = this.e;
        int u0 = p0c.u0(i, k0cVar);
        int u02 = p0c.u0(p0c.vk, k0cVar);
        int f2 = fp2.f(f, u0, -371690);
        int f3 = fp2.f(f, u02, -14281);
        int i2 = 0;
        while (true) {
            Paint[] paintArr = this.h;
            if (i2 >= paintArr.length) {
                return;
            }
            paintArr[i2] = new Paint(1);
            paintArr[i2].setColorFilter(new PorterDuffColorFilter(fp2.f(i2 / (paintArr.length - 1), f2, f3), PorterDuff.Mode.SRC_IN));
            i2++;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        rd6 rd6Var = this.f;
        if (rd6Var != null) {
            canvas.save();
            ud6 ud6Var = this.d;
            canvas.translate(ud6Var.getLeft(), ud6Var.getTop());
            if (rd6Var.g(canvas)) {
                invalidate();
            }
            canvas.restore();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        dc4 dc4Var = this.a;
        fm5 fm5Var = this.b;
        fm5Var.setTranslationY(((dc4Var.getMeasuredHeight() / 2.0f) + dc4Var.getTop()) - (fm5Var.getMeasuredHeight() / 2.0f));
    }

    public void setBoostViaGifsText(TLRPC.Chat chat) {
        setOutlineProvider(new gm5());
        setClipToOutline(true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        marginLayoutParams.topMargin = -bm.M(6.0f);
        setLayoutParams(marginLayoutParams);
        int i = p0c.U6;
        k0c k0cVar = this.e;
        r1c.h(i, k0cVar, this);
        this.c.setText(wi6.a0("BoostingBoostsViaGifts", null, 2131753549, new Object[0]));
        String a0 = wi6.a0(null, null, bf2.V(chat) ? 2131753497 : 2131753492, new Object[0]);
        ud6 ud6Var = this.d;
        ud6Var.setText(a0);
        r1c.X(ud6Var, p0c.l5, k0cVar);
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
        this.n.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: dm5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                im5 im5Var = im5.this;
                float[] fArr2 = fArr;
                float f3 = f;
                float f4 = f2;
                boolean z2 = z;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f5 = floatValue - fArr2[0];
                fArr2[0] = floatValue;
                im5Var.a.b.l = bm.V1(f3, f4, floatValue);
                ex4 ex4Var = im5Var.a.b;
                ex4Var.f = (f5 * 360.0f * (z2 ? 1 : -1)) + ex4Var.f;
                im5Var.a.b.b();
                im5Var.a(im5Var.a.b.l);
            }
        });
        this.n.addListener(new hm5(this, fArr, f, f2, z));
        this.n.setDuration(680L);
        this.n.setInterpolator(a73.h);
        this.n.start();
    }
}
