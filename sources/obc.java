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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class obc extends FrameLayout implements xxb {
    public boolean E;
    public pd0 F;
    public float G;
    public boolean H;
    public ValueAnimator I;
    public int J;
    public int K;
    public ValueAnimator L;
    public int M;
    public final int a;
    public final ayb b;
    public bma c;
    public final gd6 d;
    public final io e;
    public final ls1 f;
    public final ImageView h;
    public boolean n;
    public final gn r;
    public boolean s;
    public int w;
    public long x;
    public boolean y;

    public obc(int i, ayb aybVar, Context context) {
        super(context);
        this.r = new gn(360L, this, f73.h);
        this.s = false;
        this.y = false;
        this.E = false;
        this.J = eyb.O8;
        this.M = 0;
        this.a = i;
        this.b = aybVar;
        setClipChildren(false);
        setClipToPadding(false);
        gd6 gd6Var = new gd6(context, aybVar);
        this.d = gd6Var;
        gd6Var.setTextSize(1, 14.0f);
        gd6Var.setTypeface(bm.o());
        addView(gd6Var, j3f.d(-2, -2.0f, 19, 11.0f, 0.0f, 11.0f, 0.0f));
        t9f.a(gd6Var);
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        addView(imageView, j3f.e(34, 34, 17));
        io ioVar = new io(false, false, false);
        this.e = ioVar;
        ioVar.w(bm.M(11.0f));
        ioVar.x(bm.o());
        ioVar.N = bm.q.x;
        ioVar.b = 17;
        ls1 ls1Var = new ls1(this, context, aybVar);
        this.f = ls1Var;
        addView(ls1Var, j3f.d(-2, -2.0f, 21, 4.66f, 0.0f, 11.0f, 0.0f));
        t9f.a(ls1Var);
        h();
    }

    private int getMeasuringWidth() {
        float M = bm.M(16.66f);
        io ioVar = this.e;
        return bm.M(11.0f) + this.d.getMeasuredWidth() + bm.M(11.0f) + (ioVar.d > 0.0f ? bm.M(4.66f) + ((int) Math.max(M, ioVar.d + bm.M(10.0f))) : 0) + this.M;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTextColor() {
        int i = eyb.t6;
        ayb aybVar = this.b;
        return hp2.f(this.y ? 1.0f : this.G, eyb.u0(i, aybVar), eyb.u0(eyb.xi, aybVar));
    }

    private void setLayout(boolean z) {
        if (this.E == z) {
            return;
        }
        this.E = z;
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.t6));
        hashSet.add(Integer.valueOf(eyb.xi));
    }

    public final void b(long j, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        setLayout(false);
        long j2 = this.x;
        long j3 = tL_forumTopic.id;
        boolean z2 = j2 == j3;
        this.x = j3;
        this.h.setVisibility(8);
        gd6 gd6Var = this.d;
        gd6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (tL_forumTopic.id == 1) {
            spannableStringBuilder.append((CharSequence) "#");
            spannableStringBuilder.append((CharSequence) (tL_forumTopic.hidden ? "\u200b" : " "));
            ip2 ip2Var = new ip2(R.drawable.msg_filled_general, 0);
            ip2Var.I = 0.66f;
            ip2Var.J = 0.66f;
            spannableStringBuilder.setSpan(ip2Var, 0, 1, 18);
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            spannableStringBuilder.append((CharSequence) "x ");
            spannableStringBuilder.setSpan(new bn(tL_forumTopic.icon_emoji_id, gd6Var.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        if (!tL_forumTopic.hidden) {
            spannableStringBuilder.append((CharSequence) tL_forumTopic.title);
        }
        gd6Var.setText(spannableStringBuilder);
        setSelected(z);
        h();
        e(tL_forumTopic.unread_count, mj7.s1(this.a).p2(j, this.x, null), z2);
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
        gd6 gd6Var = this.d;
        gd6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("e\u200b");
        spannableStringBuilder.setSpan(new ip2(R.drawable.menu_topic_add, 0), 0, 1, 33);
        gd6Var.setText(spannableStringBuilder);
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
            lbc lbcVar = new lbc(getContext());
            lbcVar.b.setColor(eyb.u0(eyb.xi, this.b));
            imageView.setImageDrawable(lbcVar);
            i = 2131753051;
        } else {
            i = 2131754274;
        }
        String M0 = ii6.M0(i, null);
        gd6 gd6Var = this.d;
        gd6Var.setText(M0);
        gd6Var.setVisibility(z ? 8 : 0);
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
                this.c = new bma(this);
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
        io ioVar = this.e;
        if (i > 0) {
            this.J = z ? eyb.P8 : eyb.O8;
            ioVar.t(ii6.E(i, ','), z2, true);
        } else {
            this.J = eyb.P8;
            ioVar.t("", z2, true);
        }
        if (z2 && this.K < i) {
            ValueAnimator valueAnimator = this.L;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.L = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.L = ofFloat;
            ofFloat.addUpdateListener(new mbc(this, (byte) 0));
            this.L.addListener(new icb(this, (byte) 16));
            o40.p(2.0f, this.L);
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
        gd6 gd6Var = this.d;
        gd6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x");
        rh6 rh6Var = new rh6(bm.M(42.0f), gd6Var);
        rh6Var.e = 0.95f;
        spannableStringBuilder.setSpan(rh6Var, 0, 1, 33);
        gd6Var.setText(spannableStringBuilder);
        setSelected(false);
        h();
        e(0, true, false);
        if (this.s) {
            this.s = false;
        }
    }

    public final void g(long j, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        setLayout(true);
        long n = si3.n(tL_forumTopic.from_id);
        boolean z2 = this.x == n;
        this.x = n;
        this.h.setVisibility(8);
        gd6 gd6Var = this.d;
        gd6Var.setVisibility(0);
        pd0 pd0Var = this.F;
        int i = this.a;
        if (pd0Var == null) {
            pd0 pd0Var2 = new pd0(18.0f, i, gd6Var);
            this.F = pd0Var2;
            pd0Var2.w = false;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TLObject b2 = mj7.s1(i).b2(n);
        if (b2 != null) {
            spannableStringBuilder.append((CharSequence) "x  ");
            pd0 pd0Var3 = this.F;
            ad0 ad0Var = pd0Var3.c;
            ad0Var.o(b2);
            pd0Var3.b.U(b2, ad0Var, null);
            spannableStringBuilder.setSpan(this.F, 0, 1, 33);
        }
        spannableStringBuilder.append((CharSequence) si3.k(glc.t0, n));
        gd6Var.setText(TextUtils.ellipsize(spannableStringBuilder, gd6Var.getPaint(), bm.M(150.0f), TextUtils.TruncateAt.END));
        setSelected(z);
        e(tL_forumTopic.unread_count, mj7.s1(i).p2(j, n, null), z2);
        if (this.s) {
            this.s = false;
        }
    }

    public long getTopicId() {
        return this.x;
    }

    public final void h() {
        int textColor = getTextColor();
        gd6 gd6Var = this.d;
        gd6Var.setTextColor(textColor);
        gd6Var.setEmojiColor(textColor);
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
        int M = bm.M(11.0f);
        int i7 = i6 / 2;
        gd6 gd6Var = this.d;
        gd6Var.layout(M, i7 - (gd6Var.getMeasuredHeight() / 2), gd6Var.getMeasuredWidth() + bm.M(11.0f), (gd6Var.getMeasuredHeight() / 2) + i7);
        float f = this.e.d;
        ls1 ls1Var = this.f;
        if (f > 0.0f) {
            ls1Var.layout(((i5 - bm.M(11.0f)) - this.M) - ls1Var.getMeasuredWidth(), i7 - (ls1Var.getMeasuredHeight() / 2), (i5 - bm.M(11.0f)) - this.M, (ls1Var.getMeasuredHeight() / 2) + i7);
        } else {
            ls1Var.layout(bm.M(4.66f) + gd6Var.getMeasuredWidth() + bm.M(11.0f), i7 - (ls1Var.getMeasuredHeight() / 2), ls1Var.getMeasuredWidth() + bm.M(4.66f) + gd6Var.getMeasuredWidth() + bm.M(11.0f), (ls1Var.getMeasuredHeight() / 2) + i7);
        }
        if (this.w != 0 && ls1Var.getLeft() != this.w) {
            ls1Var.setTranslationX((-ls1Var.getLeft()) + this.w);
            ls1Var.animate().translationX(0.0f).setDuration(320L).setInterpolator(f73.h).start();
        }
        this.w = ls1Var.getLeft();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.d.measure(i, i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(getMeasuringWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(36.0f), TLObject.FLAG_30));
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
        ofFloat.addUpdateListener(new mbc(this, (byte) 1));
        this.I.addListener(new iaa((byte) 10, this, z));
        this.I.setInterpolator(f73.h);
        this.I.setDuration(320L);
        this.I.start();
    }

    @Override // xxb
    public final void updateColors() {
        try {
            if (this.d != null && this.f != null) {
                h();
            }
            ImageView imageView = this.h;
            if (imageView == null || !(imageView.getDrawable() instanceof lbc)) {
                return;
            }
            lbc lbcVar = (lbc) imageView.getDrawable();
            lbcVar.b.setColor(eyb.u0(eyb.xi, this.b));
            imageView.invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
