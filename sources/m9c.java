// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class m9c extends FrameLayout implements bwb {
    public boolean E;
    public od0 F;
    public float G;
    public boolean H;
    public ValueAnimator I;
    public int J;
    public int K;
    public ValueAnimator L;
    public int M;
    public final int a;
    public final ewb b;
    public nka c;
    public final hc6 d;
    public final ho e;
    public final cp4 f;
    public final ImageView h;
    public boolean n;
    public final fn r;
    public boolean s;
    public int w;
    public long x;
    public boolean y;

    public m9c(int i, ewb ewbVar, Context context) {
        super(context);
        this.r = new fn(360L, this, r63.h);
        this.s = false;
        this.y = false;
        this.E = false;
        this.J = jwb.U8;
        this.M = 0;
        this.a = i;
        this.b = ewbVar;
        setClipChildren(false);
        setClipToPadding(false);
        hc6 hc6Var = new hc6(context, ewbVar);
        this.d = hc6Var;
        hc6Var.setTextSize(1, 14.0f);
        hc6Var.setTypeface(am.o());
        addView(hc6Var, b1f.d(-2, -2.0f, 19, 11.0f, 0.0f, 11.0f, 0.0f));
        n7f.a(hc6Var);
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        addView(imageView, b1f.e(34, 34, 17));
        ho hoVar = new ho(false, false, false);
        this.e = hoVar;
        hoVar.w(am.M(11.0f));
        hoVar.x(am.o());
        hoVar.N = am.q.x;
        hoVar.b = 17;
        cp4 cp4Var = new cp4(this, context, ewbVar);
        this.f = cp4Var;
        addView(cp4Var, b1f.d(-2, -2.0f, 21, 4.66f, 0.0f, 11.0f, 0.0f));
        n7f.a(cp4Var);
        h();
    }

    private int getMeasuringWidth() {
        float M = am.M(16.66f);
        ho hoVar = this.e;
        return am.M(11.0f) + this.d.getMeasuredWidth() + am.M(11.0f) + (hoVar.d > 0.0f ? am.M(4.66f) + ((int) Math.max(M, hoVar.d + am.M(10.0f))) : 0) + this.M;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTextColor() {
        int i = jwb.z6;
        ewb ewbVar = this.b;
        return vo2.f(this.y ? 1.0f : this.G, jwb.w0(i, ewbVar), jwb.w0(jwb.Di, ewbVar));
    }

    private void setLayout(boolean z) {
        if (this.E == z) {
            return;
        }
        this.E = z;
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.z6));
        hashSet.add(Integer.valueOf(jwb.Di));
    }

    public final void b(long j, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        setLayout(false);
        long j2 = this.x;
        long j3 = tL_forumTopic.id;
        boolean z2 = j2 == j3;
        this.x = j3;
        this.h.setVisibility(8);
        hc6 hc6Var = this.d;
        hc6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (tL_forumTopic.id == 1) {
            spannableStringBuilder.append((CharSequence) "#");
            spannableStringBuilder.append((CharSequence) (tL_forumTopic.hidden ? "\u200b" : " "));
            wo2 wo2Var = new wo2(R.drawable.msg_filled_general, 0);
            wo2Var.I = 0.66f;
            wo2Var.J = 0.66f;
            spannableStringBuilder.setSpan(wo2Var, 0, 1, 18);
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            spannableStringBuilder.append((CharSequence) "x ");
            spannableStringBuilder.setSpan(new an(tL_forumTopic.icon_emoji_id, hc6Var.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        if (!tL_forumTopic.hidden) {
            spannableStringBuilder.append((CharSequence) tL_forumTopic.title);
        }
        hc6Var.setText(spannableStringBuilder);
        setSelected(z);
        h();
        e(tL_forumTopic.unread_count, li7.s1(this.a).p2(j, this.x, null), z2);
        boolean z3 = tL_forumTopic.pinned;
        if (this.s != z3) {
            this.s = z3;
        }
    }

    public final void c() {
        setLayout(false);
        this.x = 0L;
        this.y = true;
        this.h.setVisibility(8);
        hc6 hc6Var = this.d;
        hc6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("e\u200b");
        spannableStringBuilder.setSpan(new wo2(R.drawable.menu_topic_add, 0), 0, 1, 33);
        hc6Var.setText(spannableStringBuilder);
        setSelected(false);
        h();
        e(0, true, false);
        if (this.s) {
            this.s = false;
        }
    }

    public final void d(boolean z, boolean z2, boolean z3) {
        int i;
        setLayout(z2);
        this.x = 0L;
        this.y = false;
        int i2 = z ? 0 : 8;
        ImageView imageView = this.h;
        imageView.setVisibility(i2);
        if (z) {
            j9c j9cVar = new j9c(getContext());
            j9cVar.b.setColor(jwb.w0(jwb.Di, this.b));
            imageView.setImageDrawable(j9cVar);
            i = 2131753051;
        } else {
            i = 2131754274;
        }
        String M0 = jh6.M0(i, null);
        hc6 hc6Var = this.d;
        hc6Var.setText(M0);
        hc6Var.setVisibility(z ? 8 : 0);
        setSelected(z3);
        h();
        e(0, true, false);
        if (this.s) {
            this.s = false;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != this.d) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float d = this.r.d(this.n);
        if (d > 0.0f) {
            if (this.c == null) {
                this.c = new nka(this);
            }
            canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
            this.c.a(canvas, d);
            canvas.translate((-getWidth()) / 2.0f, (-getHeight()) / 2.0f);
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    public final void e(int i, boolean z, boolean z2) {
        ho hoVar = this.e;
        if (i > 0) {
            this.J = z ? jwb.V8 : jwb.U8;
            hoVar.t(jh6.E(i, ','), z2, true);
        } else {
            this.J = jwb.V8;
            hoVar.t("", z2, true);
        }
        if (z2 && this.K < i) {
            ValueAnimator valueAnimator = this.L;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.L = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.L = ofFloat;
            ofFloat.addUpdateListener(new k9c(this, (byte) 0));
            this.L.addListener(new ocb(this, (byte) 14));
            j10.o(2.0f, this.L);
            this.L.setDuration(200L);
            this.L.start();
        }
        this.K = i;
        this.f.invalidate();
        if (getMeasuringWidth() != getMeasuredWidth()) {
            requestLayout();
        }
    }

    public final void f() {
        setLayout(false);
        this.x = -1L;
        this.h.setVisibility(8);
        hc6 hc6Var = this.d;
        hc6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x");
        sg6 sg6Var = new sg6(am.M(42.0f), hc6Var);
        sg6Var.e = 0.95f;
        spannableStringBuilder.setSpan(sg6Var, 0, 1, 33);
        hc6Var.setText(spannableStringBuilder);
        setSelected(false);
        h();
        e(0, true, false);
        if (this.s) {
            this.s = false;
        }
    }

    public final void g(long j, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        setLayout(true);
        long n = fi3.n(tL_forumTopic.from_id);
        boolean z2 = this.x == n;
        this.x = n;
        this.h.setVisibility(8);
        hc6 hc6Var = this.d;
        hc6Var.setVisibility(0);
        od0 od0Var = this.F;
        int i = this.a;
        if (od0Var == null) {
            od0 od0Var2 = new od0(18.0f, i, hc6Var);
            this.F = od0Var2;
            od0Var2.w = false;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TLObject b2 = li7.s1(i).b2(n);
        if (b2 != null) {
            spannableStringBuilder.append((CharSequence) "x  ");
            od0 od0Var3 = this.F;
            zc0 zc0Var = od0Var3.c;
            zc0Var.o(b2);
            od0Var3.b.U(b2, zc0Var, null);
            spannableStringBuilder.setSpan(this.F, 0, 1, 33);
        }
        spannableStringBuilder.append((CharSequence) fi3.k(djc.t0, n));
        hc6Var.setText(TextUtils.ellipsize(spannableStringBuilder, hc6Var.getPaint(), am.M(150.0f), TextUtils.TruncateAt.END));
        setSelected(z);
        e(tL_forumTopic.unread_count, li7.s1(i).p2(j, n, null), z2);
        if (this.s) {
            this.s = false;
        }
    }

    public long getTopicId() {
        return this.x;
    }

    public final void h() {
        int textColor = getTextColor();
        hc6 hc6Var = this.d;
        hc6Var.setTextColor(textColor);
        hc6Var.setEmojiColor(textColor);
        this.f.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        int i6 = i4 - i2;
        ImageView imageView = this.h;
        int measuredWidth = (i5 - imageView.getMeasuredWidth()) / 2;
        int measuredHeight = (i6 - imageView.getMeasuredHeight()) / 2;
        imageView.layout(measuredWidth, measuredHeight, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight() + measuredHeight);
        int M = am.M(11.0f);
        int i7 = i6 / 2;
        hc6 hc6Var = this.d;
        hc6Var.layout(M, i7 - (hc6Var.getMeasuredHeight() / 2), hc6Var.getMeasuredWidth() + am.M(11.0f), (hc6Var.getMeasuredHeight() / 2) + i7);
        float f = this.e.d;
        cp4 cp4Var = this.f;
        if (f > 0.0f) {
            cp4Var.layout(((i5 - am.M(11.0f)) - this.M) - cp4Var.getMeasuredWidth(), i7 - (cp4Var.getMeasuredHeight() / 2), (i5 - am.M(11.0f)) - this.M, (cp4Var.getMeasuredHeight() / 2) + i7);
        } else {
            cp4Var.layout(am.M(4.66f) + hc6Var.getMeasuredWidth() + am.M(11.0f), i7 - (cp4Var.getMeasuredHeight() / 2), cp4Var.getMeasuredWidth() + am.M(4.66f) + hc6Var.getMeasuredWidth() + am.M(11.0f), (cp4Var.getMeasuredHeight() / 2) + i7);
        }
        if (this.w != 0 && cp4Var.getLeft() != this.w) {
            cp4Var.setTranslationX((-cp4Var.getLeft()) + this.w);
            cp4Var.animate().translationX(0.0f).setDuration(320L).setInterpolator(r63.h).start();
        }
        this.w = cp4Var.getLeft();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.d.measure(i, i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(getMeasuringWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(36.0f), TLObject.FLAG_30));
    }

    public void setReorder(boolean z) {
        this.n = z;
        invalidate();
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        if (this.H == z) {
            return;
        }
        this.H = z;
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.G, z ? 1.0f : 0.0f);
        this.I = ofFloat;
        ofFloat.addUpdateListener(new k9c(this, (byte) 1));
        this.I.addListener(new z8a((byte) 10, this, z));
        this.I.setInterpolator(r63.h);
        this.I.setDuration(320L);
        this.I.start();
    }

    @Override // bwb
    public final void updateColors() {
        try {
            if (this.d != null && this.f != null) {
                h();
            }
            ImageView imageView = this.h;
            if (imageView == null || !(imageView.getDrawable() instanceof j9c)) {
                return;
            }
            j9c j9cVar = (j9c) imageView.getDrawable();
            j9cVar.b.setColor(jwb.w0(jwb.Di, this.b));
            imageView.invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}
