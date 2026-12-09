// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class cg1 extends FrameLayout implements fwb {
    public final gn E;
    public float F;
    public ValueAnimator G;
    public boolean H;
    public boolean I;
    public final gn J;
    public boolean a;
    public final iwb b;
    public final qua c;
    public final ImageView d;
    public final bk2 e;
    public final io f;
    public final Drawable[] h;
    public float n;
    public boolean r;
    public ValueAnimator s;
    public TLRPC.TL_username w;
    public boolean x;
    public long y;

    public cg1(Context context, iwb iwbVar) {
        super(context);
        this.a = false;
        this.E = new gn(300L, this, t63.f);
        this.J = new gn(400L, this, t63.h);
        this.b = iwbVar;
        lxb.h(nwb.d6, iwbVar, this);
        qua quaVar = new qua(getContext());
        this.c = quaVar;
        quaVar.setTextSize(16);
        lxb.W(quaVar, nwb.G6, iwbVar);
        quaVar.setEllipsizeByGradient(true);
        addView(quaVar, k1f.d(-1, -2.0f, 48, 70.0f, 9.0f, 0.0f, 50.0f));
        ImageView imageView = new ImageView(getContext());
        this.d = imageView;
        bk2 bk2Var = new bk2(bm.M(7.0f), bm.M(1.35f), nwb.w0(nwb.n6, iwbVar));
        this.e = bk2Var;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageDrawable(bk2Var);
        imageView.setAlpha(0.0f);
        imageView.setVisibility(0);
        bk2Var.setBounds(0, 0, bm.M(14.0f), bm.M(14.0f));
        addView(imageView, k1f.d(14, 14.0f, 48, 70.0f, 35.0f, 0.0f, 0.0f));
        io ioVar = new io(getContext(), false, true, true);
        this.f = ioVar;
        ioVar.setTextColor(nwb.w0(nwb.z6, iwbVar));
        ioVar.b(0.4f, 120L, t63.g);
        ioVar.setTextSize(bm.M(13.0f));
        addView(ioVar, k1f.d(-1, -2.0f, 48, 70.0f, 23.0f, 0.0f, 0.0f));
        Drawable[] drawableArr = {context.getDrawable(R.drawable.msg_link_1).mutate(), context.getDrawable(R.drawable.msg_link_2).mutate()};
        this.h = drawableArr;
        Drawable drawable = drawableArr[0];
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        drawable.setColorFilter(new PorterDuffColorFilter(-1, mode));
        drawableArr[1].setColorFilter(new PorterDuffColorFilter(-1, mode));
        gg1.I.setColor(nwb.w0(nwb.Di, iwbVar));
        gg1.J.setColor(nwb.w0(nwb.V8, iwbVar));
    }

    public final void a(TLRPC.TL_username tL_username, boolean z, boolean z2, long j) {
        this.w = tL_username;
        this.x = z;
        this.y = j;
        invalidate();
        if (this.w == null) {
            this.H = false;
            this.I = false;
            return;
        }
        this.H = tL_username.active;
        byte b = 1;
        this.I = j == 0 && tL_username.editable;
        b(tL_username.username);
        boolean z3 = this.a;
        boolean z4 = this.I;
        io ioVar = this.f;
        if (z3) {
            ioVar.c(kh6.M0(z4 ? 2131743234 : this.H ? 2131743235 : 2131743233, null), z2, !this.H);
        } else {
            ioVar.c(kh6.M0(z4 ? 2131743238 : this.H ? 2131743239 : 2131743237, null), z2, !this.H);
        }
        boolean z5 = this.H || this.I;
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.G = null;
        }
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.F, z5 ? 1.0f : 0.0f);
            this.G = ofFloat;
            ofFloat.addUpdateListener(new bg1(this, b));
            this.G.setDuration(120L);
            this.G.setInterpolator(t63.g);
            this.G.start();
            return;
        }
        this.F = z5 ? 1.0f : 0.0f;
        int i = nwb.z6;
        iwb iwbVar = this.b;
        int f = vo2.f(this.F, nwb.w0(i, iwbVar), nwb.w0(nwb.n6, iwbVar));
        this.e.b(f);
        ioVar.setTextColor(f);
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.Di));
        hashSet.add(Integer.valueOf(nwb.V8));
        hashSet.add(Integer.valueOf(nwb.z6));
        hashSet.add(Integer.valueOf(nwb.n6));
    }

    public final void b(String str) {
        if (this.I) {
            str = getUsernameEditable();
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        qua quaVar = this.c;
        if (!isEmpty) {
            quaVar.l("@" + str, false);
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("@");
            SpannableString spannableString = new SpannableString(kh6.M0(2131743236, null));
            spannableString.setSpan(new rr4(nwb.H6, this.b), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            quaVar.l(spannableStringBuilder, false);
        }
    }

    public String getUsernameEditable() {
        return null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        super.onDraw(canvas);
        float e = this.J.e(false, this.H ? 1.0f : 0.0f);
        Drawable[] drawableArr = this.h;
        if (e < 1.0f) {
            f2 = 0.0f;
            canvas.drawCircle(bm.M(35.0f), bm.M(29.0f), bm.M(16.0f), gg1.J);
            drawableArr[1].setAlpha((int) ((1.0f - e) * 255.0f));
            f = 255.0f;
            drawableArr[1].setBounds(nq1.A(2, bm.M(35.0f), drawableArr[1]), nq1.z(2, bm.M(29.0f), drawableArr[1]), nq1.x(2, bm.M(35.0f), drawableArr[1]), nq1.k(2, bm.M(29.0f), drawableArr[1]));
            drawableArr[1].draw(canvas);
        } else {
            f = 255.0f;
            f2 = 0.0f;
        }
        if (e > f2) {
            Paint paint = gg1.I;
            int i = (int) (e * f);
            paint.setAlpha(i);
            canvas.drawCircle(bm.M(35.0f), bm.M(29.0f), bm.M(16.0f) * e, paint);
            drawableArr[0].setAlpha(i);
            drawableArr[0].setBounds(nq1.A(2, bm.M(35.0f), drawableArr[0]), nq1.z(2, bm.M(29.0f), drawableArr[0]), nq1.x(2, bm.M(35.0f), drawableArr[0]), nq1.k(2, bm.M(29.0f), drawableArr[0]));
            drawableArr[0].draw(canvas);
        }
        float e2 = this.E.e(false, this.x ? 1.0f : f2);
        if (e2 > f2) {
            int alpha = nwb.j0.getAlpha();
            nwb.j0.setAlpha((int) (alpha * e2));
            canvas.drawRect(bm.M(70.0f), getHeight() - 1, getWidth(), getHeight(), nwb.j0);
            nwb.j0.setAlpha(alpha);
        }
        Paint paint2 = gg1.K;
        paint2.setColor(nwb.x0(null, nwb.Ji, false));
        paint2.setAlpha((int) (paint2.getAlpha() * e));
        RectF rectF = bm.P;
        rectF.set(getWidth() - bm.M(37.0f), bm.M(25.0f), getWidth() - bm.M(21.0f), bm.M(27.0f));
        canvas.drawRoundRect(rectF, bm.M(0.3f), bm.M(0.3f), paint2);
        rectF.set(getWidth() - bm.M(37.0f), bm.M(31.0f), getWidth() - bm.M(21.0f), bm.M(33.0f));
        canvas.drawRoundRect(rectF, bm.M(0.3f), bm.M(0.3f), paint2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(58.0f), TLObject.FLAG_30));
    }

    public void setLoading(boolean z) {
        if (this.r != z) {
            this.r = z;
            ValueAnimator valueAnimator = this.s;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            byte b = 0;
            this.d.setVisibility(0);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.n, z ? 1.0f : 0.0f);
            this.s = ofFloat;
            ofFloat.addUpdateListener(new bg1(this, b));
            this.s.addListener(new a8((byte) 12, this, z));
            this.s.setInterpolator(t63.g);
            this.s.setDuration(200L);
            this.s.start();
        }
    }

    @Override // fwb
    public final void updateColors() {
        bk2 bk2Var;
        io ioVar;
        iwb iwbVar = this.b;
        try {
            gg1.I.setColor(nwb.w0(nwb.Di, iwbVar));
            gg1.J.setColor(nwb.w0(nwb.V8, iwbVar));
            ValueAnimator valueAnimator = this.G;
            if ((valueAnimator == null || !valueAnimator.isRunning()) && (bk2Var = this.e) != null && (ioVar = this.f) != null) {
                int f = vo2.f(this.F, nwb.w0(nwb.z6, iwbVar), nwb.w0(nwb.n6, iwbVar));
                bk2Var.b(f);
                ioVar.setTextColor(f);
            }
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
