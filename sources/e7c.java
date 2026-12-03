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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class e7c extends FrameLayout implements ptb {
    public boolean E;
    public ed0 F;
    public float G;
    public boolean H;
    public ValueAnimator I;
    public int J;
    public int K;
    public ValueAnimator L;
    public int M;
    public final int a;
    public final stb b;
    public gia c;
    public final oa6 d;
    public final un e;
    public final po4 f;
    public final ImageView h;
    public boolean n;
    public final um r;
    public boolean s;
    public int w;
    public long x;
    public boolean y;

    public e7c(int i, stb stbVar, Context context) {
        super(context);
        this.r = new um(360L, this, k63.h);
        this.s = false;
        this.y = false;
        this.E = false;
        this.J = wtb.U8;
        this.M = 0;
        this.a = i;
        this.b = stbVar;
        setClipChildren(false);
        setClipToPadding(false);
        oa6 oa6Var = new oa6(context, stbVar);
        this.d = oa6Var;
        oa6Var.setTextSize(1, 14.0f);
        oa6Var.setTypeface(pl.o());
        addView(oa6Var, sye.d(-2, -2.0f, 19, 11.0f, 0.0f, 11.0f, 0.0f));
        d5f.a(oa6Var);
        ImageView imageView = new ImageView(context);
        this.h = imageView;
        addView(imageView, sye.e(34, 34, 17));
        un unVar = new un(false, false, false);
        this.e = unVar;
        unVar.w(pl.M(11.0f));
        unVar.x(pl.o());
        unVar.N = pl.q.x;
        unVar.b = 17;
        po4 po4Var = new po4(this, context, stbVar);
        this.f = po4Var;
        addView(po4Var, sye.d(-2, -2.0f, 21, 4.66f, 0.0f, 11.0f, 0.0f));
        d5f.a(po4Var);
        h();
    }

    private int getMeasuringWidth() {
        float M = pl.M(16.66f);
        un unVar = this.e;
        return pl.M(11.0f) + this.d.getMeasuredWidth() + pl.M(11.0f) + (unVar.d > 0.0f ? pl.M(4.66f) + ((int) Math.max(M, unVar.d + pl.M(10.0f))) : 0) + this.M;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTextColor() {
        int i = wtb.z6;
        stb stbVar = this.b;
        return mo2.f(this.y ? 1.0f : this.G, wtb.v0(i, stbVar), wtb.v0(wtb.Fi, stbVar));
    }

    private void setLayout(boolean z) {
        if (this.E == z) {
            return;
        }
        this.E = z;
    }

    @Override // ptb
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
        oa6 oa6Var = this.d;
        oa6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (tL_forumTopic.id == 1) {
            spannableStringBuilder.append((CharSequence) "#");
            spannableStringBuilder.append((CharSequence) (tL_forumTopic.hidden ? "\u200b" : " "));
            no2 no2Var = new no2(R.drawable.msg_filled_general, 0);
            no2Var.I = 0.66f;
            no2Var.J = 0.66f;
            spannableStringBuilder.setSpan(no2Var, 0, 1, 18);
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            spannableStringBuilder.append((CharSequence) "x ");
            spannableStringBuilder.setSpan(new pm(tL_forumTopic.icon_emoji_id, oa6Var.getPaint().getFontMetricsInt()), 0, 1, 33);
        }
        if (!tL_forumTopic.hidden) {
            spannableStringBuilder.append((CharSequence) tL_forumTopic.title);
        }
        oa6Var.setText(spannableStringBuilder);
        setSelected(z);
        h();
        e(tL_forumTopic.unread_count, ah7.s1(this.a).p2(j, this.x, null), z2);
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
        oa6 oa6Var = this.d;
        oa6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("e\u200b");
        spannableStringBuilder.setSpan(new no2(R.drawable.menu_topic_add, 0), 0, 1, 33);
        oa6Var.setText(spannableStringBuilder);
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
            b7c b7cVar = new b7c(getContext());
            b7cVar.b.setColor(wtb.v0(wtb.Fi, this.b));
            imageView.setImageDrawable(b7cVar);
            i = 2131753049;
        } else {
            i = 2131754274;
        }
        String M0 = qf6.M0(i, null);
        oa6 oa6Var = this.d;
        oa6Var.setText(M0);
        oa6Var.setVisibility(z ? 8 : 0);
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
                this.c = new gia(this);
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
        un unVar = this.e;
        if (i > 0) {
            this.J = z ? wtb.V8 : wtb.U8;
            unVar.t(qf6.E(i, ','), z2, true);
        } else {
            this.J = wtb.V8;
            unVar.t("", z2, true);
        }
        if (z2 && this.K < i) {
            ValueAnimator valueAnimator = this.L;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.L = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.L = ofFloat;
            ofFloat.addUpdateListener(new c7c(this, (byte) 0));
            this.L.addListener(new kfb(this, (byte) 8));
            a10.o(2.0f, this.L);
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
        oa6 oa6Var = this.d;
        oa6Var.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x");
        ze6 ze6Var = new ze6(pl.M(42.0f), oa6Var);
        ze6Var.e = 0.95f;
        spannableStringBuilder.setSpan(ze6Var, 0, 1, 33);
        oa6Var.setText(spannableStringBuilder);
        setSelected(false);
        h();
        e(0, true, false);
        if (this.s) {
            this.s = false;
        }
    }

    public final void g(long j, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        setLayout(true);
        long n = vh3.n(tL_forumTopic.from_id);
        boolean z2 = this.x == n;
        this.x = n;
        this.h.setVisibility(8);
        oa6 oa6Var = this.d;
        oa6Var.setVisibility(0);
        ed0 ed0Var = this.F;
        int i = this.a;
        if (ed0Var == null) {
            ed0 ed0Var2 = new ed0(18.0f, i, oa6Var);
            this.F = ed0Var2;
            ed0Var2.w = false;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TLObject b2 = ah7.s1(i).b2(n);
        if (b2 != null) {
            spannableStringBuilder.append((CharSequence) "x  ");
            ed0 ed0Var3 = this.F;
            pc0 pc0Var = ed0Var3.c;
            pc0Var.o(b2);
            ed0Var3.b.U(b2, pc0Var, null);
            spannableStringBuilder.setSpan(this.F, 0, 1, 33);
        }
        spannableStringBuilder.append((CharSequence) vh3.k(ygc.t0, n));
        oa6Var.setText(TextUtils.ellipsize(spannableStringBuilder, oa6Var.getPaint(), pl.M(150.0f), TextUtils.TruncateAt.END));
        setSelected(z);
        e(tL_forumTopic.unread_count, ah7.s1(i).p2(j, n, null), z2);
        if (this.s) {
            this.s = false;
        }
    }

    public long getTopicId() {
        return this.x;
    }

    public final void h() {
        int textColor = getTextColor();
        oa6 oa6Var = this.d;
        oa6Var.setTextColor(textColor);
        oa6Var.setEmojiColor(textColor);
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
        int M = pl.M(11.0f);
        int i7 = i6 / 2;
        oa6 oa6Var = this.d;
        oa6Var.layout(M, i7 - (oa6Var.getMeasuredHeight() / 2), oa6Var.getMeasuredWidth() + pl.M(11.0f), (oa6Var.getMeasuredHeight() / 2) + i7);
        float f = this.e.d;
        po4 po4Var = this.f;
        if (f > 0.0f) {
            po4Var.layout(((i5 - pl.M(11.0f)) - this.M) - po4Var.getMeasuredWidth(), i7 - (po4Var.getMeasuredHeight() / 2), (i5 - pl.M(11.0f)) - this.M, (po4Var.getMeasuredHeight() / 2) + i7);
        } else {
            po4Var.layout(pl.M(4.66f) + oa6Var.getMeasuredWidth() + pl.M(11.0f), i7 - (po4Var.getMeasuredHeight() / 2), po4Var.getMeasuredWidth() + pl.M(4.66f) + oa6Var.getMeasuredWidth() + pl.M(11.0f), (po4Var.getMeasuredHeight() / 2) + i7);
        }
        if (this.w != 0 && po4Var.getLeft() != this.w) {
            po4Var.setTranslationX((-po4Var.getLeft()) + this.w);
            po4Var.animate().translationX(0.0f).setDuration(320L).setInterpolator(k63.h).start();
        }
        this.w = po4Var.getLeft();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.d.measure(i, i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(getMeasuringWidth(), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(36.0f), TLObject.FLAG_30));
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
        ofFloat.addUpdateListener(new c7c(this, (byte) 1));
        this.I.addListener(new t6a((byte) 10, this, z));
        this.I.setInterpolator(k63.h);
        this.I.setDuration(320L);
        this.I.start();
    }

    @Override // ptb
    public final void updateColors() {
        try {
            if (this.d != null && this.f != null) {
                h();
            }
            ImageView imageView = this.h;
            if (imageView == null || !(imageView.getDrawable() instanceof b7c)) {
                return;
            }
            b7c b7cVar = (b7c) imageView.getDrawable();
            b7cVar.b.setColor(wtb.v0(wtb.Fi, this.b));
            imageView.invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
