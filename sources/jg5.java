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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class jg5 extends ViewGroup implements ml2, qv7, qb4 {
    public static final Rect M = new Rect();
    public final ra5 E;
    public RenderNode F;
    public float G;
    public View H;
    public GroupCallMessage I;
    public gg5 J;
    public final j41 K;
    public final RectF L;
    public final on0 a;
    public final on0 b;
    public final nl2 c;
    public final ImageReceiver d;
    public final Paint e;
    public final Paint f;
    public final tf1 h;
    public final ImageReceiver n;
    public qm r;
    public ae9 s;
    public final nza w;
    public hg5 x;
    public boolean y;

    public jg5(Context context) {
        super(context);
        f73 f73Var = f73.h;
        this.a = new on0(0, this, f73Var, 320L, false);
        this.b = new on0(1, this, f73Var, 320L, false);
        this.c = new nl2(this);
        Paint paint = new Paint(1);
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.f = paint2;
        tf1 tf1Var = new tf1();
        this.h = tf1Var;
        byte b = 6;
        this.E = new ra5(this, b);
        this.K = new j41(this, b);
        this.L = new RectF();
        nza nzaVar = new nza(context);
        this.w = nzaVar;
        nzaVar.setDisablePaddingsOffset(true);
        nzaVar.setTextSize(14.0f);
        nzaVar.setTextColor(-1);
        nzaVar.setLinkTextColor(-11683585);
        nzaVar.setHintTextColor(-1);
        addView(nzaVar);
        paint.setColor(-13946053);
        paint2.setColor(-65536);
        paint2.setAlpha(0);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        imageReceiver.q0(bm.M(11.0f));
        tf1Var.c.setStrokeWidth(bm.M(1.0f));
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

    @Override // ml2
    public final boolean K0(float f, float f2) {
        return a(f, f2) == 1;
    }

    @Override // ml2
    public final void M(float f, float f2) {
        gg5 gg5Var;
        GroupCallMessage groupCallMessage;
        if (a(f, f2) != 1 || (gg5Var = this.J) == null || (groupCallMessage = this.I) == null) {
            return;
        }
        ((be5) gg5Var).a(groupCallMessage);
    }

    @Override // ml2
    public final boolean T0(View view, float f, float f2) {
        return false;
    }

    public final int a(float f, float f2) {
        hg5 hg5Var = this.x;
        if (hg5Var == null) {
            return -1;
        }
        RectF rectF = hg5Var.e;
        RectF rectF2 = this.L;
        rectF2.set(rectF);
        rectF2.inset(-bm.M(5.0f), -bm.M(5.0f));
        if (rectF2.contains(f, f2)) {
            return 1;
        }
        return this.x.c.contains(f, f2) ? 0 : -1;
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.n4) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        hg5 hg5Var = this.x;
        if (hg5Var != null) {
            canvas.drawPath(hg5Var.d, this.e);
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
                rectF2.inset(bm.M(1.0f), bm.M(1.0f));
                this.h.a(bm.M(14.0f), canvas, rectF2, null);
                invalidate();
            }
            super.dispatchDraw(canvas);
            this.d.h(canvas, null);
            this.n.h(canvas, null);
            qm qmVar = this.r;
            if (qmVar != null) {
                qmVar.draw(canvas);
            }
        }
    }

    @Override // ml2
    public long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    public GroupCallMessage getMessage() {
        return this.I;
    }

    public float getReactionCenterX() {
        hg5 hg5Var = this.x;
        if (hg5Var != null) {
            return hg5Var.f.centerX();
        }
        return 0.0f;
    }

    @Override // ml2
    public final boolean i0() {
        return true;
    }

    @Override // ml2
    public final boolean m2() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.d.I();
        this.n.I();
        qm qmVar = this.r;
        if (qmVar != null) {
            qmVar.b(this);
        }
        uv7.e().b(this, uv7.n4);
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
        qm qmVar = this.r;
        if (qmVar != null) {
            qmVar.o(this);
        }
        uv7.e().n(this, uv7.n4);
        GroupCallMessage groupCallMessage = this.I;
        if (groupCallMessage != null) {
            groupCallMessage.unsubscribeFromStateUpdates(this.E);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        hg5 hg5Var = this.x;
        if (hg5Var == null) {
            return;
        }
        int round = Math.round(hg5Var.g.x);
        int round2 = Math.round(this.x.g.y);
        nza nzaVar = this.w;
        nzaVar.layout(round, round2, nzaVar.getMeasuredWidth() + round, nzaVar.getMeasuredHeight() + round2);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        hg5 hg5Var = this.x;
        if (hg5Var == null || this.y || hg5Var.a != size) {
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            ae9 ae9Var = this.s;
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(((size - paddingLeft) - paddingRight) - bm.M(44.0f), TLObject.FLAG_31);
            nza nzaVar = this.w;
            nzaVar.measure(makeMeasureSpec, 0);
            float measuredWidth = nzaVar.getMeasuredWidth();
            int M2 = ae9Var == null ? bm.M(44.0f) + ((int) Math.ceil(measuredWidth)) : ((int) Math.ceil(measuredWidth)) + bm.M(70.0f);
            int e = g37.e(8.0f, nzaVar.getMeasuredHeight(), bm.M(28.0f));
            hg5 hg5Var2 = new hg5();
            hg5Var2.a = size;
            hg5Var2.b = e;
            RectF rectF = hg5Var2.c;
            rectF.set(0.0f, 0.0f, M2, e);
            rectF.offset((size - M2) / 2.0f, 0.0f);
            hg5Var2.d.addRoundRect(rectF, bm.M(14.0f), bm.M(14.0f), Path.Direction.CW);
            boolean z = nzaVar.getLayout().getParagraphDirection(0) == -1;
            float M3 = bm.M(22.0f);
            float M4 = bm.M(22.0f);
            RectF rectF2 = hg5Var2.e;
            rectF2.set(0.0f, 0.0f, M3, M4);
            if (z) {
                rectF2.offset(rectF.right, rectF.top);
                rectF2.offset((-bm.M(4.0f)) - rectF2.width(), bm.M(3.0f));
            } else {
                rectF2.offset(rectF.left, rectF.top);
                rectF2.offset(bm.M(4.0f), bm.M(3.0f));
            }
            float M5 = bm.M(28.0f);
            float M6 = bm.M(28.0f);
            RectF rectF3 = hg5Var2.f;
            rectF3.set(0.0f, 0.0f, M5, M6);
            if (z) {
                rectF3.offset(rectF.left + bm.M(5.0f), 0.0f);
            } else {
                rectF3.offset(rectF.right - bm.M(33.0f), 0.0f);
            }
            rectF3.inset(bm.M(1.0f), bm.M(1.0f));
            float M7 = (rectF.top + bm.M(19.0f)) - nzaVar.getLayout().getLineBaseline(0);
            PointF pointF = hg5Var2.g;
            pointF.set(0.0f, M7);
            if (z) {
                pointF.offset((rectF.right - bm.M(32.0f)) - measuredWidth, 0.0f);
            } else {
                pointF.offset(rectF.left + bm.M(32.0f), 0.0f);
            }
            this.x = hg5Var2;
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
        this.h.f = Math.round(this.x.c.width() + bm.M(48.0f));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.c.a(this, motionEvent);
    }

    public void set(GroupCallMessage groupCallMessage) {
        GroupCallMessage groupCallMessage2;
        GroupCallMessage groupCallMessage3;
        boolean isAttachedToWindow = isAttachedToWindow();
        ra5 ra5Var = this.E;
        if (isAttachedToWindow && (groupCallMessage3 = this.I) != null) {
            groupCallMessage3.unsubscribeFromStateUpdates(ra5Var);
        }
        this.I = groupCallMessage;
        if (isAttachedToWindow() && (groupCallMessage2 = this.I) != null) {
            groupCallMessage2.subscribeToStateUpdates(ra5Var);
        }
        GroupCallMessage groupCallMessage4 = this.I;
        if (groupCallMessage4 != null) {
            this.a.a(groupCallMessage4.isSendDelayed(), false);
            this.b.a(this.I.isSendError(), false);
        }
        TLObject b2 = oj7.s1(ilc.t0).b2(groupCallMessage.fromId);
        String l = si3.l(b2);
        ad0 ad0Var = new ad0((cyb) null);
        ad0Var.o(b2);
        this.d.U(b2, ad0Var, null);
        ImageReceiver imageReceiver = this.n;
        imageReceiver.d0(null, null, null, null, null, 0);
        if (this.r != null && isAttachedToWindow()) {
            this.r.o(this);
        }
        this.r = null;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l);
        spannableStringBuilder.setSpan(new hic(bm.o()), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(this.K, 0, spannableStringBuilder.length(), 33);
        ae9 ae9Var = groupCallMessage.visibleReaction;
        nza nzaVar = this.w;
        if (ae9Var == null) {
            CharSequence j0 = db7.j0(groupCallMessage.message, false, true, nzaVar.getPaint());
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
        } else if (ae9Var.f != null) {
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) sy6.d0(groupCallMessage.currentAccount).r.get(groupCallMessage.visibleReaction.f);
            if (tL_availableReaction != null) {
                imageReceiver.d0(vt5.b(tL_availableReaction.select_animation), "28_28", null, null, null, 0);
            }
        } else if (ae9Var.g != 0) {
            qm qmVar = new qm(0, groupCallMessage.currentAccount, groupCallMessage.visibleReaction.g);
            this.r = qmVar;
            qmVar.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            if (isAttachedToWindow()) {
                this.r.b(this);
            }
        }
        this.s = groupCallMessage.visibleReaction;
        this.y = true;
        nzaVar.setText(spannableStringBuilder);
        requestLayout();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.e.setColor(i);
    }

    public void setDelegate(gg5 gg5Var) {
        this.J = gg5Var;
    }

    @Override // qb4
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        this.f.setAlpha(Math.round(this.b.e * 100.0f));
        int round = Math.round(this.a.e * 220.0f);
        tf1 tf1Var = this.h;
        tf1Var.a.setAlpha(round);
        tf1Var.c.setAlpha(round);
        invalidate();
    }

    @Override // ml2
    public final void m0() {
    }

    @Override // ml2
    public final void r0() {
    }

    @Override // qb4
    public final void E(float f, int i) {
    }

    @Override // ml2
    public final void o(float f, float f2) {
    }

    @Override // ml2
    public final void n(View view, float f, float f2) {
    }

    @Override // ml2
    public final void v(View view, float f, float f2) {
    }

    @Override // ml2
    public final void v1(View view, float f, float f2) {
    }
}
