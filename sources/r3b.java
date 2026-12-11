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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class r3b extends View {
    public float E;
    public ValueAnimator F;
    public long G;
    public float H;
    public final q3b I;
    public boolean J;
    public final ArrayList K;
    public final int[] L;
    public final hw1 a;
    public rg0 b;
    public int c;
    public final int[] d;
    public final int[] e;
    public final RectF f;
    public final RectF h;
    public final Paint n;
    public boolean r;
    public final fn s;
    public final ho w;
    public boolean x;
    public final zpa y;

    public r3b(hw1 hw1Var) {
        super(hw1Var.getParentActivity());
        this.d = new int[2];
        this.e = new int[2];
        this.f = new RectF();
        this.h = new RectF();
        this.n = new Paint();
        this.s = new fn(this, 0L, 420L, r63.h);
        ho hoVar = new ho(false, false, false);
        this.w = hoVar;
        this.K = new ArrayList();
        this.L = new int[]{R.raw.star_reaction_effect1, R.raw.star_reaction_effect2, R.raw.star_reaction_effect3, R.raw.star_reaction_effect4, R.raw.star_reaction_effect5};
        this.a = hw1Var;
        hoVar.setCallback(this);
        hoVar.r(false, true);
        hoVar.w(am.M(40.0f));
        hoVar.x(am.q1("fonts/num.otf"));
        hoVar.s(am.M(12.0f), am.M(3.5f), 0);
        hoVar.N = am.q.x;
        hoVar.u(-1);
        hoVar.b = 17;
        this.I = new q3b(this, (byte) 0);
        this.y = new zpa((Object) this, (Object) hw1Var, (byte) 19);
    }

    private ca7 getMessageObject() {
        rg0 rg0Var = this.b;
        if (rg0Var instanceof td2) {
            return ((td2) rg0Var).getPrimaryMessageObject();
        }
        if (rg0Var instanceof mm1) {
            return ((mm1) rg0Var).getMessageObject();
        }
        return null;
    }

    public final void a() {
        String str;
        if (getMessageObject() != null) {
            ca7 messageObject = getMessageObject();
            hw1 hw1Var = this.a;
            o5b v = o5b.v(hw1Var.getCurrentAccount(), false);
            long B = v.B(messageObject);
            if (!v.e || v.n(null, false, false).amount >= B) {
                return;
            }
            m5b m5bVar = o5b.v(hw1Var.getCurrentAccount(), false).B;
            if (m5bVar != null) {
                m5bVar.a();
            }
            long a = hw1Var.a();
            if (a >= 0) {
                str = rjc.l(hw1Var.getMessagesController().X1(Long.valueOf(a)));
            } else {
                TLRPC.Chat M0 = hw1Var.getMessagesController().M0(Long.valueOf(-a));
                str = M0 == null ? "" : M0.title;
            }
            new i7b(hw1Var.getParentActivity(), hw1Var.getResourceProvider(), B, 5, str, new x89((Object) this, (Object) v, (Object) messageObject, B, (byte) 6), 0L).show();
        }
    }

    public final void b(float f, q3b q3bVar) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            this.F = null;
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E, f);
        this.F = ofFloat;
        ofFloat.addUpdateListener(new oaa(this, (byte) 16));
        this.F.addListener(new vn4(this, f, q3bVar, (byte) 4));
        this.F.setInterpolator(r63.h);
        this.F.setDuration(320L);
        this.F.start();
    }

    public final void c() {
        this.J = true;
        am.r(this.I);
        this.w.t("", true, true);
        this.r = false;
        invalidate();
        b(0.0f, new q3b(this, (byte) 2));
    }

    public final void d(float f, float f2, boolean z) {
        ArrayList arrayList;
        if (this.b == null || this.J) {
            return;
        }
        ca7 messageObject = getMessageObject();
        tc9 reactionsLayoutInBubble = getReactionsLayoutInBubble();
        if (messageObject == null || reactionsLayoutInBubble == null) {
            return;
        }
        hw1 hw1Var = this.a;
        o5b v = o5b.v(hw1Var.getCurrentAccount(), false);
        while (true) {
            arrayList = this.K;
            if (arrayList.size() <= 4) {
                break;
            } else {
                ((z99) arrayList.remove(0)).y(true);
            }
        }
        mcd mcdVar = Utilities.c;
        int[] iArr = this.L;
        z99 z99Var = new z99(iArr[mcdVar.nextInt(iArr.length)], am.M(70.0f), am.M(70.0f));
        z99Var.N(this);
        z99Var.F(true);
        z99Var.G(0);
        z99Var.start();
        arrayList.add(z99Var);
        invalidate();
        qc9 l = reactionsLayoutInBubble.l("stars");
        if (l != null) {
            l.p();
        }
        if (z) {
            try {
                performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
            o5b.v(hw1Var.getCurrentAccount(), false).c0(messageObject, this.a, 1L, true, false, null);
        }
        ho hoVar = this.w;
        hoVar.a();
        hoVar.t("+" + v.B(messageObject), true, true);
        this.r = true;
        q3b q3bVar = this.I;
        am.r(q3bVar);
        am.g3(q3bVar, 1500L);
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - this.G;
        float f3 = this.H;
        if (j < 100) {
            this.H = f3 + 0.5f;
            return;
        }
        this.H = Utilities.i(1.0f - ((j - 100) / 200.0f), 1.0f, 0.0f) * f3;
        int measuredWidth = getMeasuredWidth();
        int[] iArr2 = this.e;
        if (measuredWidth != 0 || hw1Var.getLayoutContainer() == null) {
            getLocationInWindow(iArr2);
        } else {
            hw1Var.getLayoutContainer().getLocationInWindow(iArr2);
        }
        LaunchActivity.a0(iArr2[0] + f, iArr2[1] + f2, Utilities.i(this.H, 0.9f, 0.3f));
        this.H = 0.0f;
        this.G = currentTimeMillis;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0331  */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v3 */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        boolean z;
        Integer num;
        float f2;
        RectF rectF;
        float f3;
        float f4;
        rg0 rg0Var = this.b;
        if (rg0Var instanceof td2) {
            if (!((td2) rg0Var).N0) {
                return;
            }
        } else if ((rg0Var instanceof mm1) && !((mm1) rg0Var).i2) {
            return;
        }
        ca7 messageObject = getMessageObject();
        if ((messageObject != null ? messageObject.f1() : 0) != this.c) {
            setMessageCell(null);
            return;
        }
        tc9 reactionsLayoutInBubble = getReactionsLayoutInBubble();
        if (reactionsLayoutInBubble == null) {
            setMessageCell(null);
            return;
        }
        float U1 = am.U1(1.0f, 1.8f, this.E);
        hw1 hw1Var = this.a;
        float y = hw1Var.A0.getY() + (((hw1Var.ya == null || (hw1Var.ua && !hw1Var.va)) && !hw1Var.sb) ? (hw1Var.R9 - hw1Var.T9) - am.M(4.0f) : 0.0f);
        float bottom = (hw1Var.fragmentView.getBottom() - hw1Var.A0.getBottom()) + (((hw1Var.ya == null || (hw1Var.ua && !hw1Var.va)) && !hw1Var.sb) ? hw1Var.eb : 0);
        canvas.save();
        canvas.clipRect(0.0f, (1.0f - this.E) * y, getWidth(), xz6.B(1.0f, this.E, bottom, getHeight()));
        int[] iArr = this.e;
        getLocationInWindow(iArr);
        rg0 rg0Var2 = this.b;
        int[] iArr2 = this.d;
        rg0Var2.getLocationInWindow(iArr2);
        iArr2[1] = iArr2[1] + ((int) hw1Var.cb);
        canvas.save();
        qc9 l = reactionsLayoutInBubble.l("stars");
        RectF rectF2 = this.f;
        if (l != null) {
            f = 4.0f;
            int i2 = (iArr2[0] - iArr[0]) + reactionsLayoutInBubble.b + l.w;
            int i3 = (iArr2[1] - iArr[1]) + reactionsLayoutInBubble.c + l.x;
            float f5 = i2;
            float f6 = i3;
            z = 1;
            rectF2.set(f5, f6, i2 + l.z, i3 + l.A);
            am.h3(rectF2, U1, (l.z * 0.1f) + f5, (l.A / 2.0f) + f6);
            Paint paint = this.n;
            paint.setColor(0);
            i = 0;
            paint.setShadowLayer(am.M(12.0f), 0.0f, am.M(3.0f), jwb.r1(this.E, 1426063360));
            canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint);
            canvas.scale(U1, U1, (l.z * 0.1f) + f5, (l.A / 2.0f) + f6);
            num = Integer.valueOf(l.q.hashCode());
        } else {
            f = 4.0f;
            i = 0;
            z = 1;
            num = null;
        }
        canvas.translate(iArr2[i] - iArr[i], this.b.getPaddingTop() + (iArr2[z] - iArr[z]));
        rg0 rg0Var3 = this.b;
        if (rg0Var3 instanceof td2) {
            td2 td2Var = (td2) rg0Var3;
            td2Var.setScrimReaction(null);
            td2Var.r1(canvas, 1.0f, num);
            td2Var.s1(canvas);
            td2Var.setScrimReaction(num);
        } else if (rg0Var3 instanceof mm1) {
            mm1 mm1Var = (mm1) rg0Var3;
            mm1Var.setScrimReaction(null);
            mm1Var.J(canvas, z, num);
            lm1 lm1Var = mm1Var.w2;
            tc9 tc9Var = mm1Var.E0;
            float alpha = mm1Var.getAlpha();
            ewb ewbVar = mm1Var.g1;
            if (ewbVar != null) {
                f2 = 255.0f;
                ewbVar.c(mm1Var.u0, mm1Var.t0 + am.M(f), mm1Var.getMeasuredWidth(), mm1Var.v0);
            } else {
                f2 = 255.0f;
                jwb.q(mm1Var.u0, mm1Var.t0 + am.M(f), mm1Var.getMeasuredWidth(), mm1Var.v0);
            }
            ca7 ca7Var = mm1Var.P0;
            if (ca7Var == null || !ca7Var.Q5()) {
                rectF = rectF2;
            } else {
                tc9Var.getClass();
                tc9Var.a = 1.0f;
                if (alpha < 1.0f) {
                    rectF = rectF2;
                    canvas.saveLayerAlpha(0.0f, 0.0f, mm1Var.getWidth(), mm1Var.getHeight(), (int) (alpha * f2), 31);
                } else {
                    rectF = rectF2;
                }
                tc9Var.e(canvas, lm1Var.b ? lm1Var.c : 1.0f);
                if (alpha < 1.0f) {
                    canvas.restore();
                }
            }
            mm1Var.setScrimReaction(num);
            canvas.restore();
            canvas.restore();
            if (l != null) {
                RectF rectF3 = this.h;
                rectF3.set(rectF);
                rectF3.inset(-am.M(42.0f), -am.M(42.0f));
                int M = (int) (am.M(90.0f) * U1);
                int i4 = i;
                while (true) {
                    ArrayList arrayList = this.K;
                    if (i4 >= arrayList.size()) {
                        break;
                    }
                    z99 z99Var = (z99) arrayList.get(i4);
                    if (z99Var.b0 >= z99Var.e[i]) {
                        arrayList.remove(i4);
                        i4--;
                    } else {
                        float f7 = M / 2.0f;
                        z99Var.setBounds((int) (((am.M(15.0f) * U1) + rectF.left) - f7), (int) (rectF.centerY() - f7), (int) ku2.g(am.M(15.0f), U1, rectF.left, f7), (int) (rectF.centerY() + f7));
                        z99Var.setAlpha((int) (this.E * f2));
                        z99Var.draw(canvas);
                    }
                    i4++;
                }
                float centerX = rectF.centerX();
                float M2 = rectF.top - am.M(36.0f);
                canvas.save();
                float d = this.s.d(this.r);
                if (this.r) {
                    f4 = am.M(60.0f);
                    f3 = 1.0f;
                } else {
                    f3 = 1.0f;
                    f4 = -am.M(30.0f);
                }
                canvas.translate(0.0f, (f3 - d) * f4);
                float U12 = am.U1(this.r ? 1.8f : 1.3f, f3, d);
                canvas.scale(U12, U12, centerX, M2);
                ho hoVar = this.w;
                hoVar.C = (int) (d * f2);
                hoVar.s(am.M(12.0f), am.M(3.5f), jwb.r1(d, -1442840576));
                hoVar.o(centerX - am.M(100.0f), rectF.top - am.M(48.0f), centerX + am.M(100.0f), rectF.top - am.M(24.0f));
                hoVar.draw(canvas);
                canvas.restore();
            }
            if (!this.r) {
                a();
            }
            invalidate();
        }
        rectF = rectF2;
        f2 = 255.0f;
        canvas.restore();
        canvas.restore();
        if (l != null) {
        }
        if (!this.r) {
        }
        invalidate();
    }

    public tc9 getReactionsLayoutInBubble() {
        rg0 rg0Var = this.b;
        if (rg0Var instanceof td2) {
            return ((td2) rg0Var).N;
        }
        if (rg0Var instanceof mm1) {
            return ((mm1) rg0Var).E0;
        }
        return null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        tc9 reactionsLayoutInBubble;
        if (this.b == null || this.J || (reactionsLayoutInBubble = getReactionsLayoutInBubble()) == null) {
            return false;
        }
        int action = motionEvent.getAction();
        zpa zpaVar = this.y;
        if (action == 0) {
            if (this.h.contains(motionEvent.getX(), motionEvent.getY())) {
                this.x = true;
                qc9 l = reactionsLayoutInBubble.l("stars");
                if (l != null) {
                    l.X.c(true);
                }
                am.r(zpaVar);
                am.g3(zpaVar, ViewConfiguration.getLongPressTimeout());
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            qc9 l2 = reactionsLayoutInBubble.l("stars");
            if (motionEvent.getAction() == 1) {
                d(motionEvent.getX(), motionEvent.getY(), true);
            }
            if (l2 != null) {
                l2.X.c(false);
            }
            this.x = false;
            am.r(zpaVar);
        }
        return this.x;
    }

    public void setMessageCell(rg0 rg0Var) {
        rg0 rg0Var2 = this.b;
        if (rg0Var2 == rg0Var) {
            return;
        }
        if (rg0Var2 instanceof td2) {
            ((td2) rg0Var2).setScrimReaction(null);
            ((td2) this.b).setInvalidateListener(null);
            this.b.invalidate();
        } else if (rg0Var2 instanceof mm1) {
            ((mm1) rg0Var2).setScrimReaction(null);
            ((mm1) this.b).setInvalidateListener(null);
            this.b.invalidate();
        }
        this.b = rg0Var;
        this.c = getMessageObject() == null ? 0 : getMessageObject().f1();
        rg0 rg0Var3 = this.b;
        if (rg0Var3 instanceof td2) {
            rg0Var3.invalidate();
            ((td2) this.b).setInvalidateListener(new q3b(this, (byte) 1));
        } else if (rg0Var3 instanceof mm1) {
            rg0Var3.invalidate();
            ((mm1) this.b).setInvalidateListener(new q3b(this, (byte) 1));
        }
        invalidate();
    }
}
