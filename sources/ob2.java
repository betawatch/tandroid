// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public abstract class ob2 extends LinearLayout implements ptb {
    public static final /* synthetic */ int M = 0;
    public boolean E;
    public boolean F;
    public AnimatorSet G;
    public boolean H;
    public boolean I;
    public float J;
    public int K;
    public boolean L;
    public TLRPC.Document a;
    public final TextView b;
    public final TextView c;
    public nb2 d;
    public final int e;
    public final FrameLayout f;
    public bf0 h;
    public bf0 n;
    public final stb r;
    public boolean s;
    public o79 w;
    public TextView x;
    public lb2 y;

    public ob2(Context context, int i, TLRPC.Document document, stb stbVar) {
        super(context);
        setOrientation(1);
        this.e = i;
        this.r = stbVar;
        setPadding(0, pl.M(8.0f), 0, 0);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pl.o());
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
        bf0 bf0Var = new bf0(context);
        this.h = bf0Var;
        bf0Var.getImageReceiver().S0 = true;
        frameLayout.addView(this.h, sye.c(112.0f, es7.w1));
        d5f.a(this.h);
        bf0 bf0Var2 = new bf0(context);
        this.n = bf0Var2;
        bf0Var2.getImageReceiver().S0 = true;
        frameLayout.addView(this.n, sye.c(112.0f, es7.w1));
        this.n.setVisibility(8);
        this.n.setAlpha(0.0f);
        d5f.a(this.n);
        e();
        updateColors();
        String M0 = qf6.M0(2131747911, null);
        String M02 = qf6.M0(2131747909, null);
        textView.setText(M0);
        textView2.setText(M02);
        textView2.setMaxWidth(gk5.a(textView2.getText(), textView2.getPaint()));
        this.h.setContentDescription(textView2.getText());
        this.a = document;
        if (document == null) {
            iw6 d0 = iw6.d0(i);
            TLRPC.Document document2 = d0.z0;
            d0.p1();
            this.a = document2;
        }
    }

    public static String a(TLRPC.Document document) {
        float min;
        float f;
        int i;
        if (pl.Q1()) {
            min = pl.Q0();
            f = 0.4f;
        } else {
            Point point = pl.q;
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
        if (u87.L2(document, true) && i2 == 0 && i == 0) {
            i2 = 512;
            i = 512;
        }
        if (i2 == 0) {
            i = (int) f2;
            i2 = pl.M(100.0f) + i;
        }
        int i4 = (int) ((f2 / i2) * i);
        int i5 = (int) f2;
        float f3 = i4;
        if (f3 > f2) {
            i5 = (int) ((f2 / f3) * i5);
            i4 = i5;
        }
        float f4 = i5;
        float f5 = pl.p;
        int i6 = (int) (f4 / f5);
        int i7 = (int) (i4 / f5);
        Locale locale = Locale.US;
        return en4.m(i6, i7, "_");
    }

    public final void b(boolean z, boolean z2, SpannableStringBuilder spannableStringBuilder, String str, View.OnClickListener onClickListener) {
        if (this.E == z) {
            return;
        }
        this.E = z;
        this.F = z2;
        if (z) {
            if (this.w == null) {
                o79 o79Var = new o79(getContext());
                this.w = o79Var;
                o79Var.setScaleType(ImageView.ScaleType.CENTER);
                this.w.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                this.w.setBackground(wtb.K(pl.M(78.0f), 469762048));
                o79 o79Var2 = this.w;
                if (z2) {
                    o79Var2.setImageResource(R.drawable.filled_chatlist2);
                } else {
                    o79Var2.f(R.raw.large_message_lock, 80, 80, null);
                    this.w.setOnClickListener(new s91(this, (byte) 13));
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
            textView2.setMaxWidth(gk5.a(textView2.getText(), this.x.getPaint()));
            TextView textView3 = this.x;
            int i = wtb.Zc;
            stb stbVar = this.r;
            uub.X(textView3, i, stbVar);
            this.x.setLineSpacing(pl.M(2.0f), 1.0f);
            if (this.y == null) {
                lb2 lb2Var = new lb2(getContext());
                this.y = lb2Var;
                lb2Var.setTextAlignment(4);
                this.y.setGravity(17);
                this.y.setTypeface(pl.o());
                this.y.setTextSize(1, 14.0f);
                this.y.setPadding(pl.M(13.0f), pl.M(5.0f), pl.M(13.0f), pl.M(8.0f));
                lb2 lb2Var2 = this.y;
                int M2 = pl.M(15.0f);
                lb2Var2.setBackground(wtb.i0(M2, M2, M2, M2, 503316480, 855638016, 855638016));
                d5f.a(this.y);
            }
            this.y.setText(str);
            uub.X(this.y, i, stbVar);
            this.y.setOnClickListener(onClickListener);
        }
        e();
    }

    public final void c(CharSequence charSequence, CharSequence charSequence2) {
        this.I = true;
        if (TextUtils.isEmpty(charSequence == null ? null : charSequence.toString().trim())) {
            charSequence = qf6.M0(2131747911, null);
        }
        this.b.setText(charSequence);
        if (TextUtils.isEmpty(charSequence2 == null ? null : charSequence2.toString().trim())) {
            charSequence2 = qf6.M0(2131747909, null);
        }
        TextView textView = this.c;
        textView.setText(charSequence2);
        textView.setMaxWidth(textView.getText().length() > 60 ? Math.min((int) (pl.q.x * 0.5f), gk5.a(textView.getText(), textView.getPaint())) : (int) (pl.q.x * 0.5f));
    }

    public final void d() {
        AnimatorSet animatorSet = this.G;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.n.setVisibility(0);
        this.h.setVisibility(0);
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.G = animatorSet2;
        animatorSet2.setDuration(420L);
        this.G.setInterpolator(k63.h);
        this.G.addListener(new y7(this));
        AnimatorSet animatorSet3 = this.G;
        Property property = View.ALPHA;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.n, (Property<bf0, Float>) property, 0.0f, 1.0f);
        Property property2 = View.SCALE_X;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.n, (Property<bf0, Float>) property2, 0.7f, 1.0f);
        Property property3 = View.SCALE_Y;
        Property property4 = View.TRANSLATION_Y;
        animatorSet3.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(this.n, (Property<bf0, Float>) property3, 0.7f, 1.0f), ObjectAnimator.ofFloat(this.n, (Property<bf0, Float>) property4, -pl.M(24.0f), 0.0f), ObjectAnimator.ofFloat(this.h, (Property<bf0, Float>) property, 1.0f, 0.0f), ObjectAnimator.ofFloat(this.h, (Property<bf0, Float>) property2, 1.0f, 0.7f), ObjectAnimator.ofFloat(this.h, (Property<bf0, Float>) property3, 1.0f, 0.7f), ObjectAnimator.ofFloat(this.h, (Property<bf0, Float>) property4, 0.0f, pl.M(24.0f)));
        this.G.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.L) {
            canvas2 = canvas;
        } else {
            stb stbVar = this.r;
            if (stbVar != null) {
                stbVar.c(0.0f, this.J + pl.M(4.0f), getMeasuredWidth(), this.K);
            } else {
                wtb.q(0.0f, this.J + pl.M(4.0f), getMeasuredWidth(), this.K);
            }
            canvas2 = canvas;
            canvas2.drawRoundRect(0.0f, 0.0f, getWidth(), getHeight(), pl.M(16.0f), pl.M(16.0f), wtb.U0("paintChatActionBackground", stbVar));
        }
        if (!this.s) {
            this.s = true;
            setSticker(this.a);
        }
        super.dispatchDraw(canvas2);
    }

    public final void e() {
        removeAllViews();
        if (!this.E) {
            addView(this.b, sye.t(-2, -2, 1, 20, 6, 20, 6));
            addView(this.c, sye.t(-2, -2, 1, 20, 6, 20, 6));
            addView(this.f, sye.t(es7.w1, es7.w1, 1, 16, 10, 16, 16));
            return;
        }
        addView(this.w, sye.t(78, 78, 49, 20, 9, 20, 9));
        boolean N3 = ah7.s1(this.e).N3();
        addView(this.x, sye.t(-2, -2, 49, 20, 0, 20, N3 ? 13 : 9));
        if (N3) {
            return;
        }
        lb2 lb2Var = this.y;
        if ((lb2Var == null || TextUtils.isEmpty(lb2Var.getText())) && this.F) {
            return;
        }
        addView(this.y, sye.t(-2, 30, 49, 20, 2, 20, 13));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.a == null) {
            iw6 d0 = iw6.d0(this.e);
            TLRPC.Document document = d0.z0;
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
        this.H = true;
        boolean z = this.I;
        TextView textView = this.c;
        if (!z) {
            textView.setVisibility(0);
        }
        this.h.setVisibility(0);
        super.onMeasure(i, i2);
        if (getMeasuredHeight() <= View.MeasureSpec.getSize(i2) || this.I) {
            if (!this.I) {
                textView.setVisibility(0);
            }
            this.h.setVisibility(0);
        } else {
            textView.setVisibility(8);
            this.h.setVisibility(8);
        }
        this.H = false;
        super.onMeasure(i, i2);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.H) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        super.setBackground(drawable);
        this.L = true;
    }

    public void setListener(nb2 nb2Var) {
        this.d = nb2Var;
    }

    public void setSticker(TLRPC.Document document) {
        TLRPC.Document document2;
        if (document == null) {
            return;
        }
        this.s = true;
        this.n.b();
        cmb f = nr3.f(document, wtb.cd, 1.0f, null);
        if (f != null) {
            this.h.q(er5.b(document), a(document), f, document);
            document2 = document;
        } else {
            document2 = document;
            this.h.j(er5.b(document), a(document), er5.c(qe4.x(document.thumbs, 90, false, null, false), document), null, 0, document2);
        }
        this.h.setOnClickListener(new sc1((Object) this, (Object) document2, (byte) 17));
    }

    @Override // ptb
    public final void updateColors() {
        stb stbVar = this.r;
        TextView textView = this.b;
        if (textView != null) {
            textView.setTextColor(wtb.v0(wtb.Zc, stbVar));
        }
        TextView textView2 = this.c;
        if (textView2 != null) {
            textView2.setTextColor(wtb.v0(wtb.Zc, stbVar));
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setSticker(String str) {
        if (str == null) {
            return;
        }
        this.s = true;
        this.n.b();
        this.h.j(er5.g(str), "256_256", null, null, 0, null);
    }
}
