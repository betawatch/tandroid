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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class gza extends View {
    public float E;
    public ValueAnimator F;
    public long G;
    public float H;
    public final fza I;
    public boolean J;
    public final ArrayList K;
    public final int[] L;
    public final cv1 a;
    public jf0 b;
    public int c;
    public final int[] d;
    public final int[] e;
    public final RectF f;
    public final RectF h;
    public final Paint n;
    public boolean r;
    public final mm s;
    public final hn w;
    public boolean x;
    public final yaa y;

    public gza(cv1 cv1Var) {
        super(cv1Var.getParentActivity());
        this.d = new int[2];
        this.e = new int[2];
        this.f = new RectF();
        this.h = new RectF();
        this.n = new Paint();
        this.s = new mm(this, 0L, 420L, v43.h);
        hn hnVar = new hn(false, false, false);
        this.w = hnVar;
        this.K = new ArrayList();
        this.L = new int[]{R.raw.star_reaction_effect1, R.raw.star_reaction_effect2, R.raw.star_reaction_effect3, R.raw.star_reaction_effect4, R.raw.star_reaction_effect5};
        this.a = cv1Var;
        hnVar.setCallback(this);
        hnVar.r(false, true);
        hnVar.w(hl.M(40.0f));
        hnVar.x(hl.o1("fonts/num.otf"));
        hnVar.s(hl.M(12.0f), hl.M(3.5f), 0);
        hnVar.N = hl.q.x;
        hnVar.u(-1);
        hnVar.b = 17;
        this.I = new fza(this, (byte) 0);
        this.y = new yaa((Object) this, (Object) cv1Var, (byte) 27);
    }

    private a77 getMessageObject() {
        jf0 jf0Var = this.b;
        if (jf0Var instanceof fc2) {
            return ((fc2) jf0Var).getPrimaryMessageObject();
        }
        if (jf0Var instanceof fl1) {
            return ((fl1) jf0Var).getMessageObject();
        }
        return null;
    }

    public final void a() {
        String str;
        if (getMessageObject() != null) {
            a77 messageObject = getMessageObject();
            cv1 cv1Var = this.a;
            e1b v = e1b.v(cv1Var.getCurrentAccount(), false);
            long B = v.B(messageObject);
            if (!v.e || v.n(null, false, false).amount >= B) {
                return;
            }
            c1b c1bVar = e1b.v(cv1Var.getCurrentAccount(), false).B;
            if (c1bVar != null) {
                c1bVar.a();
            }
            long a = cv1Var.a();
            if (a >= 0) {
                str = jfc.l(cv1Var.getMessagesController().X1(Long.valueOf(a)));
            } else {
                TLRPC.Chat M0 = cv1Var.getMessagesController().M0(Long.valueOf(-a));
                str = M0 == null ? "" : M0.title;
            }
            new x2b(cv1Var.getParentActivity(), cv1Var.getResourceProvider(), B, 5, str, new n49((Object) this, (Object) v, (Object) messageObject, B, (byte) 6), 0L).show();
        }
    }

    public final void b(float f, fza fzaVar) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            this.F = null;
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E, f);
        this.F = ofFloat;
        ofFloat.addUpdateListener(new opa(this, (byte) 6));
        this.F.addListener(new pl4(this, f, fzaVar, (byte) 4));
        this.F.setInterpolator(v43.h);
        this.F.setDuration(320L);
        this.F.start();
    }

    public final void c() {
        this.J = true;
        hl.r(this.I);
        this.w.t("", true, true);
        this.r = false;
        invalidate();
        b(0.0f, new fza(this, (byte) 2));
    }

    public final void d(float f, float f2, boolean z) {
        ArrayList arrayList;
        if (this.b == null || this.J) {
            return;
        }
        a77 messageObject = getMessageObject();
        l89 reactionsLayoutInBubble = getReactionsLayoutInBubble();
        if (messageObject == null || reactionsLayoutInBubble == null) {
            return;
        }
        cv1 cv1Var = this.a;
        e1b v = e1b.v(cv1Var.getCurrentAccount(), false);
        while (true) {
            arrayList = this.K;
            if (arrayList.size() <= 4) {
                break;
            } else {
                ((p59) arrayList.remove(0)).x(true);
            }
        }
        e8d e8dVar = Utilities.c;
        int[] iArr = this.L;
        p59 p59Var = new p59(iArr[e8dVar.nextInt(iArr.length)], hl.M(70.0f), hl.M(70.0f));
        p59Var.M(this);
        p59Var.E(true);
        p59Var.F(0);
        p59Var.start();
        arrayList.add(p59Var);
        invalidate();
        i89 l = reactionsLayoutInBubble.l("stars");
        if (l != null) {
            l.p();
        }
        if (z) {
            try {
                performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
            e1b.v(cv1Var.getCurrentAccount(), false).c0(messageObject, this.a, 1L, true, false, null);
        }
        hn hnVar = this.w;
        hnVar.a();
        hnVar.t("+" + v.B(messageObject), true, true);
        this.r = true;
        fza fzaVar = this.I;
        hl.r(fzaVar);
        hl.e3(fzaVar, 1500L);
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
        if (measuredWidth != 0 || cv1Var.getLayoutContainer() == null) {
            getLocationInWindow(iArr2);
        } else {
            cv1Var.getLayoutContainer().getLocationInWindow(iArr2);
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
        jf0 jf0Var = this.b;
        if (jf0Var instanceof fc2) {
            if (!((fc2) jf0Var).O0) {
                return;
            }
        } else if ((jf0Var instanceof fl1) && !((fl1) jf0Var).j2) {
            return;
        }
        a77 messageObject = getMessageObject();
        if ((messageObject != null ? messageObject.e1() : 0) != this.c) {
            setMessageCell(null);
            return;
        }
        l89 reactionsLayoutInBubble = getReactionsLayoutInBubble();
        if (reactionsLayoutInBubble == null) {
            setMessageCell(null);
            return;
        }
        float S1 = hl.S1(1.0f, 1.8f, this.E);
        cv1 cv1Var = this.a;
        float y = cv1Var.A0.getY() + (((cv1Var.ua == null || (cv1Var.qa && !cv1Var.ra)) && !cv1Var.ob) ? (cv1Var.R9 - cv1Var.T9) - hl.M(4.0f) : 0.0f);
        float bottom = (cv1Var.fragmentView.getBottom() - cv1Var.A0.getBottom()) + (((cv1Var.ua == null || (cv1Var.qa && !cv1Var.ra)) && !cv1Var.ob) ? cv1Var.ab : 0);
        canvas.save();
        canvas.clipRect(0.0f, (1.0f - this.E) * y, getWidth(), uv6.B(1.0f, this.E, bottom, getHeight()));
        int[] iArr = this.e;
        getLocationInWindow(iArr);
        jf0 jf0Var2 = this.b;
        int[] iArr2 = this.d;
        jf0Var2.getLocationInWindow(iArr2);
        iArr2[1] = iArr2[1] + ((int) cv1Var.Ya);
        canvas.save();
        i89 l = reactionsLayoutInBubble.l("stars");
        RectF rectF2 = this.f;
        if (l != null) {
            f = 4.0f;
            int i2 = (iArr2[0] - iArr[0]) + reactionsLayoutInBubble.b + l.w;
            int i3 = (iArr2[1] - iArr[1]) + reactionsLayoutInBubble.c + l.x;
            float f5 = i2;
            float f6 = i3;
            z = 1;
            rectF2.set(f5, f6, i2 + l.z, i3 + l.A);
            hl.f3(rectF2, S1, (l.z * 0.1f) + f5, (l.A / 2.0f) + f6);
            Paint paint = this.n;
            paint.setColor(0);
            i = 0;
            paint.setShadowLayer(hl.M(12.0f), 0.0f, hl.M(3.0f), xrb.p1(this.E, 1426063360));
            canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint);
            canvas.scale(S1, S1, (l.z * 0.1f) + f5, (l.A / 2.0f) + f6);
            num = Integer.valueOf(l.q.hashCode());
        } else {
            f = 4.0f;
            i = 0;
            z = 1;
            num = null;
        }
        canvas.translate(iArr2[i] - iArr[i], this.b.getPaddingTop() + (iArr2[z] - iArr[z]));
        jf0 jf0Var3 = this.b;
        if (jf0Var3 instanceof fc2) {
            fc2 fc2Var = (fc2) jf0Var3;
            fc2Var.setScrimReaction(null);
            fc2Var.q1(canvas, 1.0f, num);
            fc2Var.r1(canvas);
            fc2Var.setScrimReaction(num);
        } else if (jf0Var3 instanceof fl1) {
            fl1 fl1Var = (fl1) jf0Var3;
            fl1Var.setScrimReaction(null);
            fl1Var.N(canvas, z, num);
            el1 el1Var = fl1Var.x2;
            l89 l89Var = fl1Var.F0;
            float alpha = fl1Var.getAlpha();
            trb trbVar = fl1Var.h1;
            if (trbVar != null) {
                f2 = 255.0f;
                trbVar.b(fl1Var.v0, fl1Var.u0 + hl.M(f), fl1Var.getMeasuredWidth(), fl1Var.w0);
            } else {
                f2 = 255.0f;
                xrb.q(fl1Var.v0, fl1Var.u0 + hl.M(f), fl1Var.getMeasuredWidth(), fl1Var.w0);
            }
            a77 a77Var = fl1Var.Q0;
            if (a77Var == null || !a77Var.N5()) {
                rectF = rectF2;
            } else {
                l89Var.getClass();
                l89Var.a = 1.0f;
                if (alpha < 1.0f) {
                    rectF = rectF2;
                    canvas.saveLayerAlpha(0.0f, 0.0f, fl1Var.getWidth(), fl1Var.getHeight(), (int) (alpha * f2), 31);
                } else {
                    rectF = rectF2;
                }
                l89Var.e(canvas, el1Var.b ? el1Var.c : 1.0f);
                if (alpha < 1.0f) {
                    canvas.restore();
                }
            }
            fl1Var.setScrimReaction(num);
            canvas.restore();
            canvas.restore();
            if (l != null) {
                RectF rectF3 = this.h;
                rectF3.set(rectF);
                rectF3.inset(-hl.M(42.0f), -hl.M(42.0f));
                int M = (int) (hl.M(90.0f) * S1);
                int i4 = i;
                while (true) {
                    ArrayList arrayList = this.K;
                    if (i4 >= arrayList.size()) {
                        break;
                    }
                    p59 p59Var = (p59) arrayList.get(i4);
                    if (p59Var.b0 >= p59Var.e[i]) {
                        arrayList.remove(i4);
                        i4--;
                    } else {
                        float f7 = M / 2.0f;
                        p59Var.setBounds((int) (((hl.M(15.0f) * S1) + rectF.left) - f7), (int) (rectF.centerY() - f7), (int) ls2.i(hl.M(15.0f), S1, rectF.left, f7), (int) (rectF.centerY() + f7));
                        p59Var.setAlpha((int) (this.E * f2));
                        p59Var.draw(canvas);
                    }
                    i4++;
                }
                float centerX = rectF.centerX();
                float M2 = rectF.top - hl.M(36.0f);
                canvas.save();
                float d = this.s.d(this.r);
                if (this.r) {
                    f4 = hl.M(60.0f);
                    f3 = 1.0f;
                } else {
                    f3 = 1.0f;
                    f4 = -hl.M(30.0f);
                }
                canvas.translate(0.0f, (f3 - d) * f4);
                float S12 = hl.S1(this.r ? 1.8f : 1.3f, f3, d);
                canvas.scale(S12, S12, centerX, M2);
                hn hnVar = this.w;
                hnVar.C = (int) (d * f2);
                hnVar.s(hl.M(12.0f), hl.M(3.5f), xrb.p1(d, -1442840576));
                hnVar.o(centerX - hl.M(100.0f), rectF.top - hl.M(48.0f), centerX + hl.M(100.0f), rectF.top - hl.M(24.0f));
                hnVar.draw(canvas);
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

    public l89 getReactionsLayoutInBubble() {
        jf0 jf0Var = this.b;
        if (jf0Var instanceof fc2) {
            return ((fc2) jf0Var).O;
        }
        if (jf0Var instanceof fl1) {
            return ((fl1) jf0Var).F0;
        }
        return null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        l89 reactionsLayoutInBubble;
        if (this.b == null || this.J || (reactionsLayoutInBubble = getReactionsLayoutInBubble()) == null) {
            return false;
        }
        int action = motionEvent.getAction();
        yaa yaaVar = this.y;
        if (action == 0) {
            if (this.h.contains(motionEvent.getX(), motionEvent.getY())) {
                this.x = true;
                i89 l = reactionsLayoutInBubble.l("stars");
                if (l != null) {
                    l.X.c(true);
                }
                hl.r(yaaVar);
                hl.e3(yaaVar, ViewConfiguration.getLongPressTimeout());
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            i89 l2 = reactionsLayoutInBubble.l("stars");
            if (motionEvent.getAction() == 1) {
                d(motionEvent.getX(), motionEvent.getY(), true);
            }
            if (l2 != null) {
                l2.X.c(false);
            }
            this.x = false;
            hl.r(yaaVar);
        }
        return this.x;
    }

    public void setMessageCell(jf0 jf0Var) {
        jf0 jf0Var2 = this.b;
        if (jf0Var2 == jf0Var) {
            return;
        }
        if (jf0Var2 instanceof fc2) {
            ((fc2) jf0Var2).setScrimReaction(null);
            ((fc2) this.b).setInvalidateListener(null);
            this.b.invalidate();
        } else if (jf0Var2 instanceof fl1) {
            ((fl1) jf0Var2).setScrimReaction(null);
            ((fl1) this.b).setInvalidateListener(null);
            this.b.invalidate();
        }
        this.b = jf0Var;
        this.c = getMessageObject() == null ? 0 : getMessageObject().e1();
        jf0 jf0Var3 = this.b;
        if (jf0Var3 instanceof fc2) {
            jf0Var3.invalidate();
            ((fc2) this.b).setInvalidateListener(new fza(this, (byte) 1));
        } else if (jf0Var3 instanceof fl1) {
            jf0Var3.invalidate();
            ((fl1) this.b).setInvalidateListener(new fza(this, (byte) 1));
        }
        invalidate();
    }
}
