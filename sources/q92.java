// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class q92 extends LinearLayout implements xue {
    public static final /* synthetic */ int M = 0;
    public boolean H;
    public boolean I;
    public AnimatorSet J;
    public boolean K;
    public boolean L;
    public dsb a;
    public final TextView b;
    public final TextView c;
    public p92 d;
    public final int e;
    public final FrameLayout f;
    public vf0 h;
    public vf0 n;
    public final ave r;
    public boolean s;
    public p39 w;
    public TextView x;
    public o92 y;

    public q92(Context context, int i, dsb dsbVar, ave aveVar) {
        super(context);
        setOrientation(1);
        this.e = i;
        this.r = aveVar;
        setPadding(0, pm.M(8.0f), 0, 0);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pm.o());
        textView.setTextAlignment(4);
        textView.setGravity(17);
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setTextAlignment(4);
        textView2.setGravity(17);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        vf0 vf0Var = new vf0(context);
        this.h = vf0Var;
        vf0Var.getImageReceiver().V0 = true;
        frameLayout.addView(this.h, f2i.c(112.0f, jq7.w1));
        bai.a(this.h);
        vf0 vf0Var2 = new vf0(context);
        this.n = vf0Var2;
        vf0Var2.getImageReceiver().V0 = true;
        frameLayout.addView(this.n, f2i.c(112.0f, jq7.w1));
        this.n.setVisibility(8);
        this.n.setAlpha(0.0f);
        bai.a(this.n);
        e();
        updateColors();
        String M0 = md6.M0(2131747729, null);
        String M02 = md6.M0(2131747727, null);
        textView.setText(M0);
        textView2.setText(M02);
        textView2.setMaxWidth(yh5.a(textView2.getText(), textView2.getPaint()));
        this.h.setContentDescription(textView2.getText());
        this.a = dsbVar;
        if (dsbVar == null) {
            ut6 e0 = ut6.e0(i);
            dsb dsbVar2 = e0.C0;
            e0.q1();
            this.a = dsbVar2;
        }
    }

    public static String a(dsb dsbVar) {
        float min;
        float f;
        int i;
        if (pm.S1()) {
            min = pm.S0();
            f = 0.4f;
        } else {
            Point point = pm.q;
            min = Math.min(point.x, point.y);
            f = 0.5f;
        }
        float f2 = min * f;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= dsbVar.attributes.size()) {
                i = 0;
                break;
            }
            esb esbVar = dsbVar.attributes.get(i3);
            if (esbVar instanceof lsb) {
                i2 = esbVar.w;
                i = esbVar.h;
                break;
            }
            i3++;
        }
        if (n57.W2(dsbVar, true) && i2 == 0 && i == 0) {
            i2 = 512;
            i = 512;
        }
        if (i2 == 0) {
            i = (int) f2;
            i2 = pm.M(100.0f) + i;
        }
        int i4 = (int) ((f2 / i2) * i);
        int i5 = (int) f2;
        float f3 = i4;
        if (f3 > f2) {
            i5 = (int) ((f2 / f3) * i5);
            i4 = i5;
        }
        float f4 = i5;
        float f5 = pm.p;
        int i6 = (int) (f4 / f5);
        int i7 = (int) (i4 / f5);
        Locale locale = Locale.US;
        return vd4.p(i6, i7, "_");
    }

    public final void b(boolean z, boolean z2, SpannableStringBuilder spannableStringBuilder, String str, View.OnClickListener onClickListener) {
        if (this.H == z) {
            return;
        }
        this.H = z;
        this.I = z2;
        if (z) {
            if (this.w == null) {
                p39 p39Var = new p39(getContext());
                this.w = p39Var;
                p39Var.setScaleType(ImageView.ScaleType.CENTER);
                this.w.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                this.w.setBackground(eve.I(pm.M(78.0f), 469762048));
                p39 p39Var2 = this.w;
                if (z2) {
                    p39Var2.setImageResource(R.drawable.filled_chatlist2);
                } else {
                    p39Var2.f(R.raw.large_message_lock, 80, 80, null);
                    this.w.setOnClickListener(new x71(this, (byte) 15));
                }
            }
            this.w.d();
            if (this.x == null) {
                TextView textView = new TextView(getContext());
                this.x = textView;
                textView.setTextAlignment(4);
                this.x.setGravity(17);
                this.x.setTextSize(1, 13.0f);
            }
            this.x.setText(spannableStringBuilder);
            TextView textView2 = this.x;
            textView2.setMaxWidth(yh5.a(textView2.getText(), this.x.getPaint()));
            TextView textView3 = this.x;
            int i = eve.Tc;
            ave aveVar = this.r;
            fwe.X(textView3, i, aveVar);
            this.x.setLineSpacing(pm.M(2.0f), 1.0f);
            if (this.y == null) {
                o92 o92Var = new o92(getContext());
                this.y = o92Var;
                o92Var.setTextAlignment(4);
                this.y.setGravity(17);
                this.y.setTypeface(pm.o());
                this.y.setTextSize(1, 14.0f);
                this.y.setPadding(pm.M(13.0f), pm.M(5.0f), pm.M(13.0f), pm.M(8.0f));
                o92 o92Var2 = this.y;
                int M2 = pm.M(15.0f);
                o92Var2.setBackground(eve.h0(M2, M2, M2, M2, 503316480, 855638016, 855638016));
                bai.a(this.y);
            }
            this.y.setText(str);
            fwe.X(this.y, i, aveVar);
            this.y.setOnClickListener(onClickListener);
        }
        e();
    }

    public final void c(CharSequence charSequence, CharSequence charSequence2) {
        this.L = true;
        if (TextUtils.isEmpty(charSequence == null ? null : charSequence.toString().trim())) {
            charSequence = md6.M0(2131747729, null);
        }
        this.b.setText(charSequence);
        if (TextUtils.isEmpty(charSequence2 == null ? null : charSequence2.toString().trim())) {
            charSequence2 = md6.M0(2131747727, null);
        }
        TextView textView = this.c;
        textView.setText(charSequence2);
        textView.setMaxWidth(textView.getText().length() > 60 ? Math.min((int) (pm.q.x * 0.5f), yh5.a(textView.getText(), textView.getPaint())) : (int) (pm.q.x * 0.5f));
    }

    public final void d() {
        AnimatorSet animatorSet = this.J;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.n.setVisibility(0);
        this.h.setVisibility(0);
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.J = animatorSet2;
        animatorSet2.setDuration(420L);
        this.J.setInterpolator(q33.h);
        this.J.addListener(new a8(this));
        AnimatorSet animatorSet3 = this.J;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.n, (Property<vf0, Float>) property, 0.0f, 1.0f);
        Property property2 = View.SCALE_X;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.n, (Property<vf0, Float>) property2, 0.7f, 1.0f);
        Property property3 = View.SCALE_Y;
        Property property4 = View.TRANSLATION_Y;
        animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(this.n, (Property<vf0, Float>) property3, 0.7f, 1.0f), ObjectAnimator.ofFloat(this.n, (Property<vf0, Float>) property4, -pm.M(24.0f), 0.0f), ObjectAnimator.ofFloat(this.h, (Property<vf0, Float>) property, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.h, (Property<vf0, Float>) property2, 1.0f, 0.7f), ObjectAnimator.ofFloat(this.h, (Property<vf0, Float>) property3, 1.0f, 0.7f), ObjectAnimator.ofFloat(this.h, (Property<vf0, Float>) property4, 0.0f, pm.M(24.0f)));
        this.J.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (!this.s) {
            this.s = true;
            setSticker(this.a);
        }
        super.dispatchDraw(canvas);
    }

    public final void e() {
        removeAllViews();
        if (!this.H) {
            addView(this.b, f2i.t(-2, -2, 1, 20, 6, 20, 6));
            addView(this.c, f2i.t(-2, -2, 1, 20, 6, 20, 6));
            addView(this.f, f2i.t(jq7.w1, jq7.w1, 1, 16, 10, 16, 16));
            return;
        }
        addView(this.w, f2i.t(78, 78, 49, 20, 9, 20, 9));
        boolean R3 = rd7.w1(this.e).R3();
        addView(this.x, f2i.t(-2, -2, 49, 20, 0, 20, R3 ? 13 : 9));
        if (R3) {
            return;
        }
        o92 o92Var = this.y;
        if ((o92Var == null || TextUtils.isEmpty(o92Var.getText())) && this.I) {
            return;
        }
        addView(this.y, f2i.t(-2, 30, 49, 20, 2, 20, 13));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == null) {
            ut6 e0 = ut6.e0(this.e);
            dsb dsbVar = e0.C0;
            e0.q1();
            this.a = dsbVar;
            if (this.s) {
                setSticker(dsbVar);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        this.K = true;
        boolean z = this.L;
        TextView textView = this.c;
        if (!z) {
            textView.setVisibility(0);
        }
        this.h.setVisibility(0);
        super.onMeasure(i, i2);
        if (getMeasuredHeight() <= View.MeasureSpec.getSize(i2) || this.L) {
            if (!this.L) {
                textView.setVisibility(0);
            }
            this.h.setVisibility(0);
        } else {
            textView.setVisibility(8);
            this.h.setVisibility(8);
        }
        this.K = false;
        super.onMeasure(i, i2);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.K) {
            return;
        }
        super.requestLayout();
    }

    public void setListener(p92 p92Var) {
        this.d = p92Var;
    }

    public void setSticker(dsb dsbVar) {
        dsb dsbVar2;
        if (dsbVar == null) {
            return;
        }
        this.s = true;
        this.n.c();
        aeb e = iuh.e(dsbVar, eve.Wc, 1.0f, null);
        if (e != null) {
            this.h.q(vo5.b(dsbVar), a(dsbVar), e, dsbVar);
            dsbVar2 = dsbVar;
        } else {
            dsbVar2 = dsbVar;
            this.h.j(vo5.b(dsbVar), a(dsbVar), vo5.c(sc4.y(dsbVar.thumbs, 90, false, null, false), dsbVar), null, 0, dsbVar2);
        }
        this.h.setOnClickListener(new mc1((Object) this, (Object) dsbVar2, (byte) 16));
    }

    @Override // xue
    public final void updateColors() {
        ave aveVar = this.r;
        TextView textView = this.b;
        if (textView != null) {
            textView.setTextColor(eve.u0(eve.Tc, aveVar));
        }
        TextView textView2 = this.c;
        if (textView2 != null) {
            textView2.setTextColor(eve.u0(eve.Tc, aveVar));
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setSticker(String str) {
        if (str == null) {
            return;
        }
        this.s = true;
        this.n.c();
        this.h.j(vo5.g(str), "256_256", null, null, 0, null);
    }
}
