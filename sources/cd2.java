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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class cd2 extends LinearLayout implements c6c {
    public static final /* synthetic */ int M = 0;
    public boolean H;
    public boolean I;
    public AnimatorSet J;
    public boolean K;
    public boolean L;
    public TLRPC.Document a;
    public final TextView b;
    public final TextView c;
    public bd2 d;
    public final int e;
    public final FrameLayout f;
    public xf0 h;
    public xf0 n;
    public final f6c r;
    public boolean s;
    public ei9 w;
    public TextView x;
    public zc2 y;

    public cd2(Context context, int i, TLRPC.Document document, f6c f6cVar) {
        super(context);
        setOrientation(1);
        this.e = i;
        this.r = f6cVar;
        setPadding(0, cm.M(8.0f), 0, 0);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cm.o());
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
        xf0 xf0Var = new xf0(context);
        this.h = xf0Var;
        xf0Var.getImageReceiver().V0 = true;
        frameLayout.addView(this.h, zdf.c(112.0f, v18.w1));
        nkf.a(this.h);
        xf0 xf0Var2 = new xf0(context);
        this.n = xf0Var2;
        xf0Var2.getImageReceiver().V0 = true;
        frameLayout.addView(this.n, zdf.c(112.0f, v18.w1));
        this.n.setVisibility(8);
        this.n.setAlpha(0.0f);
        nkf.a(this.n);
        e();
        updateColors();
        String M0 = on6.M0(2131747803, null);
        String M02 = on6.M0(2131747801, null);
        textView.setText(M0);
        textView2.setText(M02);
        textView2.setMaxWidth(pr5.a(textView2.getText(), textView2.getPaint()));
        this.h.setContentDescription(textView2.getText());
        this.a = document;
        if (document == null) {
            l47 d0 = l47.d0(i);
            TLRPC.Document document2 = d0.C0;
            d0.p1();
            this.a = document2;
        }
    }

    public static String a(TLRPC.Document document) {
        float min;
        float f;
        int i;
        if (cm.R1()) {
            min = cm.R0();
            f = 0.4f;
        } else {
            Point point = cm.q;
            min = Math.min(point.x, point.y);
            f = 0.5f;
        }
        float f2 = min * f;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= document.attributes.size()) {
                i = 0;
                break;
            }
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i3);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) {
                i2 = documentAttribute.w;
                i = documentAttribute.h;
                break;
            }
            i3++;
        }
        if (ug7.P2(document, true) && i2 == 0 && i == 0) {
            i2 = 512;
            i = 512;
        }
        if (i2 == 0) {
            i = (int) f2;
            i2 = cm.M(100.0f) + i;
        }
        int i4 = (int) ((f2 / i2) * i);
        int i5 = (int) f2;
        float f3 = i4;
        if (f3 > f2) {
            i5 = (int) ((f2 / f3) * i5);
            i4 = i5;
        }
        float f4 = i5;
        float f5 = cm.p;
        int i6 = (int) (f4 / f5);
        int i7 = (int) (i4 / f5);
        Locale locale = Locale.US;
        return nk4.o(i6, i7, "_");
    }

    public final void b(boolean z, boolean z2, SpannableStringBuilder spannableStringBuilder, String str, View.OnClickListener onClickListener) {
        if (this.H == z) {
            return;
        }
        this.H = z;
        this.I = z2;
        if (z) {
            if (this.w == null) {
                ei9 ei9Var = new ei9(getContext());
                this.w = ei9Var;
                ei9Var.setScaleType(ImageView.ScaleType.CENTER);
                this.w.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                this.w.setBackground(j6c.H(cm.M(78.0f), 469762048));
                ei9 ei9Var2 = this.w;
                if (z2) {
                    ei9Var2.setImageResource(R.drawable.filled_chatlist2);
                } else {
                    ei9Var2.f(R.raw.large_message_lock, 80, 80, null);
                    this.w.setOnClickListener(new o91(this, (byte) 14));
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
            textView2.setMaxWidth(pr5.a(textView2.getText(), this.x.getPaint()));
            TextView textView3 = this.x;
            int i = j6c.Tc;
            f6c f6cVar = this.r;
            m7c.X(textView3, i, f6cVar);
            this.x.setLineSpacing(cm.M(2.0f), 1.0f);
            if (this.y == null) {
                zc2 zc2Var = new zc2(getContext());
                this.y = zc2Var;
                zc2Var.setTextAlignment(4);
                this.y.setGravity(17);
                this.y.setTypeface(cm.o());
                this.y.setTextSize(1, 14.0f);
                this.y.setPadding(cm.M(13.0f), cm.M(5.0f), cm.M(13.0f), cm.M(8.0f));
                zc2 zc2Var2 = this.y;
                int M2 = cm.M(15.0f);
                zc2Var2.setBackground(j6c.g0(M2, M2, M2, M2, 503316480, 855638016, 855638016));
                nkf.a(this.y);
            }
            this.y.setText(str);
            m7c.X(this.y, i, f6cVar);
            this.y.setOnClickListener(onClickListener);
        }
        e();
    }

    public final void c(CharSequence charSequence, CharSequence charSequence2) {
        this.L = true;
        if (TextUtils.isEmpty(charSequence == null ? null : charSequence.toString().trim())) {
            charSequence = on6.M0(2131747803, null);
        }
        this.b.setText(charSequence);
        if (TextUtils.isEmpty(charSequence2 == null ? null : charSequence2.toString().trim())) {
            charSequence2 = on6.M0(2131747801, null);
        }
        TextView textView = this.c;
        textView.setText(charSequence2);
        textView.setMaxWidth(textView.getText().length() > 60 ? Math.min((int) (cm.q.x * 0.5f), pr5.a(textView.getText(), textView.getPaint())) : (int) (cm.q.x * 0.5f));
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
        this.J.setInterpolator(i83.h);
        this.J.addListener(new a8(this));
        AnimatorSet animatorSet3 = this.J;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.n, (Property<xf0, Float>) property, 0.0f, 1.0f);
        Property property2 = View.SCALE_X;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.n, (Property<xf0, Float>) property2, 0.7f, 1.0f);
        Property property3 = View.SCALE_Y;
        Property property4 = View.TRANSLATION_Y;
        animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(this.n, (Property<xf0, Float>) property3, 0.7f, 1.0f), ObjectAnimator.ofFloat(this.n, (Property<xf0, Float>) property4, -cm.M(24.0f), 0.0f), ObjectAnimator.ofFloat(this.h, (Property<xf0, Float>) property, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.h, (Property<xf0, Float>) property2, 1.0f, 0.7f), ObjectAnimator.ofFloat(this.h, (Property<xf0, Float>) property3, 1.0f, 0.7f), ObjectAnimator.ofFloat(this.h, (Property<xf0, Float>) property4, 0.0f, cm.M(24.0f)));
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
            addView(this.b, zdf.t(-2, -2, 1, 20, 6, 20, 6));
            addView(this.c, zdf.t(-2, -2, 1, 20, 6, 20, 6));
            addView(this.f, zdf.t(v18.w1, v18.w1, 1, 16, 10, 16, 16));
            return;
        }
        addView(this.w, zdf.t(78, 78, 49, 20, 9, 20, 9));
        boolean N3 = ep7.s1(this.e).N3();
        addView(this.x, zdf.t(-2, -2, 49, 20, 0, 20, N3 ? 13 : 9));
        if (N3) {
            return;
        }
        zc2 zc2Var = this.y;
        if ((zc2Var == null || TextUtils.isEmpty(zc2Var.getText())) && this.I) {
            return;
        }
        addView(this.y, zdf.t(-2, 30, 49, 20, 2, 20, 13));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == null) {
            l47 d0 = l47.d0(this.e);
            TLRPC.Document document = d0.C0;
            d0.p1();
            this.a = document;
            if (this.s) {
                setSticker(document);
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

    public void setListener(bd2 bd2Var) {
        this.d = bd2Var;
    }

    public void setSticker(TLRPC.Document document) {
        TLRPC.Document document2;
        if (document == null) {
            return;
        }
        this.s = true;
        this.n.c();
        oyb f = av3.f(document, j6c.Wc, 1.0f, null);
        if (f != null) {
            this.h.q(qy5.b(document), a(document), f, document);
            document2 = document;
        } else {
            document2 = document;
            this.h.j(qy5.b(document), a(document), qy5.c(kj4.x(document.thumbs, 90, false, null, false), document), null, 0, document2);
        }
        this.h.setOnClickListener(new wd1((Object) this, (Object) document2, (byte) 17));
    }

    @Override // c6c
    public final void updateColors() {
        f6c f6cVar = this.r;
        TextView textView = this.b;
        if (textView != null) {
            textView.setTextColor(j6c.u0(j6c.Tc, f6cVar));
        }
        TextView textView2 = this.c;
        if (textView2 != null) {
            textView2.setTextColor(j6c.u0(j6c.Tc, f6cVar));
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setSticker(String str) {
        if (str == null) {
            return;
        }
        this.s = true;
        this.n.c();
        this.h.j(qy5.g(str), "256_256", null, null, 0, null);
    }
}
