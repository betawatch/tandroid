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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class l6c extends FrameLayout implements xsb {
    public boolean E;
    public qc0 F;
    public float G;
    public boolean H;
    public ValueAnimator I;
    public int J;
    public int K;
    public ValueAnimator L;
    public int M;
    public final int a;
    public final atb b;
    public qha c;
    public final t96 d;
    public final gn e;
    public final un4 f;
    public final ImageView h;
    public boolean n;
    public final lm r;
    public boolean s;
    public int w;
    public long x;
    public boolean y;

    public l6c(int i, atb atbVar, Context context) {
        super(context);
        this.r = new lm(360L, this, q53.h);
        this.s = false;
        this.y = false;
        this.E = false;
        this.J = etb.U8;
        this.M = 0;
        this.a = i;
        this.b = atbVar;
        setClipChildren(false);
        setClipToPadding(false);
        t96 t96Var = new t96(context, atbVar);
        this.d = t96Var;
        t96Var.setTextSize(1, 14.0f);
        t96Var.setTypeface(gl.o());
        addView(t96Var, vxe.d(-2, -2.0f, 19, 11.0f, 0.0f, 11.0f, 0.0f));
        g4f.a(t96Var);
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        addView(imageView, vxe.e(34, 34, 17));
        gn gnVar = new gn(false, false, false);
        this.e = gnVar;
        gnVar.w(gl.M(11.0f));
        gnVar.x(gl.o());
        gnVar.N = gl.q.x;
        gnVar.b = 17;
        un4 un4Var = new un4(this, context, atbVar);
        this.f = un4Var;
        addView(un4Var, vxe.d(-2, -2.0f, 21, 4.66f, 0.0f, 11.0f, 0.0f));
        g4f.a(un4Var);
        h();
    }

    private int getMeasuringWidth() {
        float M = gl.M(16.66f);
        gn gnVar = this.e;
        return gl.M(11.0f) + this.d.getMeasuredWidth() + gl.M(11.0f) + (gnVar.d > 0.0f ? gl.M(4.66f) + ((int) Math.max(M, gnVar.d + gl.M(10.0f))) : 0) + this.M;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTextColor() {
        int i = etb.z6;
        atb atbVar = this.b;
        return yn2.f(this.y ? 1.0f : this.G, etb.v0(i, atbVar), etb.v0(etb.Fi, atbVar));
    }

    private void setLayout(boolean z) {
        if (this.E == z) {
            return;
        }
        this.E = z;
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.z6));
        hashSet.add(Integer.valueOf(etb.Fi));
    }

    public final void b(long j, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        setLayout(false);
        long j2 = this.x;
        long j3 = tL_forumTopic.id;
        boolean z2 = j2 == j3;
        this.x = j3;
        this.h.setVisibility(8);
        t96 t96Var = this.d;
        t96Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (tL_forumTopic.id == 1) {
            spannableStringBuilder.append((CharSequence) "#");
            spannableStringBuilder.append((CharSequence) (tL_forumTopic.hidden ? "\u200b" : " "));
            zn2 zn2Var = new zn2(R.drawable.msg_filled_general, 0);
            zn2Var.I = 0.66f;
            zn2Var.J = 0.66f;
            spannableStringBuilder.setSpan(zn2Var, 0, 1, 18);
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            spannableStringBuilder.append((CharSequence) "x ");
            spannableStringBuilder.setSpan(new gm(tL_forumTopic.icon_emoji_id, t96Var.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        if (!tL_forumTopic.hidden) {
            spannableStringBuilder.append((CharSequence) tL_forumTopic.title);
        }
        t96Var.setText(spannableStringBuilder);
        setSelected(z);
        h();
        e(tL_forumTopic.unread_count, fg7.s1(this.a).p2(j, this.x, null), z2);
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
        t96 t96Var = this.d;
        t96Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("e\u200b");
        spannableStringBuilder.setSpan(new zn2(R.drawable.menu_topic_add, 0), 0, 1, 33);
        t96Var.setText(spannableStringBuilder);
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
            i6c i6cVar = new i6c(getContext());
            i6cVar.b.setColor(etb.v0(etb.Fi, this.b));
            imageView.setImageDrawable(i6cVar);
            i = 2131753049;
        } else {
            i = 2131754274;
        }
        String M0 = ue6.M0(i, null);
        t96 t96Var = this.d;
        t96Var.setText(M0);
        t96Var.setVisibility(z ? 8 : 0);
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
                this.c = new qha(this);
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
        gn gnVar = this.e;
        if (i > 0) {
            this.J = z ? etb.V8 : etb.U8;
            gnVar.t(ue6.E(i, ','), z2, true);
        } else {
            this.J = etb.V8;
            gnVar.t("", z2, true);
        }
        if (z2 && this.K < i) {
            ValueAnimator valueAnimator = this.L;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.L = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.L = ofFloat;
            ofFloat.addUpdateListener(new j6c(this, (byte) 0));
            this.L.addListener(new reb(this, (byte) 8));
            m00.o(2.0f, this.L);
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
        t96 t96Var = this.d;
        t96Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x");
        de6 de6Var = new de6(gl.M(42.0f), t96Var);
        de6Var.e = 0.95f;
        spannableStringBuilder.setSpan(de6Var, 0, 1, 33);
        t96Var.setText(spannableStringBuilder);
        setSelected(false);
        h();
        e(0, true, false);
        if (this.s) {
            this.s = false;
        }
    }

    public final void g(long j, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        setLayout(true);
        long n = bh3.n(tL_forumTopic.from_id);
        boolean z2 = this.x == n;
        this.x = n;
        this.h.setVisibility(8);
        t96 t96Var = this.d;
        t96Var.setVisibility(0);
        qc0 qc0Var = this.F;
        int i = this.a;
        if (qc0Var == null) {
            qc0 qc0Var2 = new qc0(18.0f, i, t96Var);
            this.F = qc0Var2;
            qc0Var2.w = false;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TLObject b2 = fg7.s1(i).b2(n);
        if (b2 != null) {
            spannableStringBuilder.append((CharSequence) "x  ");
            qc0 qc0Var3 = this.F;
            bc0 bc0Var = qc0Var3.c;
            bc0Var.o(b2);
            qc0Var3.b.U(b2, bc0Var, null);
            spannableStringBuilder.setSpan(this.F, 0, 1, 33);
        }
        spannableStringBuilder.append((CharSequence) bh3.k(dgc.t0, n));
        t96Var.setText(TextUtils.ellipsize(spannableStringBuilder, t96Var.getPaint(), gl.M(150.0f), TextUtils.TruncateAt.END));
        setSelected(z);
        e(tL_forumTopic.unread_count, fg7.s1(i).p2(j, n, null), z2);
        if (this.s) {
            this.s = false;
        }
    }

    public long getTopicId() {
        return this.x;
    }

    public final void h() {
        int textColor = getTextColor();
        t96 t96Var = this.d;
        t96Var.setTextColor(textColor);
        t96Var.setEmojiColor(textColor);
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
        int M = gl.M(11.0f);
        int i7 = i6 / 2;
        t96 t96Var = this.d;
        t96Var.layout(M, i7 - (t96Var.getMeasuredHeight() / 2), t96Var.getMeasuredWidth() + gl.M(11.0f), (t96Var.getMeasuredHeight() / 2) + i7);
        float f = this.e.d;
        un4 un4Var = this.f;
        if (f > 0.0f) {
            un4Var.layout(((i5 - gl.M(11.0f)) - this.M) - un4Var.getMeasuredWidth(), i7 - (un4Var.getMeasuredHeight() / 2), (i5 - gl.M(11.0f)) - this.M, (un4Var.getMeasuredHeight() / 2) + i7);
        } else {
            un4Var.layout(gl.M(4.66f) + t96Var.getMeasuredWidth() + gl.M(11.0f), i7 - (un4Var.getMeasuredHeight() / 2), un4Var.getMeasuredWidth() + gl.M(4.66f) + t96Var.getMeasuredWidth() + gl.M(11.0f), (un4Var.getMeasuredHeight() / 2) + i7);
        }
        if (this.w != 0 && un4Var.getLeft() != this.w) {
            un4Var.setTranslationX((-un4Var.getLeft()) + this.w);
            un4Var.animate().translationX(0.0f).setDuration(320L).setInterpolator(q53.h).start();
        }
        this.w = un4Var.getLeft();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.d.measure(i, i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(getMeasuringWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(36.0f), TLObject.FLAG_30));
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
        ofFloat.addUpdateListener(new j6c(this, (byte) 1));
        this.I.addListener(new d6a((byte) 10, this, z));
        this.I.setInterpolator(q53.h);
        this.I.setDuration(320L);
        this.I.start();
    }

    @Override // xsb
    public final void updateColors() {
        try {
            if (this.d != null && this.f != null) {
                h();
            }
            ImageView imageView = this.h;
            if (imageView == null || !(imageView.getDrawable() instanceof i6c)) {
                return;
            }
            i6c i6cVar = (i6c) imageView.getDrawable();
            i6cVar.b.setColor(etb.v0(etb.Fi, this.b));
            imageView.invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
