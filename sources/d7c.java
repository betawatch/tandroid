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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class d7c extends FrameLayout implements otb {
    public boolean E;
    public dd0 F;
    public float G;
    public boolean H;
    public ValueAnimator I;
    public int J;
    public int K;
    public ValueAnimator L;
    public int M;
    public final int a;
    public final rtb b;
    public fia c;
    public final ma6 d;
    public final tn e;
    public final no4 f;
    public final ImageView h;
    public boolean n;
    public final tm r;
    public boolean s;
    public int w;
    public long x;
    public boolean y;

    public d7c(int i, rtb rtbVar, Context context) {
        super(context);
        this.r = new tm(360L, this, j63.h);
        this.s = false;
        this.y = false;
        this.E = false;
        this.J = wtb.U8;
        this.M = 0;
        this.a = i;
        this.b = rtbVar;
        setClipChildren(false);
        setClipToPadding(false);
        ma6 ma6Var = new ma6(context, rtbVar);
        this.d = ma6Var;
        ma6Var.setTextSize(1, 14.0f);
        ma6Var.setTypeface(ol.o());
        addView(ma6Var, sye.d(-2, -2.0f, 19, 11.0f, 0.0f, 11.0f, 0.0f));
        d5f.a(ma6Var);
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        addView(imageView, sye.e(34, 34, 17));
        tn tnVar = new tn(false, false, false);
        this.e = tnVar;
        tnVar.w(ol.M(11.0f));
        tnVar.x(ol.o());
        tnVar.N = ol.q.x;
        tnVar.b = 17;
        no4 no4Var = new no4(this, context, rtbVar);
        this.f = no4Var;
        addView(no4Var, sye.d(-2, -2.0f, 21, 4.66f, 0.0f, 11.0f, 0.0f));
        d5f.a(no4Var);
        h();
    }

    private int getMeasuringWidth() {
        float M = ol.M(16.66f);
        tn tnVar = this.e;
        return ol.M(11.0f) + this.d.getMeasuredWidth() + ol.M(11.0f) + (tnVar.d > 0.0f ? ol.M(4.66f) + ((int) Math.max(M, tnVar.d + ol.M(10.0f))) : 0) + this.M;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTextColor() {
        int i = wtb.z6;
        rtb rtbVar = this.b;
        return lo2.f(this.y ? 1.0f : this.G, wtb.v0(i, rtbVar), wtb.v0(wtb.Fi, rtbVar));
    }

    private void setLayout(boolean z) {
        if (this.E == z) {
            return;
        }
        this.E = z;
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.z6));
        hashSet.add(Integer.valueOf(wtb.Fi));
    }

    public final void b(long j, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        setLayout(false);
        long j2 = this.x;
        long j3 = tL_forumTopic.id;
        boolean z2 = j2 == j3;
        this.x = j3;
        this.h.setVisibility(8);
        ma6 ma6Var = this.d;
        ma6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (tL_forumTopic.id == 1) {
            spannableStringBuilder.append((CharSequence) "#");
            spannableStringBuilder.append((CharSequence) (tL_forumTopic.hidden ? "\u200b" : " "));
            mo2 mo2Var = new mo2(R.drawable.msg_filled_general, 0);
            mo2Var.I = 0.66f;
            mo2Var.J = 0.66f;
            spannableStringBuilder.setSpan(mo2Var, 0, 1, 18);
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            spannableStringBuilder.append((CharSequence) "x ");
            spannableStringBuilder.setSpan(new om(tL_forumTopic.icon_emoji_id, ma6Var.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        if (!tL_forumTopic.hidden) {
            spannableStringBuilder.append((CharSequence) tL_forumTopic.title);
        }
        ma6Var.setText(spannableStringBuilder);
        setSelected(z);
        h();
        e(tL_forumTopic.unread_count, yg7.s1(this.a).p2(j, this.x, null), z2);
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
        ma6 ma6Var = this.d;
        ma6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("e\u200b");
        spannableStringBuilder.setSpan(new mo2(R.drawable.menu_topic_add, 0), 0, 1, 33);
        ma6Var.setText(spannableStringBuilder);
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
            a7c a7cVar = new a7c(getContext());
            a7cVar.b.setColor(wtb.v0(wtb.Fi, this.b));
            imageView.setImageDrawable(a7cVar);
            i = 2131753049;
        } else {
            i = 2131754274;
        }
        String M0 = of6.M0(i, null);
        ma6 ma6Var = this.d;
        ma6Var.setText(M0);
        ma6Var.setVisibility(z ? 8 : 0);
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
                this.c = new fia(this);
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
        tn tnVar = this.e;
        if (i > 0) {
            this.J = z ? wtb.V8 : wtb.U8;
            tnVar.t(of6.E(i, ','), z2, true);
        } else {
            this.J = wtb.V8;
            tnVar.t("", z2, true);
        }
        if (z2 && this.K < i) {
            ValueAnimator valueAnimator = this.L;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.L = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.L = ofFloat;
            ofFloat.addUpdateListener(new b7c(this, (byte) 0));
            this.L.addListener(new jfb(this, (byte) 8));
            z00.o(2.0f, this.L);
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
        ma6 ma6Var = this.d;
        ma6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x");
        xe6 xe6Var = new xe6(ol.M(42.0f), ma6Var);
        xe6Var.e = 0.95f;
        spannableStringBuilder.setSpan(xe6Var, 0, 1, 33);
        ma6Var.setText(spannableStringBuilder);
        setSelected(false);
        h();
        e(0, true, false);
        if (this.s) {
            this.s = false;
        }
    }

    public final void g(long j, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        setLayout(true);
        long n = uh3.n(tL_forumTopic.from_id);
        boolean z2 = this.x == n;
        this.x = n;
        this.h.setVisibility(8);
        ma6 ma6Var = this.d;
        ma6Var.setVisibility(0);
        dd0 dd0Var = this.F;
        int i = this.a;
        if (dd0Var == null) {
            dd0 dd0Var2 = new dd0(18.0f, i, ma6Var);
            this.F = dd0Var2;
            dd0Var2.w = false;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TLObject b2 = yg7.s1(i).b2(n);
        if (b2 != null) {
            spannableStringBuilder.append((CharSequence) "x  ");
            dd0 dd0Var3 = this.F;
            oc0 oc0Var = dd0Var3.c;
            oc0Var.o(b2);
            dd0Var3.b.U(b2, oc0Var, null);
            spannableStringBuilder.setSpan(this.F, 0, 1, 33);
        }
        spannableStringBuilder.append((CharSequence) uh3.k(xgc.t0, n));
        ma6Var.setText(TextUtils.ellipsize(spannableStringBuilder, ma6Var.getPaint(), ol.M(150.0f), TextUtils.TruncateAt.END));
        setSelected(z);
        e(tL_forumTopic.unread_count, yg7.s1(i).p2(j, n, null), z2);
        if (this.s) {
            this.s = false;
        }
    }

    public long getTopicId() {
        return this.x;
    }

    public final void h() {
        int textColor = getTextColor();
        ma6 ma6Var = this.d;
        ma6Var.setTextColor(textColor);
        ma6Var.setEmojiColor(textColor);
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
        int M = ol.M(11.0f);
        int i7 = i6 / 2;
        ma6 ma6Var = this.d;
        ma6Var.layout(M, i7 - (ma6Var.getMeasuredHeight() / 2), ma6Var.getMeasuredWidth() + ol.M(11.0f), (ma6Var.getMeasuredHeight() / 2) + i7);
        float f = this.e.d;
        no4 no4Var = this.f;
        if (f > 0.0f) {
            no4Var.layout(((i5 - ol.M(11.0f)) - this.M) - no4Var.getMeasuredWidth(), i7 - (no4Var.getMeasuredHeight() / 2), (i5 - ol.M(11.0f)) - this.M, (no4Var.getMeasuredHeight() / 2) + i7);
        } else {
            no4Var.layout(ol.M(4.66f) + ma6Var.getMeasuredWidth() + ol.M(11.0f), i7 - (no4Var.getMeasuredHeight() / 2), no4Var.getMeasuredWidth() + ol.M(4.66f) + ma6Var.getMeasuredWidth() + ol.M(11.0f), (no4Var.getMeasuredHeight() / 2) + i7);
        }
        if (this.w != 0 && no4Var.getLeft() != this.w) {
            no4Var.setTranslationX((-no4Var.getLeft()) + this.w);
            no4Var.animate().translationX(0.0f).setDuration(320L).setInterpolator(j63.h).start();
        }
        this.w = no4Var.getLeft();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.d.measure(i, i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(getMeasuringWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(36.0f), TLObject.FLAG_30));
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
        ofFloat.addUpdateListener(new b7c(this, (byte) 1));
        this.I.addListener(new s6a((byte) 10, this, z));
        this.I.setInterpolator(j63.h);
        this.I.setDuration(320L);
        this.I.start();
    }

    @Override // otb
    public final void updateColors() {
        try {
            if (this.d != null && this.f != null) {
                h();
            }
            ImageView imageView = this.h;
            if (imageView == null || !(imageView.getDrawable() instanceof a7c)) {
                return;
            }
            a7c a7cVar = (a7c) imageView.getDrawable();
            a7cVar.b.setColor(wtb.v0(wtb.Fi, this.b));
            imageView.invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }
}
