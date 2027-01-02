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
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pta extends View {
    public float H;
    public ValueAnimator I;
    public long J;
    public float K;
    public final ota L;
    public boolean M;
    public final ArrayList N;
    public final int[] O;
    public final ku1 a;
    public ah0 b;
    public int c;
    public final int[] d;
    public final int[] e;
    public final RectF f;
    public final RectF h;
    public final Paint n;
    public boolean r;
    public final un s;
    public final wo w;
    public boolean x;
    public final npa y;

    public pta(ku1 ku1Var) {
        super(ku1Var.getParentActivity());
        this.d = new int[2];
        this.e = new int[2];
        this.f = new RectF();
        this.h = new RectF();
        this.n = new Paint();
        this.s = new un(this, 0L, 420L, q33.h);
        wo woVar = new wo(false, false, false);
        this.w = woVar;
        this.N = new ArrayList();
        this.O = new int[]{R.raw.star_reaction_effect1, R.raw.star_reaction_effect2, R.raw.star_reaction_effect3, R.raw.star_reaction_effect4, R.raw.star_reaction_effect5};
        this.a = ku1Var;
        woVar.setCallback(this);
        woVar.r(false, true);
        woVar.w(pm.M(40.0f));
        woVar.x(pm.r1("fonts/num.otf"));
        woVar.s(pm.M(12.0f), pm.M(3.5f), 0);
        woVar.N = pm.q.x;
        woVar.u(-1);
        woVar.b = 17;
        this.L = new ota(this, (byte) 0);
        this.y = new npa((Object) this, (Object) ku1Var, (byte) 14);
    }

    private n57 getMessageObject() {
        ah0 ah0Var = this.b;
        if (ah0Var instanceof nb2) {
            return ((nb2) ah0Var).getPrimaryMessageObject();
        }
        if (ah0Var instanceof pl1) {
            return ((pl1) ah0Var).getMessageObject();
        }
        return null;
    }

    public final void a() {
        String str;
        if (getMessageObject() != null) {
            n57 messageObject = getMessageObject();
            ku1 ku1Var = this.a;
            nva v = nva.v(ku1Var.getCurrentAccount(), false);
            long B = v.B(messageObject);
            if (!v.e || v.n(null, false, false).amount >= B) {
                return;
            }
            lva lvaVar = nva.v(ku1Var.getCurrentAccount(), false).B;
            if (lvaVar != null) {
                lvaVar.a();
            }
            long a = ku1Var.a();
            if (a >= 0) {
                str = hif.l(ku1Var.getMessagesController().b2(Long.valueOf(a)));
            } else {
                jlb O0 = ku1Var.getMessagesController().O0(Long.valueOf(-a));
                str = O0 == null ? "" : O0.title;
            }
            new dxa(ku1Var.getParentActivity(), ku1Var.getResourceProvider(), B, 5, str, new n29((Object) this, (Object) v, (Object) messageObject, B, (byte) 6), 0L).show();
        }
    }

    public final void b(float f, ota otaVar) {
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null) {
            this.I = null;
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.H, f);
        this.I = ofFloat;
        ofFloat.addUpdateListener(new vx9(this, (byte) 20));
        this.I.addListener(new al4(this, f, otaVar, (byte) 4));
        this.I.setInterpolator(q33.h);
        this.I.setDuration(320L);
        this.I.start();
    }

    public final void c() {
        this.M = true;
        pm.r(this.L);
        this.w.t("", true, true);
        this.r = false;
        invalidate();
        b(0.0f, new ota(this, (byte) 2));
    }

    public final void d(float f, float f2, boolean z) {
        ArrayList arrayList;
        if (this.b == null || this.M) {
            return;
        }
        n57 messageObject = getMessageObject();
        b69 reactionsLayoutInBubble = getReactionsLayoutInBubble();
        if (messageObject == null || reactionsLayoutInBubble == null) {
            return;
        }
        ku1 ku1Var = this.a;
        nva v = nva.v(ku1Var.getCurrentAccount(), false);
        while (true) {
            arrayList = this.N;
            if (arrayList.size() <= 4) {
                break;
            } else {
                ((n39) arrayList.remove(0)).y(true);
            }
        }
        ocg ocgVar = Utilities.c;
        int[] iArr = this.O;
        n39 n39Var = new n39(iArr[ocgVar.nextInt(iArr.length)], pm.M(70.0f), pm.M(70.0f));
        n39Var.N(this);
        n39Var.F(true);
        n39Var.G(0);
        n39Var.start();
        arrayList.add(n39Var);
        invalidate();
        y59 l = reactionsLayoutInBubble.l("stars");
        if (l != null) {
            l.q();
        }
        if (z) {
            try {
                performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
            nva.v(ku1Var.getCurrentAccount(), false).c0(messageObject, this.a, 1L, true, false, null);
        }
        wo woVar = this.w;
        woVar.a();
        woVar.t("+" + v.B(messageObject), true, true);
        this.r = true;
        ota otaVar = this.L;
        pm.r(otaVar);
        pm.i3(otaVar, 1500L);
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
        if (measuredWidth != 0 || ku1Var.getLayoutContainer() == null) {
            getLocationInWindow(iArr2);
        } else {
            ku1Var.getLayoutContainer().getLocationInWindow(iArr2);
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
        ah0 ah0Var = this.b;
        if (ah0Var instanceof nb2) {
            if (!((nb2) ah0Var).R0) {
                return;
            }
        } else if ((ah0Var instanceof pl1) && !((pl1) ah0Var).s0) {
            return;
        }
        n57 messageObject = getMessageObject();
        if ((messageObject != null ? messageObject.j1() : 0) != this.c) {
            setMessageCell(null);
            return;
        }
        b69 reactionsLayoutInBubble = getReactionsLayoutInBubble();
        if (reactionsLayoutInBubble == null) {
            setMessageCell(null);
            return;
        }
        float V1 = pm.V1(1.0f, 1.8f, this.H);
        ku1 ku1Var = this.a;
        float y = ku1Var.E0.getY() + (((ku1Var.Ea == null || (ku1Var.Aa && !ku1Var.Ba)) && !ku1Var.yb) ? (ku1Var.Y9 - ku1Var.aa) - pm.M(4.0f) : 0.0f);
        float bottom = (ku1Var.fragmentView.getBottom() - ku1Var.E0.getBottom()) + (((ku1Var.Ea == null || (ku1Var.Aa && !ku1Var.Ba)) && !ku1Var.yb) ? ku1Var.kb : 0);
        canvas.save();
        canvas.clipRect(0.0f, (1.0f - this.H) * y, getWidth(), s98.t(1.0f, this.H, bottom, getHeight()));
        int[] iArr = this.e;
        getLocationInWindow(iArr);
        ah0 ah0Var2 = this.b;
        int[] iArr2 = this.d;
        ah0Var2.getLocationInWindow(iArr2);
        iArr2[1] = iArr2[1] + ((int) ku1Var.ib);
        canvas.save();
        y59 l = reactionsLayoutInBubble.l("stars");
        RectF rectF = this.f;
        if (l != null) {
            int i = (iArr2[0] - iArr[0]) + reactionsLayoutInBubble.b + l.w;
            f = 12.0f;
            float f5 = i;
            f2 = 2.0f;
            float f6 = (iArr2[1] - iArr[1]) + reactionsLayoutInBubble.c + l.x;
            r19 = 1;
            rectF.set(f5, f6, i + l.z, r2 + l.A);
            pm.j3(rectF, V1, (l.z * 0.1f) + f5, (l.A / 2.0f) + f6);
            Paint paint = this.n;
            paint.setColor(0);
            z = 0;
            paint.setShadowLayer(pm.M(12.0f), 0.0f, pm.M(3.0f), eve.q1(this.H, 1426063360));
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
        ah0 ah0Var3 = this.b;
        if (ah0Var3 instanceof nb2) {
            nb2 nb2Var = (nb2) ah0Var3;
            nb2Var.setScrimReaction(null);
            nb2Var.s1(canvas, 1.0f, num);
            nb2Var.t1(canvas);
            nb2Var.setScrimReaction(num);
        } else if (ah0Var3 instanceof pl1) {
            pl1 pl1Var = (pl1) ah0Var3;
            pl1Var.setScrimReaction(null);
            boolean z2 = r19;
            pl1Var.I(canvas, z2, z, num);
            pl1Var.I(canvas, z2, z2, null);
            pl1Var.setScrimReaction(num);
        }
        canvas.restore();
        canvas.restore();
        if (l != null) {
            RectF rectF2 = this.h;
            rectF2.set(rectF);
            rectF2.inset(-pm.M(42.0f), -pm.M(42.0f));
            int M = (int) (pm.M(90.0f) * V1);
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.N;
                if (i2 >= arrayList.size()) {
                    break;
                }
                n39 n39Var = (n39) arrayList.get(i2);
                if (n39Var.e0 >= n39Var.e[0]) {
                    arrayList.remove(i2);
                    i2--;
                } else {
                    float f7 = M / f2;
                    n39Var.setBounds((int) (((pm.M(15.0f) * V1) + rectF.left) - f7), (int) (rectF.centerY() - f7), (int) sr2.i(pm.M(15.0f), V1, rectF.left, f7), (int) (rectF.centerY() + f7));
                    n39Var.setAlpha((int) (this.H * 255.0f));
                    n39Var.draw(canvas);
                }
                i2++;
            }
            float centerX = rectF.centerX();
            float M2 = rectF.top - pm.M(36.0f);
            canvas.save();
            float e = this.s.e(this.r);
            if (this.r) {
                f4 = pm.M(60.0f);
                f3 = 1.0f;
            } else {
                f3 = 1.0f;
                f4 = -pm.M(30.0f);
            }
            canvas.translate(0.0f, (f3 - e) * f4);
            float V12 = pm.V1(this.r ? 1.8f : 1.3f, f3, e);
            canvas.scale(V12, V12, centerX, M2);
            wo woVar = this.w;
            woVar.C = (int) (255.0f * e);
            woVar.s(pm.M(f), pm.M(3.5f), eve.q1(e, -1442840576));
            woVar.o(centerX - pm.M(100.0f), rectF.top - pm.M(48.0f), centerX + pm.M(100.0f), rectF.top - pm.M(24.0f));
            woVar.draw(canvas);
            canvas.restore();
        }
        if (!this.r) {
            a();
        }
        invalidate();
    }

    public b69 getReactionsLayoutInBubble() {
        ah0 ah0Var = this.b;
        if (ah0Var instanceof nb2) {
            return ((nb2) ah0Var).R;
        }
        if (ah0Var instanceof pl1) {
            return ((pl1) ah0Var).d0;
        }
        return null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        b69 reactionsLayoutInBubble;
        if (this.b == null || this.M || (reactionsLayoutInBubble = getReactionsLayoutInBubble()) == null) {
            return false;
        }
        int action = motionEvent.getAction();
        npa npaVar = this.y;
        if (action == 0) {
            if (this.h.contains(motionEvent.getX(), motionEvent.getY())) {
                this.x = true;
                y59 l = reactionsLayoutInBubble.l("stars");
                if (l != null) {
                    l.X.c(true);
                }
                pm.r(npaVar);
                pm.i3(npaVar, ViewConfiguration.getLongPressTimeout());
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            y59 l2 = reactionsLayoutInBubble.l("stars");
            if (motionEvent.getAction() == 1) {
                d(motionEvent.getX(), motionEvent.getY(), true);
            }
            if (l2 != null) {
                l2.X.c(false);
            }
            this.x = false;
            pm.r(npaVar);
        }
        return this.x;
    }

    public void setMessageCell(ah0 ah0Var) {
        ah0 ah0Var2 = this.b;
        if (ah0Var2 == ah0Var) {
            return;
        }
        if (ah0Var2 instanceof nb2) {
            ((nb2) ah0Var2).setScrimReaction(null);
            ((nb2) this.b).setInvalidateListener(null);
            this.b.invalidate();
        } else if (ah0Var2 instanceof pl1) {
            ((pl1) ah0Var2).setScrimReaction(null);
            ((pl1) this.b).setInvalidateListener(null);
            this.b.invalidate();
        }
        this.b = ah0Var;
        this.c = getMessageObject() == null ? 0 : getMessageObject().j1();
        ah0 ah0Var3 = this.b;
        if (ah0Var3 instanceof nb2) {
            ah0Var3.invalidate();
            ((nb2) this.b).setInvalidateListener(new ota(this, (byte) 1));
        } else if (ah0Var3 instanceof pl1) {
            ah0Var3.invalidate();
            ((pl1) this.b).setInvalidateListener(new ota(this, (byte) 1));
        }
        invalidate();
    }
}
