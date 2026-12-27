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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class lr5 extends FrameLayout {
    public final pg4 a;
    public final ir5 b;
    public final TextView c;
    public final nj6 d;
    public final bqd e;
    public final kj6 f;
    public final Paint[] h;
    public ValueAnimator n;

    public lr5(Context context, bqd bqdVar) {
        super(context);
        this.e = bqdVar;
        LinearLayout j = dd9.j(context, 1);
        pg4 pg4Var = new pg4(context, 1, 0, (byte) 1);
        this.a = pg4Var;
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int i = fqd.vk;
        canvas.drawColor(fr2.f(0.5f, fqd.u0(i, bqdVar), fqd.u0(fqd.b5, bqdVar)));
        pg4Var.setBackgroundBitmap(createBitmap);
        z15 z15Var = pg4Var.b;
        z15Var.z = i;
        z15Var.A = fqd.uk;
        z15Var.b();
        j.addView(pg4Var, hyg.r(q28.p2, q28.p2, 1));
        ir5 ir5Var = new ir5(this, context);
        this.b = ir5Var;
        this.h = new Paint[20];
        a(0.0f);
        ndb ndbVar = ir5Var.a;
        ndbVar.q = false;
        ndbVar.J = false;
        ndbVar.K = true;
        ndbVar.H = true;
        ndbVar.l = new u42(this, (byte) 3);
        ndbVar.c();
        pg4Var.setStarParticlesView(ir5Var);
        TextView textView = new TextView(context);
        this.c = textView;
        g09.w(textView, 1, 22.0f);
        int i2 = fqd.A6;
        hrd.X(textView, i2, bqdVar);
        textView.setGravity(1);
        j.addView(textView, hyg.t(-2, -2, 1, 24, -8, 24, 0));
        kj6 kj6Var = new kj6(this);
        this.f = kj6Var;
        nj6 nj6Var = new nj6(context, kj6Var, bqdVar);
        this.d = nj6Var;
        nj6Var.setTextSize(1, 15.0f);
        nj6Var.setGravity(17);
        hrd.X(nj6Var, i2, bqdVar);
        nj6Var.setMovementMethod(LinkMovementMethod.getInstance());
        hrd.G(nj6Var, fqd.D6, bqdVar);
        nj6Var.setImportantForAccessibility(2);
        j.addView(nj6Var, hyg.d(-1, -2.0f, 17, 24.0f, 8.0f, 24.0f, 18.0f));
        setClipChildren(false);
        addView(ir5Var, hyg.e(-1, 234, 48));
        addView(j);
        setWillNotDraw(false);
    }

    public final void a(float f) {
        int i = fqd.uk;
        bqd bqdVar = this.e;
        int u0 = fqd.u0(i, bqdVar);
        int u02 = fqd.u0(fqd.vk, bqdVar);
        int f2 = fr2.f(f, u0, -371690);
        int f3 = fr2.f(f, u02, -14281);
        int i2 = 0;
        while (true) {
            Paint[] paintArr = this.h;
            if (i2 >= paintArr.length) {
                return;
            }
            paintArr[i2] = new Paint(1);
            paintArr[i2].setColorFilter(new PorterDuffColorFilter(fr2.f(i2 / (paintArr.length - 1), f2, f3), PorterDuff.Mode.SRC_IN));
            i2++;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        kj6 kj6Var = this.f;
        if (kj6Var != null) {
            canvas.save();
            nj6 nj6Var = this.d;
            canvas.translate(nj6Var.getLeft(), nj6Var.getTop());
            if (kj6Var.g(canvas)) {
                invalidate();
            }
            canvas.restore();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        pg4 pg4Var = this.a;
        ir5 ir5Var = this.b;
        ir5Var.setTranslationY(((pg4Var.getMeasuredHeight() / 2.0f) + pg4Var.getTop()) - (ir5Var.getMeasuredHeight() / 2.0f));
    }

    public void setBoostViaGifsText(TLRPC.Chat chat) {
        setOutlineProvider(new jr5());
        setClipToOutline(true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        marginLayoutParams.topMargin = -an.M(6.0f);
        setLayoutParams(marginLayoutParams);
        int i = fqd.U6;
        bqd bqdVar = this.e;
        hrd.h(i, bqdVar, this);
        this.c.setText(oo6.a0("BoostingBoostsViaGifts", null, 2131753517, new Object[0]));
        String a0 = oo6.a0(null, null, xg2.V(chat) ? 2131753465 : 2131753460, new Object[0]);
        nj6 nj6Var = this.d;
        nj6Var.setText(a0);
        hrd.X(nj6Var, fqd.l5, bqdVar);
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
        pg4 pg4Var = this.a;
        final float f = pg4Var.b.l;
        final float f2 = z ? 1.0f : 0.0f;
        this.n = ValueAnimator.ofFloat(0.0f, 1.0f);
        final float[] fArr = {0.0f};
        an.r(pg4Var.i0);
        pg4Var.a();
        pg4Var.l();
        this.n.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: gr5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                lr5 lr5Var = lr5.this;
                float[] fArr2 = fArr;
                float f3 = f;
                float f4 = f2;
                boolean z2 = z;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f5 = floatValue - fArr2[0];
                fArr2[0] = floatValue;
                lr5Var.a.b.l = an.V1(f3, f4, floatValue);
                z15 z15Var = lr5Var.a.b;
                z15Var.f = (f5 * 360.0f * (z2 ? 1 : -1)) + z15Var.f;
                lr5Var.a.b.b();
                lr5Var.a(lr5Var.a.b.l);
            }
        });
        this.n.addListener(new kr5(this, fArr, f, f2, z));
        this.n.setDuration(680L);
        this.n.setInterpolator(c93.h);
        this.n.start();
    }
}
