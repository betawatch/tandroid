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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class gj5 extends FrameLayout {
    public final jb4 a;
    public final dj5 b;
    public final TextView c;
    public final oa6 d;
    public final stb e;
    public final la6 f;
    public final Paint[] h;
    public ValueAnimator n;

    public gj5(Context context, stb stbVar) {
        super(context);
        this.e = stbVar;
        LinearLayout i = ep9.i(context, 1);
        jb4 jb4Var = new jb4(context, 1, 0, (byte) 1);
        this.a = jb4Var;
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int i2 = wtb.Dk;
        canvas.drawColor(mo2.f(0.5f, wtb.v0(i2, stbVar), wtb.v0(wtb.h5, stbVar)));
        jb4Var.setBackgroundBitmap(createBitmap);
        rv4 rv4Var = jb4Var.b;
        rv4Var.z = i2;
        rv4Var.A = wtb.Ck;
        rv4Var.b();
        i.addView(jb4Var, sye.r(es7.p2, es7.p2, 1));
        dj5 dj5Var = new dj5(this, context);
        this.b = dj5Var;
        this.h = new Paint[20];
        a(0.0f);
        w0b w0bVar = dj5Var.a;
        w0bVar.q = false;
        w0bVar.J = false;
        w0bVar.K = true;
        w0bVar.H = true;
        w0bVar.l = new z22(this, (byte) 3);
        w0bVar.c();
        jb4Var.setStarParticlesView(dj5Var);
        TextView textView = new TextView(context);
        this.c = textView;
        op8.v(textView, 1, 22.0f);
        int i3 = wtb.G6;
        uub.X(textView, i3, stbVar);
        textView.setGravity(1);
        i.addView(textView, sye.t(-2, -2, 1, 24, -8, 24, 0));
        la6 la6Var = new la6(this);
        this.f = la6Var;
        oa6 oa6Var = new oa6(context, la6Var, stbVar);
        this.d = oa6Var;
        oa6Var.setTextSize(1, 15.0f);
        oa6Var.setGravity(17);
        uub.X(oa6Var, i3, stbVar);
        oa6Var.setMovementMethod(LinkMovementMethod.getInstance());
        uub.G(oa6Var, wtb.J6, stbVar);
        oa6Var.setImportantForAccessibility(2);
        i.addView(oa6Var, sye.d(-1, -2.0f, 17, 24.0f, 8.0f, 24.0f, 18.0f));
        setClipChildren(false);
        addView(dj5Var, sye.e(-1, es7.J3, 48));
        addView(i);
        setWillNotDraw(false);
    }

    public final void a(float f) {
        int i = wtb.Ck;
        stb stbVar = this.e;
        int v0 = wtb.v0(i, stbVar);
        int v02 = wtb.v0(wtb.Dk, stbVar);
        int f2 = mo2.f(f, v0, -371690);
        int f3 = mo2.f(f, v02, -14281);
        int i2 = 0;
        while (true) {
            Paint[] paintArr = this.h;
            if (i2 >= paintArr.length) {
                return;
            }
            paintArr[i2] = new Paint(1);
            paintArr[i2].setColorFilter(new PorterDuffColorFilter(mo2.f(i2 / (paintArr.length - 1), f2, f3), PorterDuff.Mode.SRC_IN));
            i2++;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        la6 la6Var = this.f;
        if (la6Var != null) {
            canvas.save();
            oa6 oa6Var = this.d;
            canvas.translate(oa6Var.getLeft(), oa6Var.getTop());
            if (la6Var.g(canvas)) {
                invalidate();
            }
            canvas.restore();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        jb4 jb4Var = this.a;
        dj5 dj5Var = this.b;
        dj5Var.setTranslationY(((jb4Var.getMeasuredHeight() / 2.0f) + jb4Var.getTop()) - (dj5Var.getMeasuredHeight() / 2.0f));
    }

    public void setBoostViaGifsText(TLRPC.Chat chat) {
        setOutlineProvider(new ej5());
        setClipToOutline(true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        marginLayoutParams.topMargin = -pl.M(6.0f);
        setLayoutParams(marginLayoutParams);
        int i = wtb.a7;
        stb stbVar = this.e;
        uub.h(i, stbVar, this);
        this.c.setText(qf6.a0("BoostingBoostsViaGifts", null, 2131753547, new Object[0]));
        String a0 = qf6.a0(null, null, oe2.V(chat) ? 2131753495 : 2131753490, new Object[0]);
        oa6 oa6Var = this.d;
        oa6Var.setText(a0);
        uub.X(oa6Var, wtb.r5, stbVar);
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
        jb4 jb4Var = this.a;
        final float f = jb4Var.b.l;
        final float f2 = z ? 1.0f : 0.0f;
        this.n = ValueAnimator.ofFloat(0.0f, 1.0f);
        final float[] fArr = {0.0f};
        pl.r(jb4Var.f0);
        jb4Var.a();
        jb4Var.l();
        this.n.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: bj5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                gj5 gj5Var = gj5.this;
                float[] fArr2 = fArr;
                float f3 = f;
                float f4 = f2;
                boolean z2 = z;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f5 = floatValue - fArr2[0];
                fArr2[0] = floatValue;
                gj5Var.a.b.l = pl.T1(f3, f4, floatValue);
                rv4 rv4Var = gj5Var.a.b;
                rv4Var.f = (f5 * 360.0f * (z2 ? 1 : -1)) + rv4Var.f;
                gj5Var.a.b.b();
                gj5Var.a(gj5Var.a.b.l);
            }
        });
        this.n.addListener(new fj5(this, fArr, f, f2, z));
        this.n.setDuration(680L);
        this.n.setInterpolator(k63.h);
        this.n.start();
    }
}
