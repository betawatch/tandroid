// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class beb extends View {
    public float H;
    public ValueAnimator I;
    public long J;
    public float K;
    public final aeb L;
    public boolean M;
    public final ArrayList N;
    public final int[] O;
    public final wx1 a;
    public di0 b;
    public int c;
    public final int[] d;
    public final int[] e;
    public final RectF f;
    public final RectF h;
    public final Paint n;
    public boolean r;
    public final io s;
    public final jp w;
    public boolean x;
    public final xab y;

    public beb(wx1 wx1Var) {
        super(wx1Var.getParentActivity());
        this.d = new int[2];
        this.e = new int[2];
        this.f = new RectF();
        this.h = new RectF();
        this.n = new Paint();
        this.s = new io(this, 0L, 420L, k93.h);
        jp jpVar = new jp(false, false, false);
        this.w = jpVar;
        this.N = new ArrayList();
        this.O = new int[]{R.raw.star_reaction_effect1, R.raw.star_reaction_effect2, R.raw.star_reaction_effect3, R.raw.star_reaction_effect4, R.raw.star_reaction_effect5};
        this.a = wx1Var;
        jpVar.setCallback(this);
        jpVar.r(false, true);
        jpVar.w(cn.M(40.0f));
        jpVar.x(cn.r1("fonts/num.otf"));
        jpVar.s(cn.M(12.0f), cn.M(3.5f), 0);
        jpVar.N = cn.q.x;
        jpVar.u(-1);
        jpVar.b = 17;
        this.L = new aeb(this, (byte) 0);
        this.y = new xab((Object) this, (Object) wx1Var, (byte) 10);
    }

    private qh7 getMessageObject() {
        di0 di0Var = this.b;
        if (di0Var instanceof dg2) {
            return ((dg2) di0Var).getPrimaryMessageObject();
        }
        if (di0Var instanceof do1) {
            return ((do1) di0Var).getMessageObject();
        }
        return null;
    }

    public final void a() {
        String str;
        if (getMessageObject() != null) {
            qh7 messageObject = getMessageObject();
            wx1 wx1Var = this.a;
            zfb v = zfb.v(wx1Var.getCurrentAccount(), false);
            long B = v.B(messageObject);
            if (!v.e || v.n(null, false, false).amount >= B) {
                return;
            }
            xfb xfbVar = zfb.v(wx1Var.getCurrentAccount(), false).B;
            if (xfbVar != null) {
                xfbVar.a();
            }
            long a = wx1Var.a();
            if (a >= 0) {
                str = lvc.l(wx1Var.getMessagesController().b2(Long.valueOf(a)));
            } else {
                TLRPC.Chat O0 = wx1Var.getMessagesController().O0(Long.valueOf(-a));
                str = O0 == null ? "" : O0.title;
            }
            new thb(wx1Var.getParentActivity(), wx1Var.getResourceProvider(), B, 5, str, new th9((Object) this, (Object) v, (Object) messageObject, B, (byte) 6), 0L).show();
        }
    }

    public final void b(float f, aeb aebVar) {
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null) {
            this.I = null;
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.H, f);
        this.I = ofFloat;
        ofFloat.addUpdateListener(new nfa(this, (byte) 20));
        this.I.addListener(new it4(this, f, aebVar, (byte) 4));
        this.I.setInterpolator(k93.h);
        this.I.setDuration(320L);
        this.I.start();
    }

    public final void c() {
        this.M = true;
        cn.r(this.L);
        this.w.t("", true, true);
        this.r = false;
        invalidate();
        b(0.0f, new aeb(this, (byte) 2));
    }

    public final void d(float f, float f2, boolean z) {
        ArrayList arrayList;
        if (this.b == null || this.M) {
            return;
        }
        qh7 messageObject = getMessageObject();
        ql9 reactionsLayoutInBubble = getReactionsLayoutInBubble();
        if (messageObject == null || reactionsLayoutInBubble == null) {
            return;
        }
        wx1 wx1Var = this.a;
        zfb v = zfb.v(wx1Var.getCurrentAccount(), false);
        while (true) {
            arrayList = this.N;
            if (arrayList.size() <= 4) {
                break;
            } else {
                ((vi9) arrayList.remove(0)).y(true);
            }
        }
        jqd jqdVar = Utilities.c;
        int[] iArr = this.O;
        vi9 vi9Var = new vi9(iArr[jqdVar.nextInt(iArr.length)], cn.M(70.0f), cn.M(70.0f));
        vi9Var.N(this);
        vi9Var.F(true);
        vi9Var.G(0);
        vi9Var.start();
        arrayList.add(vi9Var);
        invalidate();
        nl9 l = reactionsLayoutInBubble.l("stars");
        if (l != null) {
            l.q();
        }
        if (z) {
            try {
                performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
            zfb.v(wx1Var.getCurrentAccount(), false).c0(messageObject, this.a, 1L, true, false, null);
        }
        jp jpVar = this.w;
        jpVar.a();
        jpVar.t("+" + v.B(messageObject), true, true);
        this.r = true;
        aeb aebVar = this.L;
        cn.r(aebVar);
        cn.h3(aebVar, 1500L);
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - this.J;
        float f3 = this.K;
        if (j < 100) {
            this.K = f3 + 0.5f;
            return;
        }
        this.K = Utilities.i(1.0f - ((j - 100) / 200.0f), 1.0f, 0.0f) * f3;
        int measuredWidth = getMeasuredWidth();
        int[] iArr2 = this.e;
        if (measuredWidth != 0 || wx1Var.getLayoutContainer() == null) {
            getLocationInWindow(iArr2);
        } else {
            wx1Var.getLayoutContainer().getLocationInWindow(iArr2);
        }
        LaunchActivity.b0(iArr2[0] + f, iArr2[1] + f2, Utilities.i(this.K, 0.9f, 0.3f));
        this.K = 0.0f;
        this.J = currentTimeMillis;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v4 */
    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        ?? r19;
        float f;
        float f2;
        Integer num;
        float f3;
        float f4;
        di0 di0Var = this.b;
        if (di0Var instanceof dg2) {
            if (!((dg2) di0Var).R0) {
                return;
            }
        } else if ((di0Var instanceof do1) && !((do1) di0Var).s0) {
            return;
        }
        qh7 messageObject = getMessageObject();
        if ((messageObject != null ? messageObject.i1() : 0) != this.c) {
            setMessageCell(null);
            return;
        }
        ql9 reactionsLayoutInBubble = getReactionsLayoutInBubble();
        if (reactionsLayoutInBubble == null) {
            setMessageCell(null);
            return;
        }
        float V1 = cn.V1(1.0f, 1.8f, this.H);
        wx1 wx1Var = this.a;
        float y = wx1Var.E0.getY() + (((wx1Var.Da == null || (wx1Var.za && !wx1Var.Aa)) && !wx1Var.xb) ? (wx1Var.X9 - wx1Var.Z9) - cn.M(4.0f) : 0.0f);
        float bottom = (wx1Var.fragmentView.getBottom() - wx1Var.E0.getBottom()) + (((wx1Var.Da == null || (wx1Var.za && !wx1Var.Aa)) && !wx1Var.xb) ? wx1Var.jb : 0);
        canvas.save();
        canvas.clipRect(0.0f, (1.0f - this.H) * y, getWidth(), hd9.d(1.0f, this.H, bottom, getHeight()));
        int[] iArr = this.e;
        getLocationInWindow(iArr);
        di0 di0Var2 = this.b;
        int[] iArr2 = this.d;
        di0Var2.getLocationInWindow(iArr2);
        iArr2[1] = iArr2[1] + ((int) wx1Var.hb);
        canvas.save();
        nl9 l = reactionsLayoutInBubble.l("stars");
        RectF rectF = this.f;
        if (l != null) {
            int i = (iArr2[0] - iArr[0]) + reactionsLayoutInBubble.b + l.w;
            f = 12.0f;
            float f5 = i;
            f2 = 2.0f;
            float f6 = (iArr2[1] - iArr[1]) + reactionsLayoutInBubble.c + l.x;
            r19 = 1;
            rectF.set(f5, f6, i + l.z, r2 + l.A);
            cn.i3(rectF, V1, (l.z * 0.1f) + f5, (l.A / 2.0f) + f6);
            Paint paint = this.n;
            paint.setColor(0);
            z = 0;
            paint.setShadowLayer(cn.M(12.0f), 0.0f, cn.M(3.0f), d7c.q1(this.H, 1426063360));
            canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
            canvas.scale(V1, V1, (l.z * 0.1f) + f5, (l.A / 2.0f) + f6);
            num = Integer.valueOf(l.q.hashCode());
        } else {
            z = 0;
            r19 = 1;
            f = 12.0f;
            f2 = 2.0f;
            num = null;
        }
        canvas.translate(iArr2[z] - iArr[z], this.b.getPaddingTop() + (iArr2[r19] - iArr[r19]));
        di0 di0Var3 = this.b;
        if (di0Var3 instanceof dg2) {
            dg2 dg2Var = (dg2) di0Var3;
            dg2Var.setScrimReaction(null);
            dg2Var.r1(canvas, 1.0f, num);
            dg2Var.s1(canvas);
            dg2Var.setScrimReaction(num);
        } else if (di0Var3 instanceof do1) {
            do1 do1Var = (do1) di0Var3;
            do1Var.setScrimReaction(null);
            boolean z2 = r19;
            do1Var.K(canvas, z2, z, num);
            do1Var.K(canvas, z2, z2, null);
            do1Var.setScrimReaction(num);
        }
        canvas.restore();
        canvas.restore();
        if (l != null) {
            RectF rectF2 = this.h;
            rectF2.set(rectF);
            rectF2.inset(-cn.M(42.0f), -cn.M(42.0f));
            int M = (int) (cn.M(90.0f) * V1);
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.N;
                if (i2 >= arrayList.size()) {
                    break;
                }
                vi9 vi9Var = (vi9) arrayList.get(i2);
                if (vi9Var.e0 >= vi9Var.e[0]) {
                    arrayList.remove(i2);
                    i2--;
                } else {
                    float f7 = M / f2;
                    vi9Var.setBounds((int) (((cn.M(15.0f) * V1) + rectF.left) - f7), (int) (rectF.centerY() - f7), (int) yw2.i(cn.M(15.0f), V1, rectF.left, f7), (int) (rectF.centerY() + f7));
                    vi9Var.setAlpha((int) (this.H * 255.0f));
                    vi9Var.draw(canvas);
                }
                i2++;
            }
            float centerX = rectF.centerX();
            float M2 = rectF.top - cn.M(36.0f);
            canvas.save();
            float e = this.s.e(this.r);
            if (this.r) {
                f4 = cn.M(60.0f);
                f3 = 1.0f;
            } else {
                f3 = 1.0f;
                f4 = -cn.M(30.0f);
            }
            canvas.translate(0.0f, (f3 - e) * f4);
            float V12 = cn.V1(this.r ? 1.8f : 1.3f, f3, e);
            canvas.scale(V12, V12, centerX, M2);
            jp jpVar = this.w;
            jpVar.C = (int) (255.0f * e);
            jpVar.s(cn.M(f), cn.M(3.5f), d7c.q1(e, -1442840576));
            jpVar.o(centerX - cn.M(100.0f), rectF.top - cn.M(48.0f), centerX + cn.M(100.0f), rectF.top - cn.M(24.0f));
            jpVar.draw(canvas);
            canvas.restore();
        }
        if (!this.r) {
            a();
        }
        invalidate();
    }

    public ql9 getReactionsLayoutInBubble() {
        di0 di0Var = this.b;
        if (di0Var instanceof dg2) {
            return ((dg2) di0Var).R;
        }
        if (di0Var instanceof do1) {
            return ((do1) di0Var).d0;
        }
        return null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ql9 reactionsLayoutInBubble;
        if (this.b == null || this.M || (reactionsLayoutInBubble = getReactionsLayoutInBubble()) == null) {
            return false;
        }
        int action = motionEvent.getAction();
        xab xabVar = this.y;
        if (action == 0) {
            if (this.h.contains(motionEvent.getX(), motionEvent.getY())) {
                this.x = true;
                nl9 l = reactionsLayoutInBubble.l("stars");
                if (l != null) {
                    l.X.c(true);
                }
                cn.r(xabVar);
                cn.h3(xabVar, ViewConfiguration.getLongPressTimeout());
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            nl9 l2 = reactionsLayoutInBubble.l("stars");
            if (motionEvent.getAction() == 1) {
                d(motionEvent.getX(), motionEvent.getY(), true);
            }
            if (l2 != null) {
                l2.X.c(false);
            }
            this.x = false;
            cn.r(xabVar);
        }
        return this.x;
    }

    public void setMessageCell(di0 di0Var) {
        di0 di0Var2 = this.b;
        if (di0Var2 == di0Var) {
            return;
        }
        if (di0Var2 instanceof dg2) {
            ((dg2) di0Var2).setScrimReaction(null);
            ((dg2) this.b).setInvalidateListener(null);
            this.b.invalidate();
        } else if (di0Var2 instanceof do1) {
            ((do1) di0Var2).setScrimReaction(null);
            ((do1) this.b).setInvalidateListener(null);
            this.b.invalidate();
        }
        this.b = di0Var;
        this.c = getMessageObject() == null ? 0 : getMessageObject().i1();
        di0 di0Var3 = this.b;
        if (di0Var3 instanceof dg2) {
            di0Var3.invalidate();
            ((dg2) this.b).setInvalidateListener(new aeb(this, (byte) 1));
        } else if (di0Var3 instanceof do1) {
            di0Var3.invalidate();
            ((do1) this.b).setInvalidateListener(new aeb(this, (byte) 1));
        }
        invalidate();
    }
}
