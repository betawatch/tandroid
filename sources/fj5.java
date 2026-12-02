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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class fj5 extends FrameLayout {
    public final jb4 a;
    public final cj5 b;
    public final TextView c;
    public final na6 d;
    public final stb e;
    public final ka6 f;
    public final Paint[] h;
    public ValueAnimator n;

    public fj5(Context context, stb stbVar) {
        super(context);
        this.e = stbVar;
        LinearLayout j = dn9.j(context, 1);
        jb4 jb4Var = new jb4(context, 1, 0, (byte) 1);
        this.a = jb4Var;
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int i = xtb.Dk;
        canvas.drawColor(lo2.f(0.5f, xtb.v0(i, stbVar), xtb.v0(xtb.h5, stbVar)));
        jb4Var.setBackgroundBitmap(createBitmap);
        qv4 qv4Var = jb4Var.b;
        qv4Var.z = i;
        qv4Var.A = xtb.Ck;
        qv4Var.b();
        j.addView(jb4Var, tye.r(es7.p2, es7.p2, 1));
        cj5 cj5Var = new cj5(this, context);
        this.b = cj5Var;
        this.h = new Paint[20];
        a(0.0f);
        w0b w0bVar = cj5Var.a;
        w0bVar.q = false;
        w0bVar.J = false;
        w0bVar.K = true;
        w0bVar.H = true;
        w0bVar.l = new y22(this, (byte) 3);
        w0bVar.c();
        jb4Var.setStarParticlesView(cj5Var);
        TextView textView = new TextView(context);
        this.c = textView;
        op8.v(textView, 1, 22.0f);
        int i2 = xtb.G6;
        vub.X(textView, i2, stbVar);
        textView.setGravity(1);
        j.addView(textView, tye.t(-2, -2, 1, 24, -8, 24, 0));
        ka6 ka6Var = new ka6(this);
        this.f = ka6Var;
        na6 na6Var = new na6(context, ka6Var, stbVar);
        this.d = na6Var;
        na6Var.setTextSize(1, 15.0f);
        na6Var.setGravity(17);
        vub.X(na6Var, i2, stbVar);
        na6Var.setMovementMethod(LinkMovementMethod.getInstance());
        vub.G(na6Var, xtb.J6, stbVar);
        na6Var.setImportantForAccessibility(2);
        j.addView(na6Var, tye.d(-1, -2.0f, 17, 24.0f, 8.0f, 24.0f, 18.0f));
        setClipChildren(false);
        addView(cj5Var, tye.e(-1, es7.J3, 48));
        addView(j);
        setWillNotDraw(false);
    }

    public final void a(float f) {
        int i = xtb.Ck;
        stb stbVar = this.e;
        int v0 = xtb.v0(i, stbVar);
        int v02 = xtb.v0(xtb.Dk, stbVar);
        int f2 = lo2.f(f, v0, -371690);
        int f3 = lo2.f(f, v02, -14281);
        int i2 = 0;
        while (true) {
            Paint[] paintArr = this.h;
            if (i2 >= paintArr.length) {
                return;
            }
            paintArr[i2] = new Paint(1);
            paintArr[i2].setColorFilter(new PorterDuffColorFilter(lo2.f(i2 / (paintArr.length - 1), f2, f3), PorterDuff.Mode.SRC_IN));
            i2++;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ka6 ka6Var = this.f;
        if (ka6Var != null) {
            canvas.save();
            na6 na6Var = this.d;
            canvas.translate(na6Var.getLeft(), na6Var.getTop());
            if (ka6Var.g(canvas)) {
                invalidate();
            }
            canvas.restore();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        jb4 jb4Var = this.a;
        cj5 cj5Var = this.b;
        cj5Var.setTranslationY(((jb4Var.getMeasuredHeight() / 2.0f) + jb4Var.getTop()) - (cj5Var.getMeasuredHeight() / 2.0f));
    }

    public void setBoostViaGifsText(TLRPC.Chat chat) {
        setOutlineProvider(new dj5());
        setClipToOutline(true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        marginLayoutParams.topMargin = -ol.M(6.0f);
        setLayoutParams(marginLayoutParams);
        int i = xtb.a7;
        stb stbVar = this.e;
        vub.h(i, stbVar, this);
        this.c.setText(pf6.a0("BoostingBoostsViaGifts", null, 2131753547, new Object[0]));
        String a0 = pf6.a0(null, null, ne2.V(chat) ? 2131753495 : 2131753490, new Object[0]);
        na6 na6Var = this.d;
        na6Var.setText(a0);
        vub.X(na6Var, xtb.r5, stbVar);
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
        ol.r(jb4Var.f0);
        jb4Var.a();
        jb4Var.l();
        this.n.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: aj5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                fj5 fj5Var = fj5.this;
                float[] fArr2 = fArr;
                float f3 = f;
                float f4 = f2;
                boolean z2 = z;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f5 = floatValue - fArr2[0];
                fArr2[0] = floatValue;
                fj5Var.a.b.l = ol.S1(f3, f4, floatValue);
                qv4 qv4Var = fj5Var.a.b;
                qv4Var.f = (f5 * 360.0f * (z2 ? 1 : -1)) + qv4Var.f;
                fj5Var.a.b.b();
                fj5Var.a(fj5Var.a.b.l);
            }
        });
        this.n.addListener(new ej5(this, fArr, f, f2, z));
        this.n.setDuration(680L);
        this.n.setInterpolator(j63.h);
        this.n.start();
    }
}
