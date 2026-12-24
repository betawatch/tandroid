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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class dmc extends FrameLayout implements e8c {
    public boolean H;
    public af0 I;
    public float J;
    public boolean K;
    public ValueAnimator L;
    public int M;
    public int N;
    public ValueAnimator O;
    public int P;
    public final int a;
    public final h8c b;
    public rva c;
    public final vj6 d;
    public final jp e;
    public final dd f;
    public final ImageView h;
    public boolean n;
    public final io r;
    public boolean s;
    public int w;
    public long x;
    public boolean y;

    public dmc(int i, h8c h8cVar, Context context) {
        super(context);
        this.r = new io(360L, this, m93.h);
        this.s = false;
        this.y = false;
        this.H = false;
        this.M = l8c.O8;
        this.P = 0;
        this.a = i;
        this.b = h8cVar;
        setClipChildren(false);
        setClipToPadding(false);
        vj6 vj6Var = new vj6(context, h8cVar);
        this.d = vj6Var;
        vj6Var.setTextSize(1, 14.0f);
        vj6Var.setTypeface(cn.o());
        addView(vj6Var, mgf.d(-2, -2.0f, 19, 11.0f, 0.0f, 11.0f, 0.0f));
        anf.a(vj6Var);
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        addView(imageView, mgf.e(34, 34, 17));
        jp jpVar = new jp(false, false, false);
        this.e = jpVar;
        jpVar.w(cn.M(11.0f));
        jpVar.x(cn.o());
        jpVar.N = cn.q.x;
        jpVar.b = 17;
        dd ddVar = new dd(this, context, h8cVar);
        this.f = ddVar;
        addView(ddVar, mgf.d(-2, -2.0f, 21, 4.66f, 0.0f, 11.0f, 0.0f));
        anf.a(ddVar);
        h();
    }

    private int getMeasuringWidth() {
        float M = cn.M(16.66f);
        jp jpVar = this.e;
        return cn.M(11.0f) + this.d.getMeasuredWidth() + cn.M(11.0f) + (jpVar.d > 0.0f ? cn.M(4.66f) + ((int) Math.max(M, jpVar.d + cn.M(10.0f))) : 0) + this.P;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTextColor() {
        int i = l8c.t6;
        h8c h8cVar = this.b;
        return or2.f(this.y ? 1.0f : this.J, l8c.u0(i, h8cVar), l8c.u0(l8c.xi, h8cVar));
    }

    private void setLayout(boolean z) {
        if (this.H == z) {
            return;
        }
        this.H = z;
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.t6));
        hashSet.add(Integer.valueOf(l8c.xi));
    }

    public final void b(long j, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        setLayout(false);
        long j2 = this.x;
        long j3 = tL_forumTopic.id;
        boolean z2 = j2 == j3;
        this.x = j3;
        this.h.setVisibility(8);
        vj6 vj6Var = this.d;
        vj6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (tL_forumTopic.id == 1) {
            spannableStringBuilder.append((CharSequence) "#");
            spannableStringBuilder.append((CharSequence) (tL_forumTopic.hidden ? "\u200b" : " "));
            pr2 pr2Var = new pr2(R.drawable.msg_filled_general, 0);
            pr2Var.L = 0.66f;
            pr2Var.M = 0.66f;
            spannableStringBuilder.setSpan(pr2Var, 0, 1, 18);
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            spannableStringBuilder.append((CharSequence) "x ");
            spannableStringBuilder.setSpan(new co(tL_forumTopic.icon_emoji_id, vj6Var.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        if (!tL_forumTopic.hidden) {
            spannableStringBuilder.append((CharSequence) tL_forumTopic.title);
        }
        vj6Var.setText(spannableStringBuilder);
        setSelected(z);
        h();
        e(tL_forumTopic.unread_count, pq7.v1(this.a).s2(j, this.x, null), z2);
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
        vj6 vj6Var = this.d;
        vj6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("e\u200b");
        spannableStringBuilder.setSpan(new pr2(R.drawable.menu_topic_add, 0), 0, 1, 33);
        vj6Var.setText(spannableStringBuilder);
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
            amc amcVar = new amc(getContext());
            amcVar.b.setColor(l8c.u0(l8c.xi, this.b));
            imageView.setImageDrawable(amcVar);
            i = 2131753019;
        } else {
            i = 2131754242;
        }
        String M0 = xo6.M0(i, null);
        vj6 vj6Var = this.d;
        vj6Var.setText(M0);
        vj6Var.setVisibility(z ? 8 : 0);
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
        float e = this.r.e(this.n);
        if (e > 0.0f) {
            if (this.c == null) {
                this.c = new rva(this);
            }
            canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
            this.c.a(canvas, e);
            canvas.translate((-getWidth()) / 2.0f, (-getHeight()) / 2.0f);
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    public final void e(int i, boolean z, boolean z2) {
        jp jpVar = this.e;
        if (i > 0) {
            this.M = z ? l8c.P8 : l8c.O8;
            jpVar.t(xo6.E(i, ','), z2, true);
        } else {
            this.M = l8c.P8;
            jpVar.t("", z2, true);
        }
        if (z2 && this.N < i) {
            ValueAnimator valueAnimator = this.O;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.O = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.O = ofFloat;
            ofFloat.addUpdateListener(new bmc(this, (byte) 0));
            this.O.addListener(new qib(this, (byte) 18));
            y50.p(2.0f, this.O);
            this.O.setDuration(200L);
            this.O.start();
        }
        this.N = i;
        this.f.invalidate();
        if (getMeasuringWidth() != getMeasuredWidth()) {
            requestLayout();
        }
    }

    public final void f() {
        setLayout(false);
        this.x = -1L;
        this.h.setVisibility(8);
        vj6 vj6Var = this.d;
        vj6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x");
        go6 go6Var = new go6(cn.M(42.0f), vj6Var);
        go6Var.e = 0.95f;
        spannableStringBuilder.setSpan(go6Var, 0, 1, 33);
        vj6Var.setText(spannableStringBuilder);
        setSelected(false);
        h();
        e(0, true, false);
        if (this.s) {
            this.s = false;
        }
    }

    public final void g(long j, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        setLayout(true);
        long n = km3.n(tL_forumTopic.from_id);
        boolean z2 = this.x == n;
        this.x = n;
        this.h.setVisibility(8);
        vj6 vj6Var = this.d;
        vj6Var.setVisibility(0);
        af0 af0Var = this.I;
        int i = this.a;
        if (af0Var == null) {
            af0 af0Var2 = new af0(18.0f, i, vj6Var);
            this.I = af0Var2;
            af0Var2.w = false;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TLObject e2 = pq7.v1(i).e2(n);
        if (e2 != null) {
            spannableStringBuilder.append((CharSequence) "x  ");
            af0 af0Var3 = this.I;
            le0 le0Var = af0Var3.c;
            le0Var.o(e2);
            af0Var3.b.T(e2, le0Var, null);
            spannableStringBuilder.setSpan(this.I, 0, 1, 33);
        }
        spannableStringBuilder.append((CharSequence) km3.k(hwc.w0, n));
        vj6Var.setText(TextUtils.ellipsize(spannableStringBuilder, vj6Var.getPaint(), cn.M(150.0f), TextUtils.TruncateAt.END));
        setSelected(z);
        e(tL_forumTopic.unread_count, pq7.v1(i).s2(j, n, null), z2);
        if (this.s) {
            this.s = false;
        }
    }

    public long getTopicId() {
        return this.x;
    }

    public final void h() {
        int textColor = getTextColor();
        vj6 vj6Var = this.d;
        vj6Var.setTextColor(textColor);
        vj6Var.setEmojiColor(textColor);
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
        int M = cn.M(11.0f);
        int i7 = i6 / 2;
        vj6 vj6Var = this.d;
        vj6Var.layout(M, i7 - (vj6Var.getMeasuredHeight() / 2), vj6Var.getMeasuredWidth() + cn.M(11.0f), (vj6Var.getMeasuredHeight() / 2) + i7);
        float f = this.e.d;
        dd ddVar = this.f;
        if (f > 0.0f) {
            ddVar.layout(((i5 - cn.M(11.0f)) - this.P) - ddVar.getMeasuredWidth(), i7 - (ddVar.getMeasuredHeight() / 2), (i5 - cn.M(11.0f)) - this.P, (ddVar.getMeasuredHeight() / 2) + i7);
        } else {
            ddVar.layout(cn.M(4.66f) + vj6Var.getMeasuredWidth() + cn.M(11.0f), i7 - (ddVar.getMeasuredHeight() / 2), ddVar.getMeasuredWidth() + cn.M(4.66f) + vj6Var.getMeasuredWidth() + cn.M(11.0f), (ddVar.getMeasuredHeight() / 2) + i7);
        }
        if (this.w != 0 && ddVar.getLeft() != this.w) {
            ddVar.setTranslationX((-ddVar.getLeft()) + this.w);
            ddVar.animate().translationX(0.0f).setDuration(320L).setInterpolator(m93.h).start();
        }
        this.w = ddVar.getLeft();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.d.measure(i, i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(getMeasuringWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(36.0f), TLObject.FLAG_30));
    }

    public void setReorder(boolean z) {
        this.n = z;
        invalidate();
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        if (this.K == z) {
            return;
        }
        this.K = z;
        ValueAnimator valueAnimator = this.L;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, z ? 1.0f : 0.0f);
        this.L = ofFloat;
        ofFloat.addUpdateListener(new bmc(this, (byte) 1));
        this.L.addListener(new kua((byte) 9, this, z));
        this.L.setInterpolator(m93.h);
        this.L.setDuration(320L);
        this.L.start();
    }

    @Override // e8c
    public final void updateColors() {
        try {
            if (this.d != null && this.f != null) {
                h();
            }
            ImageView imageView = this.h;
            if (imageView == null || !(imageView.getDrawable() instanceof amc)) {
                return;
            }
            amc amcVar = (amc) imageView.getDrawable();
            amcVar.b.setColor(l8c.u0(l8c.xi, this.b));
            imageView.invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
