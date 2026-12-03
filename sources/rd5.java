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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class rd5 extends ViewGroup implements sk2, as7, ta4 {
    public static final Rect M = new Rect();
    public final sc5 E;
    public RenderNode F;
    public float G;
    public View H;
    public GroupCallMessage I;
    public od5 J;
    public final z31 K;
    public final RectF L;
    public final dn0 a;
    public final dn0 b;
    public final tk2 c;
    public final ImageReceiver d;
    public final Paint e;
    public final Paint f;
    public final hf1 h;
    public final ImageReceiver n;
    public em r;
    public ga9 s;
    public final lva w;
    public pd5 x;
    public boolean y;

    public rd5(Context context) {
        super(context);
        k63 k63Var = k63.h;
        this.a = new dn0(0, this, k63Var, 320L, false);
        this.b = new dn0(1, this, k63Var, 320L, false);
        this.c = new tk2(this);
        Paint paint = new Paint(1);
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.f = paint2;
        hf1 hf1Var = new hf1();
        this.h = hf1Var;
        this.E = new sc5(this, (byte) 2);
        this.K = new z31(this, (byte) 5);
        this.L = new RectF();
        lva lvaVar = new lva(context);
        this.w = lvaVar;
        lvaVar.setDisablePaddingsOffset(true);
        lvaVar.setTextSize(14.0f);
        lvaVar.setTextColor(-1);
        lvaVar.setLinkTextColor(-11683585);
        lvaVar.setHintTextColor(-1);
        addView(lvaVar);
        paint.setColor(-13946053);
        paint2.setColor(-65536);
        paint2.setAlpha(0);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        imageReceiver.q0(pl.M(11.0f));
        hf1Var.c.setStrokeWidth(pl.M(1.0f));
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

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        this.f.setAlpha(Math.round(this.b.e * 100.0f));
        int round = Math.round(this.a.e * 220.0f);
        hf1 hf1Var = this.h;
        hf1Var.a.setAlpha(round);
        hf1Var.c.setAlpha(round);
        invalidate();
    }

    @Override // sk2
    public final void I(float f, float f2) {
        od5 od5Var;
        GroupCallMessage groupCallMessage;
        if (a(f, f2) != 1 || (od5Var = this.J) == null || (groupCallMessage = this.I) == null) {
            return;
        }
        ((ib5) od5Var).a(groupCallMessage);
    }

    @Override // sk2
    public final boolean V0(float f, float f2) {
        return a(f, f2) == 1;
    }

    @Override // sk2
    public final boolean W0(View view, float f, float f2) {
        return false;
    }

    @Override // sk2
    public final boolean Y1() {
        return false;
    }

    public final int a(float f, float f2) {
        pd5 pd5Var = this.x;
        if (pd5Var == null) {
            return -1;
        }
        RectF rectF = pd5Var.e;
        RectF rectF2 = this.L;
        rectF2.set(rectF);
        rectF2.inset(-pl.M(5.0f), -pl.M(5.0f));
        if (rectF2.contains(f, f2)) {
            return 1;
        }
        return this.x.c.contains(f, f2) ? 0 : -1;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.l4) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        pd5 pd5Var = this.x;
        if (pd5Var != null) {
            canvas.drawPath(pd5Var.d, this.e);
            if (Build.VERSION.SDK_INT >= 29 && this.F != null && canvas.isHardwareAccelerated()) {
                View view = this;
                float f = 0.0f;
                while (view != this.H) {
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
                float f2 = this.G;
                canvas.scale(f2, f2);
                canvas.drawRenderNode(this.F);
                canvas.restore();
            }
            Paint paint = this.f;
            if (paint.getAlpha() > 0) {
                canvas.drawPath(this.x.d, paint);
            }
            if (this.a.e > 0.0f) {
                RectF rectF = this.x.c;
                RectF rectF2 = this.L;
                rectF2.set(rectF);
                rectF2.inset(pl.M(1.0f), pl.M(1.0f));
                this.h.a(pl.M(14.0f), canvas, rectF2, null);
                invalidate();
            }
            super.dispatchDraw(canvas);
            this.d.h(canvas, null);
            this.n.h(canvas, null);
            em emVar = this.r;
            if (emVar != null) {
                emVar.draw(canvas);
            }
        }
    }

    @Override // sk2
    public final boolean e0() {
        return true;
    }

    @Override // sk2
    public long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    public GroupCallMessage getMessage() {
        return this.I;
    }

    public float getReactionCenterX() {
        pd5 pd5Var = this.x;
        if (pd5Var != null) {
            return pd5Var.f.centerX();
        }
        return 0.0f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.I();
        this.n.I();
        em emVar = this.r;
        if (emVar != null) {
            emVar.b(this);
        }
        es7.e().b(this, es7.l4);
        GroupCallMessage groupCallMessage = this.I;
        if (groupCallMessage != null) {
            groupCallMessage.subscribeToStateUpdates(this.E);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.K();
        this.n.K();
        em emVar = this.r;
        if (emVar != null) {
            emVar.o(this);
        }
        es7.e().n(this, es7.l4);
        GroupCallMessage groupCallMessage = this.I;
        if (groupCallMessage != null) {
            groupCallMessage.unsubscribeFromStateUpdates(this.E);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        pd5 pd5Var = this.x;
        if (pd5Var == null) {
            return;
        }
        int round = Math.round(pd5Var.g.x);
        int round2 = Math.round(this.x.g.y);
        lva lvaVar = this.w;
        lvaVar.layout(round, round2, lvaVar.getMeasuredWidth() + round, lvaVar.getMeasuredHeight() + round2);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        pd5 pd5Var = this.x;
        if (pd5Var == null || this.y || pd5Var.a != size) {
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            ga9 ga9Var = this.s;
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(((size - paddingLeft) - paddingRight) - pl.M(44.0f), TLObject.FLAG_31);
            lva lvaVar = this.w;
            lvaVar.measure(makeMeasureSpec, 0);
            float measuredWidth = lvaVar.getMeasuredWidth();
            int M2 = ga9Var == null ? pl.M(44.0f) + ((int) Math.ceil(measuredWidth)) : ((int) Math.ceil(measuredWidth)) + pl.M(70.0f);
            int e = x07.e(8.0f, lvaVar.getMeasuredHeight(), pl.M(28.0f));
            pd5 pd5Var2 = new pd5();
            pd5Var2.a = size;
            pd5Var2.b = e;
            RectF rectF = pd5Var2.c;
            rectF.set(0.0f, 0.0f, M2, e);
            rectF.offset((size - M2) / 2.0f, 0.0f);
            pd5Var2.d.addRoundRect(rectF, pl.M(14.0f), pl.M(14.0f), Path.Direction.CW);
            boolean z = lvaVar.getLayout().getParagraphDirection(0) == -1;
            float M3 = pl.M(22.0f);
            float M4 = pl.M(22.0f);
            RectF rectF2 = pd5Var2.e;
            rectF2.set(0.0f, 0.0f, M3, M4);
            if (z) {
                rectF2.offset(rectF.right, rectF.top);
                rectF2.offset((-pl.M(4.0f)) - rectF2.width(), pl.M(3.0f));
            } else {
                rectF2.offset(rectF.left, rectF.top);
                rectF2.offset(pl.M(4.0f), pl.M(3.0f));
            }
            float M5 = pl.M(28.0f);
            float M6 = pl.M(28.0f);
            RectF rectF3 = pd5Var2.f;
            rectF3.set(0.0f, 0.0f, M5, M6);
            if (z) {
                rectF3.offset(rectF.left + pl.M(5.0f), 0.0f);
            } else {
                rectF3.offset(rectF.right - pl.M(33.0f), 0.0f);
            }
            rectF3.inset(pl.M(1.0f), pl.M(1.0f));
            float M7 = (rectF.top + pl.M(19.0f)) - lvaVar.getLayout().getLineBaseline(0);
            PointF pointF = pd5Var2.g;
            pointF.set(0.0f, M7);
            if (z) {
                pointF.offset((rectF.right - pl.M(32.0f)) - measuredWidth, 0.0f);
            } else {
                pointF.offset(rectF.left + pl.M(32.0f), 0.0f);
            }
            this.x = pd5Var2;
            this.d.k0(rectF2);
            this.n.k0(this.x.f);
            if (this.r != null) {
                RectF rectF4 = this.x.f;
                Rect rect = M;
                rectF4.round(rect);
                this.r.setBounds(rect);
            }
        }
        setMeasuredDimension(size, this.x.b);
        this.h.f = Math.round(this.x.c.width() + pl.M(48.0f));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.c.a(this, motionEvent);
    }

    public void set(GroupCallMessage groupCallMessage) {
        GroupCallMessage groupCallMessage2;
        GroupCallMessage groupCallMessage3;
        boolean isAttachedToWindow = isAttachedToWindow();
        sc5 sc5Var = this.E;
        if (isAttachedToWindow && (groupCallMessage3 = this.I) != null) {
            groupCallMessage3.unsubscribeFromStateUpdates(sc5Var);
        }
        this.I = groupCallMessage;
        if (isAttachedToWindow() && (groupCallMessage2 = this.I) != null) {
            groupCallMessage2.subscribeToStateUpdates(sc5Var);
        }
        GroupCallMessage groupCallMessage4 = this.I;
        if (groupCallMessage4 != null) {
            this.a.a(groupCallMessage4.isSendDelayed(), false);
            this.b.a(this.I.isSendError(), false);
        }
        TLObject b2 = ah7.s1(ygc.t0).b2(groupCallMessage.fromId);
        String l = vh3.l(b2);
        pc0 pc0Var = new pc0((stb) null);
        pc0Var.o(b2);
        this.d.U(b2, pc0Var, null);
        ImageReceiver imageReceiver = this.n;
        imageReceiver.d0(null, null, null, null, null, 0);
        if (this.r != null && isAttachedToWindow()) {
            this.r.o(this);
        }
        this.r = null;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l);
        spannableStringBuilder.setSpan(new zdc(pl.o()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(this.K, 0, spannableStringBuilder.length(), 33);
        ga9 ga9Var = groupCallMessage.visibleReaction;
        lva lvaVar = this.w;
        if (ga9Var == null) {
            CharSequence j0 = u87.j0(groupCallMessage.message, false, true, lvaVar.getPaint());
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            boolean b = b(spannableStringBuilder);
            boolean b3 = b(j0);
            if (b != b3) {
                spannableStringBuilder2.append(b3 ? (char) 8295 : (char) 8294);
                spannableStringBuilder2.append((CharSequence) spannableStringBuilder);
                spannableStringBuilder2.append((char) 8297);
            } else {
                spannableStringBuilder2.append((CharSequence) spannableStringBuilder);
            }
            spannableStringBuilder2.append((CharSequence) "  ");
            spannableStringBuilder2.append(j0);
            spannableStringBuilder = spannableStringBuilder2;
        } else if (ga9Var.f != null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) iw6.d0(groupCallMessage.currentAccount).r.get(groupCallMessage.visibleReaction.f);
            if (tL_availableReaction != null) {
                imageReceiver.d0(er5.b(tL_availableReaction.select_animation), "28_28", null, null, null, 0);
            }
        } else if (ga9Var.g != 0) {
            em emVar = new em(0, groupCallMessage.currentAccount, groupCallMessage.visibleReaction.g);
            this.r = emVar;
            emVar.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            if (isAttachedToWindow()) {
                this.r.b(this);
            }
        }
        this.s = groupCallMessage.visibleReaction;
        this.y = true;
        lvaVar.setText(spannableStringBuilder);
        requestLayout();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.e.setColor(i);
    }

    public void setDelegate(od5 od5Var) {
        this.J = od5Var;
    }

    @Override // sk2
    public final void p0() {
    }

    @Override // sk2
    public final void x0() {
    }

    @Override // ta4
    public final void G(float f, int i) {
    }

    @Override // sk2
    public final void m(float f, float f2) {
    }

    @Override // sk2
    public final void D1(View view, float f, float f2) {
    }

    @Override // sk2
    public final void i(View view, float f, float f2) {
    }

    @Override // sk2
    public final void s(View view, float f, float f2) {
    }
}
