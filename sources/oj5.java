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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class oj5 extends FrameLayout {
    public final ib4 a;
    public final lj5 b;
    public final TextView c;
    public final ya6 d;
    public final hvb e;
    public final va6 f;
    public final Paint[] h;
    public ValueAnimator n;

    public oj5(Context context, hvb hvbVar) {
        super(context);
        this.e = hvbVar;
        LinearLayout i = io9.i(context, 1);
        ib4 ib4Var = new ib4(context, 1, 0, (byte) 1);
        this.a = ib4Var;
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int i2 = lvb.Dk;
        canvas.drawColor(mo2.f(0.5f, lvb.v0(i2, hvbVar), lvb.v0(lvb.h5, hvbVar)));
        ib4Var.setBackgroundBitmap(createBitmap);
        zv4 zv4Var = ib4Var.b;
        zv4Var.z = i2;
        zv4Var.A = lvb.Ck;
        zv4Var.b();
        i.addView(ib4Var, j0f.r(rt7.p2, rt7.p2, 1));
        lj5 lj5Var = new lj5(this, context);
        this.b = lj5Var;
        this.h = new Paint[20];
        a(0.0f);
        j2b j2bVar = lj5Var.a;
        j2bVar.q = false;
        j2bVar.J = false;
        j2bVar.K = true;
        j2bVar.H = true;
        j2bVar.l = new y22(this, (byte) 3);
        j2bVar.c();
        ib4Var.setStarParticlesView(lj5Var);
        TextView textView = new TextView(context);
        this.c = textView;
        xq8.v(textView, 1, 22.0f);
        int i3 = lvb.G6;
        jwb.X(textView, i3, hvbVar);
        textView.setGravity(1);
        i.addView(textView, j0f.t(-2, -2, 1, 24, -8, 24, 0));
        va6 va6Var = new va6(this);
        this.f = va6Var;
        ya6 ya6Var = new ya6(context, va6Var, hvbVar);
        this.d = ya6Var;
        ya6Var.setTextSize(1, 15.0f);
        ya6Var.setGravity(17);
        jwb.X(ya6Var, i3, hvbVar);
        ya6Var.setMovementMethod(LinkMovementMethod.getInstance());
        jwb.G(ya6Var, lvb.J6, hvbVar);
        ya6Var.setImportantForAccessibility(2);
        i.addView(ya6Var, j0f.d(-1, -2.0f, 17, 24.0f, 8.0f, 24.0f, 18.0f));
        setClipChildren(false);
        addView(lj5Var, j0f.e(-1, rt7.J3, 48));
        addView(i);
        setWillNotDraw(false);
    }

    public final void a(float f) {
        int i = lvb.Ck;
        hvb hvbVar = this.e;
        int v0 = lvb.v0(i, hvbVar);
        int v02 = lvb.v0(lvb.Dk, hvbVar);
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
        va6 va6Var = this.f;
        if (va6Var != null) {
            canvas.save();
            ya6 ya6Var = this.d;
            canvas.translate(ya6Var.getLeft(), ya6Var.getTop());
            if (va6Var.g(canvas)) {
                invalidate();
            }
            canvas.restore();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ib4 ib4Var = this.a;
        lj5 lj5Var = this.b;
        lj5Var.setTranslationY(((ib4Var.getMeasuredHeight() / 2.0f) + ib4Var.getTop()) - (lj5Var.getMeasuredHeight() / 2.0f));
    }

    public void setBoostViaGifsText(TLRPC.Chat chat) {
        setOutlineProvider(new mj5());
        setClipToOutline(true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        marginLayoutParams.topMargin = -pl.M(6.0f);
        setLayoutParams(marginLayoutParams);
        int i = lvb.a7;
        hvb hvbVar = this.e;
        jwb.h(i, hvbVar, this);
        this.c.setText(ag6.a0("BoostingBoostsViaGifts", null, 2131753547, new Object[0]));
        String a0 = ag6.a0(null, null, ne2.V(chat) ? 2131753495 : 2131753490, new Object[0]);
        ya6 ya6Var = this.d;
        ya6Var.setText(a0);
        jwb.X(ya6Var, lvb.r5, hvbVar);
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
        ib4 ib4Var = this.a;
        final float f = ib4Var.b.l;
        final float f2 = z ? 1.0f : 0.0f;
        this.n = ValueAnimator.ofFloat(0.0f, 1.0f);
        final float[] fArr = {0.0f};
        pl.r(ib4Var.f0);
        ib4Var.a();
        ib4Var.l();
        this.n.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: jj5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                oj5 oj5Var = oj5.this;
                float[] fArr2 = fArr;
                float f3 = f;
                float f4 = f2;
                boolean z2 = z;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f5 = floatValue - fArr2[0];
                fArr2[0] = floatValue;
                oj5Var.a.b.l = pl.T1(f3, f4, floatValue);
                zv4 zv4Var = oj5Var.a.b;
                zv4Var.f = (f5 * 360.0f * (z2 ? 1 : -1)) + zv4Var.f;
                oj5Var.a.b.b();
                oj5Var.a(oj5Var.a.b.l);
            }
        });
        this.n.addListener(new nj5(this, fArr, f, f2, z));
        this.n.setDuration(680L);
        this.n.setInterpolator(j63.h);
        this.n.start();
    }
}
