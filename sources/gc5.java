// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gc5 extends ViewGroup implements ni2, fq7, s84 {
    public static final Rect P = new Rect();
    public final c55 H;
    public RenderNode I;
    public float J;
    public View K;
    public GroupCallMessage L;
    public dc5 M;
    public final a41 N;
    public final RectF O;
    public final wn0 a;
    public final wn0 b;
    public final oi2 c;
    public final ImageReceiver d;
    public final Paint e;
    public final Paint f;
    public final af1 h;
    public final ImageReceiver n;
    public en r;
    public a69 s;
    public final coa w;
    public ec5 x;
    public boolean y;

    public gc5(Context context) {
        super(context);
        q33 q33Var = q33.h;
        this.a = new wn0(0, this, q33Var, 320L, false);
        this.b = new wn0(1, this, q33Var, 320L, false);
        this.c = new oi2(this);
        Paint paint = new Paint(1);
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.f = paint2;
        af1 af1Var = new af1();
        this.h = af1Var;
        this.H = new c55(this, (byte) 10);
        this.N = new a41(this, (byte) 6);
        this.O = new RectF();
        coa coaVar = new coa(context);
        this.w = coaVar;
        coaVar.setDisablePaddingsOffset(true);
        coaVar.setTextSize(14.0f);
        coaVar.setTextColor(-1);
        coaVar.setLinkTextColor(-11683585);
        coaVar.setHintTextColor(-1);
        addView(coaVar);
        paint.setColor(-13946053);
        paint2.setColor(-65536);
        paint2.setAlpha(0);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        imageReceiver.o0(pm.M(11.0f));
        af1Var.c.setStrokeWidth(pm.M(1.0f));
        this.n = new ImageReceiver(this);
        setWillNotDraw(false);
    }

    public static boolean b(CharSequence charSequence) {
        int length = charSequence.length();
        int i = 0;
        while (i < length) {
            int codePointAt = Character.codePointAt(charSequence, i);
            i += Character.charCount(codePointAt);
            byte directionality = Character.getDirectionality(codePointAt);
            if (directionality == 0) {
                break;
            }
            if (directionality == 1 || directionality == 2) {
                return true;
            }
        }
        return false;
    }

    @Override // ni2
    public final boolean D1(float f, float f2) {
        return a(f, f2) == 1;
    }

    @Override // ni2
    public final boolean I1(View view, float f, float f2) {
        return false;
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        this.f.setAlpha(Math.round(this.b.e * 100.0f));
        int round = Math.round(this.a.e * 220.0f);
        af1 af1Var = this.h;
        af1Var.a.setAlpha(round);
        af1Var.c.setAlpha(round);
        invalidate();
    }

    @Override // ni2
    public final boolean N2() {
        return false;
    }

    public final int a(float f, float f2) {
        ec5 ec5Var = this.x;
        if (ec5Var == null) {
            return -1;
        }
        RectF rectF = ec5Var.e;
        RectF rectF2 = this.O;
        rectF2.set(rectF);
        rectF2.inset(-pm.M(5.0f), -pm.M(5.0f));
        if (rectF2.contains(f, f2)) {
            return 1;
        }
        return this.x.c.contains(f, f2) ? 0 : -1;
    }

    @Override // ni2
    public final void b0(float f, float f2) {
        dc5 dc5Var;
        GroupCallMessage groupCallMessage;
        if (a(f, f2) != 1 || (dc5Var = this.M) == null || (groupCallMessage = this.L) == null) {
            return;
        }
        ((o53) dc5Var).g0(groupCallMessage);
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.r4) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ec5 ec5Var = this.x;
        if (ec5Var != null) {
            canvas.drawPath(ec5Var.d, this.e);
            if (Build.VERSION.SDK_INT >= 29 && this.I != null && canvas.isHardwareAccelerated()) {
                View view = this;
                float f = 0.0f;
                while (view != this.K) {
                    f += view.getY();
                    Object parent = view.getParent();
                    if (!(parent instanceof View)) {
                        return;
                    } else {
                        view = (View) parent;
                    }
                }
                canvas.save();
                canvas.clipPath(this.x.d);
                canvas.translate(0.0f, -f);
                float f2 = this.J;
                canvas.scale(f2, f2);
                canvas.drawRenderNode(this.I);
                canvas.restore();
            }
            Paint paint = this.f;
            if (paint.getAlpha() > 0) {
                canvas.drawPath(this.x.d, paint);
            }
            if (this.a.e > 0.0f) {
                RectF rectF = this.x.c;
                RectF rectF2 = this.O;
                rectF2.set(rectF);
                rectF2.inset(pm.M(1.0f), pm.M(1.0f));
                this.h.a(pm.M(14.0f), canvas, rectF2, null);
                invalidate();
            }
            super.dispatchDraw(canvas);
            this.d.g(canvas);
            this.n.g(canvas);
            en enVar = this.r;
            if (enVar != null) {
                enVar.draw(canvas);
            }
        }
    }

    @Override // ni2
    public long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    public GroupCallMessage getMessage() {
        return this.L;
    }

    public float getReactionCenterX() {
        ec5 ec5Var = this.x;
        if (ec5Var != null) {
            return ec5Var.f.centerX();
        }
        return 0.0f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.H();
        this.n.H();
        en enVar = this.r;
        if (enVar != null) {
            enVar.b(this);
        }
        jq7.e().b(this, jq7.r4);
        GroupCallMessage groupCallMessage = this.L;
        if (groupCallMessage != null) {
            groupCallMessage.subscribeToStateUpdates(this.H);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.J();
        this.n.J();
        en enVar = this.r;
        if (enVar != null) {
            enVar.o(this);
        }
        jq7.e().n(this, jq7.r4);
        GroupCallMessage groupCallMessage = this.L;
        if (groupCallMessage != null) {
            groupCallMessage.unsubscribeFromStateUpdates(this.H);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ec5 ec5Var = this.x;
        if (ec5Var == null) {
            return;
        }
        int round = Math.round(ec5Var.g.x);
        int round2 = Math.round(this.x.g.y);
        coa coaVar = this.w;
        coaVar.layout(round, round2, coaVar.getMeasuredWidth() + round, coaVar.getMeasuredHeight() + round2);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        ec5 ec5Var = this.x;
        if (ec5Var == null || this.y || ec5Var.a != size) {
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            a69 a69Var = this.s;
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(((size - paddingLeft) - paddingRight) - pm.M(44.0f), TLObject.FLAG_31);
            coa coaVar = this.w;
            coaVar.measure(makeMeasureSpec, 0);
            float measuredWidth = coaVar.getMeasuredWidth();
            int M = a69Var == null ? pm.M(44.0f) + ((int) Math.ceil(measuredWidth)) : ((int) Math.ceil(measuredWidth)) + pm.M(70.0f);
            int g = tm6.g(8.0f, coaVar.getMeasuredHeight(), pm.M(28.0f));
            ec5 ec5Var2 = new ec5();
            ec5Var2.a = size;
            ec5Var2.b = g;
            RectF rectF = ec5Var2.c;
            rectF.set(0.0f, 0.0f, M, g);
            rectF.offset((size - M) / 2.0f, 0.0f);
            ec5Var2.d.addRoundRect(rectF, pm.M(14.0f), pm.M(14.0f), Path.Direction.CW);
            boolean z = coaVar.getLayout().getParagraphDirection(0) == -1;
            float M2 = pm.M(22.0f);
            float M3 = pm.M(22.0f);
            RectF rectF2 = ec5Var2.e;
            rectF2.set(0.0f, 0.0f, M2, M3);
            if (z) {
                rectF2.offset(rectF.right, rectF.top);
                rectF2.offset((-pm.M(4.0f)) - rectF2.width(), pm.M(3.0f));
            } else {
                rectF2.offset(rectF.left, rectF.top);
                rectF2.offset(pm.M(4.0f), pm.M(3.0f));
            }
            float M4 = pm.M(28.0f);
            float M5 = pm.M(28.0f);
            RectF rectF3 = ec5Var2.f;
            rectF3.set(0.0f, 0.0f, M4, M5);
            if (z) {
                rectF3.offset(rectF.left + pm.M(5.0f), 0.0f);
            } else {
                rectF3.offset(rectF.right - pm.M(33.0f), 0.0f);
            }
            rectF3.inset(pm.M(1.0f), pm.M(1.0f));
            float M6 = (rectF.top + pm.M(19.0f)) - coaVar.getLayout().getLineBaseline(0);
            PointF pointF = ec5Var2.g;
            pointF.set(0.0f, M6);
            if (z) {
                pointF.offset((rectF.right - pm.M(32.0f)) - measuredWidth, 0.0f);
            } else {
                pointF.offset(rectF.left + pm.M(32.0f), 0.0f);
            }
            this.x = ec5Var2;
            this.d.i0(rectF2);
            this.n.i0(this.x.f);
            if (this.r != null) {
                RectF rectF4 = this.x.f;
                Rect rect = P;
                rectF4.round(rect);
                this.r.setBounds(rect);
            }
        }
        setMeasuredDimension(size, this.x.b);
        this.h.f = Math.round(this.x.c.width() + pm.M(48.0f));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.c.a(this, motionEvent);
    }

    public void set(GroupCallMessage groupCallMessage) {
        GroupCallMessage groupCallMessage2;
        GroupCallMessage groupCallMessage3;
        boolean isAttachedToWindow = isAttachedToWindow();
        c55 c55Var = this.H;
        if (isAttachedToWindow && (groupCallMessage3 = this.L) != null) {
            groupCallMessage3.unsubscribeFromStateUpdates(c55Var);
        }
        this.L = groupCallMessage;
        if (isAttachedToWindow() && (groupCallMessage2 = this.L) != null) {
            groupCallMessage2.subscribeToStateUpdates(c55Var);
        }
        GroupCallMessage groupCallMessage4 = this.L;
        if (groupCallMessage4 != null) {
            this.a.a(groupCallMessage4.isSendDelayed(), false);
            this.b.a(this.L.isSendError(), false);
        }
        TLObject f2 = rd7.w1(yhf.w0).f2(groupCallMessage.fromId);
        String l = pth.l(f2);
        md0 md0Var = new md0((ave) null);
        md0Var.q(f2);
        this.d.S(f2, md0Var, null);
        ImageReceiver imageReceiver = this.n;
        imageReceiver.b0(null, null, null, null, null, 0);
        if (this.r != null && isAttachedToWindow()) {
            this.r.o(this);
        }
        this.r = null;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l);
        spannableStringBuilder.setSpan(new wef(pm.o()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(this.N, 0, spannableStringBuilder.length(), 33);
        a69 a69Var = groupCallMessage.visibleReaction;
        coa coaVar = this.w;
        if (a69Var == null) {
            CharSequence k0 = n57.k0(groupCallMessage.message, false, true, coaVar.getPaint());
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            boolean b = b(spannableStringBuilder);
            boolean b2 = b(k0);
            if (b != b2) {
                spannableStringBuilder2.append(b2 ? (char) 8295 : (char) 8294);
                spannableStringBuilder2.append((CharSequence) spannableStringBuilder);
                spannableStringBuilder2.append((char) 8297);
            } else {
                spannableStringBuilder2.append((CharSequence) spannableStringBuilder);
            }
            spannableStringBuilder2.append((CharSequence) "  ");
            spannableStringBuilder2.append(k0);
            spannableStringBuilder = spannableStringBuilder2;
        } else if (a69Var.f != null) {
            tfb tfbVar = (tfb) ut6.e0(groupCallMessage.currentAccount).r.get(groupCallMessage.visibleReaction.f);
            if (tfbVar != null) {
                imageReceiver.b0(vo5.b(tfbVar.select_animation), "28_28", null, null, null, 0);
            }
        } else if (a69Var.g != 0) {
            en enVar = new en(0, groupCallMessage.currentAccount, groupCallMessage.visibleReaction.g);
            this.r = enVar;
            enVar.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            if (isAttachedToWindow()) {
                this.r.b(this);
            }
        }
        this.s = groupCallMessage.visibleReaction;
        this.y = true;
        coaVar.setText(spannableStringBuilder);
        requestLayout();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.e.setColor(i);
    }

    public void setDelegate(dc5 dc5Var) {
        this.M = dc5Var;
    }

    @Override // ni2
    public final boolean y0() {
        return true;
    }

    @Override // ni2
    public final void P0() {
    }

    @Override // ni2
    public final void a1() {
    }

    @Override // s84
    public final void f0(float f, int i) {
    }

    @Override // ni2
    public final void w(float f, float f2) {
    }

    @Override // ni2
    public final void B(View view, float f, float f2) {
    }

    @Override // ni2
    public final void m(View view, float f, float f2) {
    }

    @Override // ni2
    public final void u2(View view, float f, float f2) {
    }
}
