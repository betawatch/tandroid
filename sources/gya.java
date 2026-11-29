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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class gya extends View {
    public float E;
    public ValueAnimator F;
    public long G;
    public float H;
    public final fya I;
    public boolean J;
    public final ArrayList K;
    public final int[] L;
    public final zv1 a;
    public jg0 b;
    public int c;
    public final int[] d;
    public final int[] e;
    public final RectF f;
    public final RectF h;
    public final Paint n;
    public boolean r;
    public final mn s;
    public final io w;
    public boolean x;
    public final naa y;

    public gya(zv1 zv1Var) {
        super(zv1Var.getParentActivity());
        this.d = new int[2];
        this.e = new int[2];
        this.f = new RectF();
        this.h = new RectF();
        this.n = new Paint();
        this.s = new mn(this, 0L, 420L, r53.h);
        io ioVar = new io(false, false, false);
        this.w = ioVar;
        this.K = new ArrayList();
        this.L = new int[]{R.raw.star_reaction_effect1, R.raw.star_reaction_effect2, R.raw.star_reaction_effect3, R.raw.star_reaction_effect4, R.raw.star_reaction_effect5};
        this.a = zv1Var;
        ioVar.setCallback(this);
        ioVar.r(false, true);
        ioVar.w(hm.L(40.0f));
        ioVar.x(hm.n1("fonts/num.otf"));
        ioVar.s(hm.L(12.0f), hm.L(3.5f), 0);
        ioVar.N = hm.q.x;
        ioVar.u(-1);
        ioVar.b = 17;
        this.I = new fya(this, (byte) 0);
        this.y = new naa((Object) this, (Object) zv1Var, (byte) 24);
    }

    private s67 getMessageObject() {
        jg0 jg0Var = this.b;
        if (jg0Var instanceof bd2) {
            return ((bd2) jg0Var).getPrimaryMessageObject();
        }
        if (jg0Var instanceof dm1) {
            return ((dm1) jg0Var).getMessageObject();
        }
        return null;
    }

    public final void a() {
        String str;
        if (getMessageObject() != null) {
            s67 messageObject = getMessageObject();
            zv1 zv1Var = this.a;
            e0b v = e0b.v(zv1Var.getCurrentAccount(), false);
            long B = v.B(messageObject);
            if (!v.e || v.n(null, false, false).amount >= B) {
                return;
            }
            c0b c0bVar = e0b.v(zv1Var.getCurrentAccount(), false).B;
            if (c0bVar != null) {
                c0bVar.a();
            }
            long a = zv1Var.a();
            if (a >= 0) {
                str = nec.l(zv1Var.getMessagesController().Y1(Long.valueOf(a)));
            } else {
                TLRPC.Chat N0 = zv1Var.getMessagesController().N0(Long.valueOf(-a));
                str = N0 == null ? "" : N0.title;
            }
            new x1b(zv1Var.getParentActivity(), zv1Var.getResourceProvider(), B, 5, str, new o39((Object) this, (Object) v, (Object) messageObject, B, (byte) 6), 0L).show();
        }
    }

    public final void b(float f, fya fyaVar) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            this.F = null;
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E, f);
        this.F = ofFloat;
        ofFloat.addUpdateListener(new pia(this, (byte) 8));
        this.F.addListener(new sl4(this, f, fyaVar, (byte) 4));
        this.F.setInterpolator(r53.h);
        this.F.setDuration(320L);
        this.F.start();
    }

    public final void c() {
        this.J = true;
        hm.r(this.I);
        this.w.t("", true, true);
        this.r = false;
        invalidate();
        b(0.0f, new fya(this, (byte) 2));
    }

    public final void d(float f, float f2, boolean z) {
        ArrayList arrayList;
        if (this.b == null || this.J) {
            return;
        }
        s67 messageObject = getMessageObject();
        m79 reactionsLayoutInBubble = getReactionsLayoutInBubble();
        if (messageObject == null || reactionsLayoutInBubble == null) {
            return;
        }
        zv1 zv1Var = this.a;
        e0b v = e0b.v(zv1Var.getCurrentAccount(), false);
        while (true) {
            arrayList = this.K;
            if (arrayList.size() <= 4) {
                break;
            } else {
                ((q49) arrayList.remove(0)).x(true);
            }
        }
        y6d y6dVar = Utilities.c;
        int[] iArr = this.L;
        q49 q49Var = new q49(iArr[y6dVar.nextInt(iArr.length)], hm.L(70.0f), hm.L(70.0f));
        q49Var.M(this);
        q49Var.E(true);
        q49Var.F(0);
        q49Var.start();
        arrayList.add(q49Var);
        invalidate();
        j79 l = reactionsLayoutInBubble.l("stars");
        if (l != null) {
            l.p();
        }
        if (z) {
            try {
                performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
            e0b.v(zv1Var.getCurrentAccount(), false).c0(messageObject, this.a, 1L, true, false, null);
        }
        io ioVar = this.w;
        ioVar.a();
        ioVar.t("+" + v.B(messageObject), true, true);
        this.r = true;
        fya fyaVar = this.I;
        hm.r(fyaVar);
        hm.d3(fyaVar, 1500L);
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
        if (measuredWidth != 0 || zv1Var.getLayoutContainer() == null) {
            getLocationInWindow(iArr2);
        } else {
            zv1Var.getLayoutContainer().getLocationInWindow(iArr2);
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
        jg0 jg0Var = this.b;
        if (jg0Var instanceof bd2) {
            if (!((bd2) jg0Var).O0) {
                return;
            }
        } else if ((jg0Var instanceof dm1) && !((dm1) jg0Var).j2) {
            return;
        }
        s67 messageObject = getMessageObject();
        if ((messageObject != null ? messageObject.e1() : 0) != this.c) {
            setMessageCell(null);
            return;
        }
        m79 reactionsLayoutInBubble = getReactionsLayoutInBubble();
        if (reactionsLayoutInBubble == null) {
            setMessageCell(null);
            return;
        }
        float R1 = hm.R1(1.0f, 1.8f, this.E);
        zv1 zv1Var = this.a;
        float y = zv1Var.A0.getY() + (((zv1Var.ta == null || (zv1Var.pa && !zv1Var.qa)) && !zv1Var.nb) ? (zv1Var.Q9 - zv1Var.S9) - hm.L(4.0f) : 0.0f);
        float bottom = (zv1Var.fragmentView.getBottom() - zv1Var.A0.getBottom()) + (((zv1Var.ta == null || (zv1Var.pa && !zv1Var.qa)) && !zv1Var.nb) ? zv1Var.Za : 0);
        canvas.save();
        canvas.clipRect(0.0f, (1.0f - this.E) * y, getWidth(), ow6.B(1.0f, this.E, bottom, getHeight()));
        int[] iArr = this.e;
        getLocationInWindow(iArr);
        jg0 jg0Var2 = this.b;
        int[] iArr2 = this.d;
        jg0Var2.getLocationInWindow(iArr2);
        iArr2[1] = iArr2[1] + ((int) zv1Var.Xa);
        canvas.save();
        j79 l = reactionsLayoutInBubble.l("stars");
        RectF rectF2 = this.f;
        if (l != null) {
            f = 4.0f;
            int i2 = (iArr2[0] - iArr[0]) + reactionsLayoutInBubble.b + l.w;
            int i3 = (iArr2[1] - iArr[1]) + reactionsLayoutInBubble.c + l.x;
            float f5 = i2;
            float f6 = i3;
            z = 1;
            rectF2.set(f5, f6, i2 + l.z, i3 + l.A);
            hm.e3(rectF2, R1, (l.z * 0.1f) + f5, (l.A / 2.0f) + f6);
            Paint paint = this.n;
            paint.setColor(0);
            i = 0;
            paint.setShadowLayer(hm.L(12.0f), 0.0f, hm.L(3.0f), brb.p1(this.E, 1426063360));
            canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint);
            canvas.scale(R1, R1, (l.z * 0.1f) + f5, (l.A / 2.0f) + f6);
            num = Integer.valueOf(l.q.hashCode());
        } else {
            f = 4.0f;
            i = 0;
            z = 1;
            num = null;
        }
        canvas.translate(iArr2[i] - iArr[i], this.b.getPaddingTop() + (iArr2[z] - iArr[z]));
        jg0 jg0Var3 = this.b;
        if (jg0Var3 instanceof bd2) {
            bd2 bd2Var = (bd2) jg0Var3;
            bd2Var.setScrimReaction(null);
            bd2Var.q1(canvas, 1.0f, num);
            bd2Var.r1(canvas);
            bd2Var.setScrimReaction(num);
        } else if (jg0Var3 instanceof dm1) {
            dm1 dm1Var = (dm1) jg0Var3;
            dm1Var.setScrimReaction(null);
            dm1Var.M(canvas, z, num);
            cm1 cm1Var = dm1Var.x2;
            m79 m79Var = dm1Var.F0;
            float alpha = dm1Var.getAlpha();
            wqb wqbVar = dm1Var.h1;
            if (wqbVar != null) {
                f2 = 255.0f;
                wqbVar.b(dm1Var.v0, dm1Var.u0 + hm.L(f), dm1Var.getMeasuredWidth(), dm1Var.w0);
            } else {
                f2 = 255.0f;
                brb.q(dm1Var.v0, dm1Var.u0 + hm.L(f), dm1Var.getMeasuredWidth(), dm1Var.w0);
            }
            s67 s67Var = dm1Var.Q0;
            if (s67Var == null || !s67Var.N5()) {
                rectF = rectF2;
            } else {
                m79Var.getClass();
                m79Var.a = 1.0f;
                if (alpha < 1.0f) {
                    rectF = rectF2;
                    canvas.saveLayerAlpha(0.0f, 0.0f, dm1Var.getWidth(), dm1Var.getHeight(), (int) (alpha * f2), 31);
                } else {
                    rectF = rectF2;
                }
                m79Var.e(canvas, cm1Var.b ? cm1Var.c : 1.0f);
                if (alpha < 1.0f) {
                    canvas.restore();
                }
            }
            dm1Var.setScrimReaction(num);
            canvas.restore();
            canvas.restore();
            if (l != null) {
                RectF rectF3 = this.h;
                rectF3.set(rectF);
                rectF3.inset(-hm.L(42.0f), -hm.L(42.0f));
                int L = (int) (hm.L(90.0f) * R1);
                int i4 = i;
                while (true) {
                    ArrayList arrayList = this.K;
                    if (i4 >= arrayList.size()) {
                        break;
                    }
                    q49 q49Var = (q49) arrayList.get(i4);
                    if (q49Var.b0 >= q49Var.e[i]) {
                        arrayList.remove(i4);
                        i4--;
                    } else {
                        float f7 = L / 2.0f;
                        q49Var.setBounds((int) (((hm.L(15.0f) * R1) + rectF.left) - f7), (int) (rectF.centerY() - f7), (int) ht2.i(hm.L(15.0f), R1, rectF.left, f7), (int) (rectF.centerY() + f7));
                        q49Var.setAlpha((int) (this.E * f2));
                        q49Var.draw(canvas);
                    }
                    i4++;
                }
                float centerX = rectF.centerX();
                float L2 = rectF.top - hm.L(36.0f);
                canvas.save();
                float d = this.s.d(this.r);
                if (this.r) {
                    f4 = hm.L(60.0f);
                    f3 = 1.0f;
                } else {
                    f3 = 1.0f;
                    f4 = -hm.L(30.0f);
                }
                canvas.translate(0.0f, (f3 - d) * f4);
                float R12 = hm.R1(this.r ? 1.8f : 1.3f, f3, d);
                canvas.scale(R12, R12, centerX, L2);
                io ioVar = this.w;
                ioVar.C = (int) (d * f2);
                ioVar.s(hm.L(12.0f), hm.L(3.5f), brb.p1(d, -1442840576));
                ioVar.o(centerX - hm.L(100.0f), rectF.top - hm.L(48.0f), centerX + hm.L(100.0f), rectF.top - hm.L(24.0f));
                ioVar.draw(canvas);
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

    public m79 getReactionsLayoutInBubble() {
        jg0 jg0Var = this.b;
        if (jg0Var instanceof bd2) {
            return ((bd2) jg0Var).O;
        }
        if (jg0Var instanceof dm1) {
            return ((dm1) jg0Var).F0;
        }
        return null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        m79 reactionsLayoutInBubble;
        if (this.b == null || this.J || (reactionsLayoutInBubble = getReactionsLayoutInBubble()) == null) {
            return false;
        }
        int action = motionEvent.getAction();
        naa naaVar = this.y;
        if (action == 0) {
            if (this.h.contains(motionEvent.getX(), motionEvent.getY())) {
                this.x = true;
                j79 l = reactionsLayoutInBubble.l("stars");
                if (l != null) {
                    l.X.c(true);
                }
                hm.r(naaVar);
                hm.d3(naaVar, ViewConfiguration.getLongPressTimeout());
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            j79 l2 = reactionsLayoutInBubble.l("stars");
            if (motionEvent.getAction() == 1) {
                d(motionEvent.getX(), motionEvent.getY(), true);
            }
            if (l2 != null) {
                l2.X.c(false);
            }
            this.x = false;
            hm.r(naaVar);
        }
        return this.x;
    }

    public void setMessageCell(jg0 jg0Var) {
        jg0 jg0Var2 = this.b;
        if (jg0Var2 == jg0Var) {
            return;
        }
        if (jg0Var2 instanceof bd2) {
            ((bd2) jg0Var2).setScrimReaction(null);
            ((bd2) this.b).setInvalidateListener(null);
            this.b.invalidate();
        } else if (jg0Var2 instanceof dm1) {
            ((dm1) jg0Var2).setScrimReaction(null);
            ((dm1) this.b).setInvalidateListener(null);
            this.b.invalidate();
        }
        this.b = jg0Var;
        this.c = getMessageObject() == null ? 0 : getMessageObject().e1();
        jg0 jg0Var3 = this.b;
        if (jg0Var3 instanceof bd2) {
            jg0Var3.invalidate();
            ((bd2) this.b).setInvalidateListener(new fya(this, (byte) 1));
        } else if (jg0Var3 instanceof dm1) {
            jg0Var3.invalidate();
            ((dm1) this.b).setInvalidateListener(new fya(this, (byte) 1));
        }
        invalidate();
    }
}
