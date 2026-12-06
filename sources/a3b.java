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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class a3b extends View {
    public float E;
    public ValueAnimator F;
    public long G;
    public float H;
    public final z2b I;
    public boolean J;
    public final ArrayList K;
    public final int[] L;
    public final gw1 a;
    public mg0 b;
    public int c;
    public final int[] d;
    public final int[] e;
    public final RectF f;
    public final RectF h;
    public final Paint n;
    public boolean r;
    public final zm s;
    public final zn w;
    public boolean x;
    public final yza y;

    public a3b(gw1 gw1Var) {
        super(gw1Var.getParentActivity());
        this.d = new int[2];
        this.e = new int[2];
        this.f = new RectF();
        this.h = new RectF();
        this.n = new Paint();
        this.s = new zm(this, 0L, 420L, n63.h);
        zn znVar = new zn(false, false, false);
        this.w = znVar;
        this.K = new ArrayList();
        this.L = new int[]{R.raw.star_reaction_effect1, R.raw.star_reaction_effect2, R.raw.star_reaction_effect3, R.raw.star_reaction_effect4, R.raw.star_reaction_effect5};
        this.a = gw1Var;
        znVar.setCallback(this);
        znVar.r(false, true);
        znVar.w(ul.M(40.0f));
        znVar.x(ul.p1("fonts/num.otf"));
        znVar.s(ul.M(12.0f), ul.M(3.5f), 0);
        znVar.N = ul.q.x;
        znVar.u(-1);
        znVar.b = 17;
        this.I = new z2b(this, (byte) 0);
        this.y = new yza((Object) this, (Object) gw1Var, (byte) 9);
    }

    private k97 getMessageObject() {
        mg0 mg0Var = this.b;
        if (mg0Var instanceof qd2) {
            return ((qd2) mg0Var).getPrimaryMessageObject();
        }
        if (mg0Var instanceof km1) {
            return ((km1) mg0Var).getMessageObject();
        }
        return null;
    }

    public final void a() {
        String str;
        if (getMessageObject() != null) {
            k97 messageObject = getMessageObject();
            gw1 gw1Var = this.a;
            x4b v = x4b.v(gw1Var.getCurrentAccount(), false);
            long B = v.B(messageObject);
            if (!v.e || v.n(null, false, false).amount >= B) {
                return;
            }
            v4b v4bVar = x4b.v(gw1Var.getCurrentAccount(), false).B;
            if (v4bVar != null) {
                v4bVar.a();
            }
            long a = gw1Var.a();
            if (a >= 0) {
                str = ijc.l(gw1Var.getMessagesController().X1(Long.valueOf(a)));
            } else {
                TLRPC.Chat M0 = gw1Var.getMessagesController().M0(Long.valueOf(-a));
                str = M0 == null ? "" : M0.title;
            }
            new q6b(gw1Var.getParentActivity(), gw1Var.getResourceProvider(), B, 5, str, new b89((Object) this, (Object) v, (Object) messageObject, B, (byte) 6), 0L).show();
        }
    }

    public final void b(float f, z2b z2bVar) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            this.F = null;
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E, f);
        this.F = ofFloat;
        ofFloat.addUpdateListener(new dba(this, (byte) 14));
        this.F.addListener(new rn4(this, f, z2bVar, (byte) 4));
        this.F.setInterpolator(n63.h);
        this.F.setDuration(320L);
        this.F.start();
    }

    public final void c() {
        this.J = true;
        ul.r(this.I);
        this.w.t("", true, true);
        this.r = false;
        invalidate();
        b(0.0f, new z2b(this, (byte) 2));
    }

    public final void d(float f, float f2, boolean z) {
        ArrayList arrayList;
        if (this.b == null || this.J) {
            return;
        }
        k97 messageObject = getMessageObject();
        xb9 reactionsLayoutInBubble = getReactionsLayoutInBubble();
        if (messageObject == null || reactionsLayoutInBubble == null) {
            return;
        }
        gw1 gw1Var = this.a;
        x4b v = x4b.v(gw1Var.getCurrentAccount(), false);
        while (true) {
            arrayList = this.K;
            if (arrayList.size() <= 4) {
                break;
            } else {
                ((d99) arrayList.remove(0)).y(true);
            }
        }
        bcd bcdVar = Utilities.c;
        int[] iArr = this.L;
        d99 d99Var = new d99(iArr[bcdVar.nextInt(iArr.length)], ul.M(70.0f), ul.M(70.0f));
        d99Var.N(this);
        d99Var.F(true);
        d99Var.G(0);
        d99Var.start();
        arrayList.add(d99Var);
        invalidate();
        ub9 l = reactionsLayoutInBubble.l("stars");
        if (l != null) {
            l.p();
        }
        if (z) {
            try {
                performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
            x4b.v(gw1Var.getCurrentAccount(), false).c0(messageObject, this.a, 1L, true, false, null);
        }
        zn znVar = this.w;
        znVar.a();
        znVar.t("+" + v.B(messageObject), true, true);
        this.r = true;
        z2b z2bVar = this.I;
        ul.r(z2bVar);
        ul.f3(z2bVar, 1500L);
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
        if (measuredWidth != 0 || gw1Var.getLayoutContainer() == null) {
            getLocationInWindow(iArr2);
        } else {
            gw1Var.getLayoutContainer().getLocationInWindow(iArr2);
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
        mg0 mg0Var = this.b;
        if (mg0Var instanceof qd2) {
            if (!((qd2) mg0Var).N0) {
                return;
            }
        } else if ((mg0Var instanceof km1) && !((km1) mg0Var).i2) {
            return;
        }
        k97 messageObject = getMessageObject();
        if ((messageObject != null ? messageObject.f1() : 0) != this.c) {
            setMessageCell(null);
            return;
        }
        xb9 reactionsLayoutInBubble = getReactionsLayoutInBubble();
        if (reactionsLayoutInBubble == null) {
            setMessageCell(null);
            return;
        }
        float T1 = ul.T1(1.0f, 1.8f, this.E);
        gw1 gw1Var = this.a;
        float y = gw1Var.A0.getY() + (((gw1Var.ua == null || (gw1Var.qa && !gw1Var.ra)) && !gw1Var.ob) ? (gw1Var.R9 - gw1Var.T9) - ul.M(4.0f) : 0.0f);
        float bottom = (gw1Var.fragmentView.getBottom() - gw1Var.A0.getBottom()) + (((gw1Var.ua == null || (gw1Var.qa && !gw1Var.ra)) && !gw1Var.ob) ? gw1Var.ab : 0);
        canvas.save();
        canvas.clipRect(0.0f, (1.0f - this.E) * y, getWidth(), ez6.B(1.0f, this.E, bottom, getHeight()));
        int[] iArr = this.e;
        getLocationInWindow(iArr);
        mg0 mg0Var2 = this.b;
        int[] iArr2 = this.d;
        mg0Var2.getLocationInWindow(iArr2);
        iArr2[1] = iArr2[1] + ((int) gw1Var.Ya);
        canvas.save();
        ub9 l = reactionsLayoutInBubble.l("stars");
        RectF rectF2 = this.f;
        if (l != null) {
            f = 4.0f;
            int i2 = (iArr2[0] - iArr[0]) + reactionsLayoutInBubble.b + l.w;
            int i3 = (iArr2[1] - iArr[1]) + reactionsLayoutInBubble.c + l.x;
            float f5 = i2;
            float f6 = i3;
            z = 1;
            rectF2.set(f5, f6, i2 + l.z, i3 + l.A);
            ul.g3(rectF2, T1, (l.z * 0.1f) + f5, (l.A / 2.0f) + f6);
            Paint paint = this.n;
            paint.setColor(0);
            i = 0;
            paint.setShadowLayer(ul.M(12.0f), 0.0f, ul.M(3.0f), svb.r1(this.E, 1426063360));
            canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint);
            canvas.scale(T1, T1, (l.z * 0.1f) + f5, (l.A / 2.0f) + f6);
            num = Integer.valueOf(l.q.hashCode());
        } else {
            f = 4.0f;
            i = 0;
            z = 1;
            num = null;
        }
        canvas.translate(iArr2[i] - iArr[i], this.b.getPaddingTop() + (iArr2[z] - iArr[z]));
        mg0 mg0Var3 = this.b;
        if (mg0Var3 instanceof qd2) {
            qd2 qd2Var = (qd2) mg0Var3;
            qd2Var.setScrimReaction(null);
            qd2Var.p1(canvas, 1.0f, num);
            qd2Var.q1(canvas);
            qd2Var.setScrimReaction(num);
        } else if (mg0Var3 instanceof km1) {
            km1 km1Var = (km1) mg0Var3;
            km1Var.setScrimReaction(null);
            km1Var.M(canvas, z, num);
            jm1 jm1Var = km1Var.w2;
            xb9 xb9Var = km1Var.E0;
            float alpha = km1Var.getAlpha();
            nvb nvbVar = km1Var.g1;
            if (nvbVar != null) {
                f2 = 255.0f;
                nvbVar.c(km1Var.u0, km1Var.t0 + ul.M(f), km1Var.getMeasuredWidth(), km1Var.v0);
            } else {
                f2 = 255.0f;
                svb.q(km1Var.u0, km1Var.t0 + ul.M(f), km1Var.getMeasuredWidth(), km1Var.v0);
            }
            k97 k97Var = km1Var.P0;
            if (k97Var == null || !k97Var.P5()) {
                rectF = rectF2;
            } else {
                xb9Var.getClass();
                xb9Var.a = 1.0f;
                if (alpha < 1.0f) {
                    rectF = rectF2;
                    canvas.saveLayerAlpha(0.0f, 0.0f, km1Var.getWidth(), km1Var.getHeight(), (int) (alpha * f2), 31);
                } else {
                    rectF = rectF2;
                }
                xb9Var.e(canvas, jm1Var.b ? jm1Var.c : 1.0f);
                if (alpha < 1.0f) {
                    canvas.restore();
                }
            }
            km1Var.setScrimReaction(num);
            canvas.restore();
            canvas.restore();
            if (l != null) {
                RectF rectF3 = this.h;
                rectF3.set(rectF);
                rectF3.inset(-ul.M(42.0f), -ul.M(42.0f));
                int M = (int) (ul.M(90.0f) * T1);
                int i4 = i;
                while (true) {
                    ArrayList arrayList = this.K;
                    if (i4 >= arrayList.size()) {
                        break;
                    }
                    d99 d99Var = (d99) arrayList.get(i4);
                    if (d99Var.b0 >= d99Var.e[i]) {
                        arrayList.remove(i4);
                        i4--;
                    } else {
                        float f7 = M / 2.0f;
                        d99Var.setBounds((int) (((ul.M(15.0f) * T1) + rectF.left) - f7), (int) (rectF.centerY() - f7), (int) gu2.g(ul.M(15.0f), T1, rectF.left, f7), (int) (rectF.centerY() + f7));
                        d99Var.setAlpha((int) (this.E * f2));
                        d99Var.draw(canvas);
                    }
                    i4++;
                }
                float centerX = rectF.centerX();
                float M2 = rectF.top - ul.M(36.0f);
                canvas.save();
                float d = this.s.d(this.r);
                if (this.r) {
                    f4 = ul.M(60.0f);
                    f3 = 1.0f;
                } else {
                    f3 = 1.0f;
                    f4 = -ul.M(30.0f);
                }
                canvas.translate(0.0f, (f3 - d) * f4);
                float T12 = ul.T1(this.r ? 1.8f : 1.3f, f3, d);
                canvas.scale(T12, T12, centerX, M2);
                zn znVar = this.w;
                znVar.C = (int) (d * f2);
                znVar.s(ul.M(12.0f), ul.M(3.5f), svb.r1(d, -1442840576));
                znVar.o(centerX - ul.M(100.0f), rectF.top - ul.M(48.0f), centerX + ul.M(100.0f), rectF.top - ul.M(24.0f));
                znVar.draw(canvas);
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

    public xb9 getReactionsLayoutInBubble() {
        mg0 mg0Var = this.b;
        if (mg0Var instanceof qd2) {
            return ((qd2) mg0Var).N;
        }
        if (mg0Var instanceof km1) {
            return ((km1) mg0Var).E0;
        }
        return null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        xb9 reactionsLayoutInBubble;
        if (this.b == null || this.J || (reactionsLayoutInBubble = getReactionsLayoutInBubble()) == null) {
            return false;
        }
        int action = motionEvent.getAction();
        yza yzaVar = this.y;
        if (action == 0) {
            if (this.h.contains(motionEvent.getX(), motionEvent.getY())) {
                this.x = true;
                ub9 l = reactionsLayoutInBubble.l("stars");
                if (l != null) {
                    l.X.c(true);
                }
                ul.r(yzaVar);
                ul.f3(yzaVar, ViewConfiguration.getLongPressTimeout());
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            ub9 l2 = reactionsLayoutInBubble.l("stars");
            if (motionEvent.getAction() == 1) {
                d(motionEvent.getX(), motionEvent.getY(), true);
            }
            if (l2 != null) {
                l2.X.c(false);
            }
            this.x = false;
            ul.r(yzaVar);
        }
        return this.x;
    }

    public void setMessageCell(mg0 mg0Var) {
        mg0 mg0Var2 = this.b;
        if (mg0Var2 == mg0Var) {
            return;
        }
        if (mg0Var2 instanceof qd2) {
            ((qd2) mg0Var2).setScrimReaction(null);
            ((qd2) this.b).setInvalidateListener(null);
            this.b.invalidate();
        } else if (mg0Var2 instanceof km1) {
            ((km1) mg0Var2).setScrimReaction(null);
            ((km1) this.b).setInvalidateListener(null);
            this.b.invalidate();
        }
        this.b = mg0Var;
        this.c = getMessageObject() == null ? 0 : getMessageObject().f1();
        mg0 mg0Var3 = this.b;
        if (mg0Var3 instanceof qd2) {
            mg0Var3.invalidate();
            ((qd2) this.b).setInvalidateListener(new z2b(this, (byte) 1));
        } else if (mg0Var3 instanceof km1) {
            mg0Var3.invalidate();
            ((km1) this.b).setInvalidateListener(new z2b(this, (byte) 1));
        }
        invalidate();
    }
}
