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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class k0b extends View {
    public float E;
    public ValueAnimator F;
    public long G;
    public float H;
    public final j0b I;
    public boolean J;
    public final ArrayList K;
    public final int[] L;
    public final ov1 a;
    public tf0 b;
    public int c;
    public final int[] d;
    public final int[] e;
    public final RectF f;
    public final RectF h;
    public final Paint n;
    public boolean r;
    public final lm s;
    public final gn w;
    public boolean x;
    public final bca y;

    public k0b(ov1 ov1Var) {
        super(ov1Var.getParentActivity());
        this.d = new int[2];
        this.e = new int[2];
        this.f = new RectF();
        this.h = new RectF();
        this.n = new Paint();
        this.s = new lm(this, 0L, 420L, q53.h);
        gn gnVar = new gn(false, false, false);
        this.w = gnVar;
        this.K = new ArrayList();
        this.L = new int[]{R.raw.star_reaction_effect1, R.raw.star_reaction_effect2, R.raw.star_reaction_effect3, R.raw.star_reaction_effect4, R.raw.star_reaction_effect5};
        this.a = ov1Var;
        gnVar.setCallback(this);
        gnVar.r(false, true);
        gnVar.w(gl.M(40.0f));
        gnVar.x(gl.o1("fonts/num.otf"));
        gnVar.s(gl.M(12.0f), gl.M(3.5f), 0);
        gnVar.N = gl.q.x;
        gnVar.u(-1);
        gnVar.b = 17;
        this.I = new j0b(this, (byte) 0);
        this.y = new bca((Object) this, (Object) ov1Var, (byte) 27);
    }

    private a87 getMessageObject() {
        tf0 tf0Var = this.b;
        if (tf0Var instanceof yc2) {
            return ((yc2) tf0Var).getPrimaryMessageObject();
        }
        if (tf0Var instanceof rl1) {
            return ((rl1) tf0Var).getMessageObject();
        }
        return null;
    }

    public final void a() {
        String str;
        if (getMessageObject() != null) {
            a87 messageObject = getMessageObject();
            ov1 ov1Var = this.a;
            i2b v = i2b.v(ov1Var.getCurrentAccount(), false);
            long B = v.B(messageObject);
            if (!v.e || v.n(null, false, false).amount >= B) {
                return;
            }
            g2b g2bVar = i2b.v(ov1Var.getCurrentAccount(), false).B;
            if (g2bVar != null) {
                g2bVar.a();
            }
            long a = ov1Var.a();
            if (a >= 0) {
                str = ogc.l(ov1Var.getMessagesController().X1(Long.valueOf(a)));
            } else {
                TLRPC.Chat M0 = ov1Var.getMessagesController().M0(Long.valueOf(-a));
                str = M0 == null ? "" : M0.title;
            }
            new b4b(ov1Var.getParentActivity(), ov1Var.getResourceProvider(), B, 5, str, new p59((Object) this, (Object) v, (Object) messageObject, B, (byte) 6), 0L).show();
        }
    }

    public final void b(float f, j0b j0bVar) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            this.F = null;
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E, f);
        this.F = ofFloat;
        ofFloat.addUpdateListener(new mia(this, (byte) 10));
        this.F.addListener(new nm4(this, f, j0bVar, (byte) 4));
        this.F.setInterpolator(q53.h);
        this.F.setDuration(320L);
        this.F.start();
    }

    public final void c() {
        this.J = true;
        gl.r(this.I);
        this.w.t("", true, true);
        this.r = false;
        invalidate();
        b(0.0f, new j0b(this, (byte) 2));
    }

    public final void d(float f, float f2, boolean z) {
        ArrayList arrayList;
        if (this.b == null || this.J) {
            return;
        }
        a87 messageObject = getMessageObject();
        n99 reactionsLayoutInBubble = getReactionsLayoutInBubble();
        if (messageObject == null || reactionsLayoutInBubble == null) {
            return;
        }
        ov1 ov1Var = this.a;
        i2b v = i2b.v(ov1Var.getCurrentAccount(), false);
        while (true) {
            arrayList = this.K;
            if (arrayList.size() <= 4) {
                break;
            } else {
                ((r69) arrayList.remove(0)).x(true);
            }
        }
        h9d h9dVar = Utilities.c;
        int[] iArr = this.L;
        r69 r69Var = new r69(iArr[h9dVar.nextInt(iArr.length)], gl.M(70.0f), gl.M(70.0f));
        r69Var.M(this);
        r69Var.E(true);
        r69Var.F(0);
        r69Var.start();
        arrayList.add(r69Var);
        invalidate();
        k99 l = reactionsLayoutInBubble.l("stars");
        if (l != null) {
            l.p();
        }
        if (z) {
            try {
                performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
            i2b.v(ov1Var.getCurrentAccount(), false).c0(messageObject, this.a, 1L, true, false, null);
        }
        gn gnVar = this.w;
        gnVar.a();
        gnVar.t("+" + v.B(messageObject), true, true);
        this.r = true;
        j0b j0bVar = this.I;
        gl.r(j0bVar);
        gl.e3(j0bVar, 1500L);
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
        if (measuredWidth != 0 || ov1Var.getLayoutContainer() == null) {
            getLocationInWindow(iArr2);
        } else {
            ov1Var.getLayoutContainer().getLocationInWindow(iArr2);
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
        tf0 tf0Var = this.b;
        if (tf0Var instanceof yc2) {
            if (!((yc2) tf0Var).O0) {
                return;
            }
        } else if ((tf0Var instanceof rl1) && !((rl1) tf0Var).j2) {
            return;
        }
        a87 messageObject = getMessageObject();
        if ((messageObject != null ? messageObject.e1() : 0) != this.c) {
            setMessageCell(null);
            return;
        }
        n99 reactionsLayoutInBubble = getReactionsLayoutInBubble();
        if (reactionsLayoutInBubble == null) {
            setMessageCell(null);
            return;
        }
        float S1 = gl.S1(1.0f, 1.8f, this.E);
        ov1 ov1Var = this.a;
        float y = ov1Var.A0.getY() + (((ov1Var.ua == null || (ov1Var.qa && !ov1Var.ra)) && !ov1Var.ob) ? (ov1Var.R9 - ov1Var.T9) - gl.M(4.0f) : 0.0f);
        float bottom = (ov1Var.fragmentView.getBottom() - ov1Var.A0.getBottom()) + (((ov1Var.ua == null || (ov1Var.qa && !ov1Var.ra)) && !ov1Var.ob) ? ov1Var.ab : 0);
        canvas.save();
        canvas.clipRect(0.0f, (1.0f - this.E) * y, getWidth(), sw6.B(1.0f, this.E, bottom, getHeight()));
        int[] iArr = this.e;
        getLocationInWindow(iArr);
        tf0 tf0Var2 = this.b;
        int[] iArr2 = this.d;
        tf0Var2.getLocationInWindow(iArr2);
        iArr2[1] = iArr2[1] + ((int) ov1Var.Ya);
        canvas.save();
        k99 l = reactionsLayoutInBubble.l("stars");
        RectF rectF2 = this.f;
        if (l != null) {
            f = 4.0f;
            int i2 = (iArr2[0] - iArr[0]) + reactionsLayoutInBubble.b + l.w;
            int i3 = (iArr2[1] - iArr[1]) + reactionsLayoutInBubble.c + l.x;
            float f5 = i2;
            float f6 = i3;
            z = 1;
            rectF2.set(f5, f6, i2 + l.z, i3 + l.A);
            gl.f3(rectF2, S1, (l.z * 0.1f) + f5, (l.A / 2.0f) + f6);
            Paint paint = this.n;
            paint.setColor(0);
            i = 0;
            paint.setShadowLayer(gl.M(12.0f), 0.0f, gl.M(3.0f), ctb.p1(this.E, 1426063360));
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
        tf0 tf0Var3 = this.b;
        if (tf0Var3 instanceof yc2) {
            yc2 yc2Var = (yc2) tf0Var3;
            yc2Var.setScrimReaction(null);
            yc2Var.q1(canvas, 1.0f, num);
            yc2Var.r1(canvas);
            yc2Var.setScrimReaction(num);
        } else if (tf0Var3 instanceof rl1) {
            rl1 rl1Var = (rl1) tf0Var3;
            rl1Var.setScrimReaction(null);
            rl1Var.K(canvas, z, num);
            ql1 ql1Var = rl1Var.x2;
            n99 n99Var = rl1Var.F0;
            float alpha = rl1Var.getAlpha();
            ysb ysbVar = rl1Var.h1;
            if (ysbVar != null) {
                f2 = 255.0f;
                ysbVar.c(rl1Var.v0, rl1Var.u0 + gl.M(f), rl1Var.getMeasuredWidth(), rl1Var.w0);
            } else {
                f2 = 255.0f;
                ctb.q(rl1Var.v0, rl1Var.u0 + gl.M(f), rl1Var.getMeasuredWidth(), rl1Var.w0);
            }
            a87 a87Var = rl1Var.Q0;
            if (a87Var == null || !a87Var.N5()) {
                rectF = rectF2;
            } else {
                n99Var.getClass();
                n99Var.a = 1.0f;
                if (alpha < 1.0f) {
                    rectF = rectF2;
                    canvas.saveLayerAlpha(0.0f, 0.0f, rl1Var.getWidth(), rl1Var.getHeight(), (int) (alpha * f2), 31);
                } else {
                    rectF = rectF2;
                }
                n99Var.e(canvas, ql1Var.b ? ql1Var.c : 1.0f);
                if (alpha < 1.0f) {
                    canvas.restore();
                }
            }
            rl1Var.setScrimReaction(num);
            canvas.restore();
            canvas.restore();
            if (l != null) {
                RectF rectF3 = this.h;
                rectF3.set(rectF);
                rectF3.inset(-gl.M(42.0f), -gl.M(42.0f));
                int M = (int) (gl.M(90.0f) * S1);
                int i4 = i;
                while (true) {
                    ArrayList arrayList = this.K;
                    if (i4 >= arrayList.size()) {
                        break;
                    }
                    r69 r69Var = (r69) arrayList.get(i4);
                    if (r69Var.b0 >= r69Var.e[i]) {
                        arrayList.remove(i4);
                        i4--;
                    } else {
                        float f7 = M / 2.0f;
                        r69Var.setBounds((int) (((gl.M(15.0f) * S1) + rectF.left) - f7), (int) (rectF.centerY() - f7), (int) et2.i(gl.M(15.0f), S1, rectF.left, f7), (int) (rectF.centerY() + f7));
                        r69Var.setAlpha((int) (this.E * f2));
                        r69Var.draw(canvas);
                    }
                    i4++;
                }
                float centerX = rectF.centerX();
                float M2 = rectF.top - gl.M(36.0f);
                canvas.save();
                float d = this.s.d(this.r);
                if (this.r) {
                    f4 = gl.M(60.0f);
                    f3 = 1.0f;
                } else {
                    f3 = 1.0f;
                    f4 = -gl.M(30.0f);
                }
                canvas.translate(0.0f, (f3 - d) * f4);
                float S12 = gl.S1(this.r ? 1.8f : 1.3f, f3, d);
                canvas.scale(S12, S12, centerX, M2);
                gn gnVar = this.w;
                gnVar.C = (int) (d * f2);
                gnVar.s(gl.M(12.0f), gl.M(3.5f), ctb.p1(d, -1442840576));
                gnVar.o(centerX - gl.M(100.0f), rectF.top - gl.M(48.0f), centerX + gl.M(100.0f), rectF.top - gl.M(24.0f));
                gnVar.draw(canvas);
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

    public n99 getReactionsLayoutInBubble() {
        tf0 tf0Var = this.b;
        if (tf0Var instanceof yc2) {
            return ((yc2) tf0Var).O;
        }
        if (tf0Var instanceof rl1) {
            return ((rl1) tf0Var).F0;
        }
        return null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        n99 reactionsLayoutInBubble;
        if (this.b == null || this.J || (reactionsLayoutInBubble = getReactionsLayoutInBubble()) == null) {
            return false;
        }
        int action = motionEvent.getAction();
        bca bcaVar = this.y;
        if (action == 0) {
            if (this.h.contains(motionEvent.getX(), motionEvent.getY())) {
                this.x = true;
                k99 l = reactionsLayoutInBubble.l("stars");
                if (l != null) {
                    l.X.c(true);
                }
                gl.r(bcaVar);
                gl.e3(bcaVar, ViewConfiguration.getLongPressTimeout());
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            k99 l2 = reactionsLayoutInBubble.l("stars");
            if (motionEvent.getAction() == 1) {
                d(motionEvent.getX(), motionEvent.getY(), true);
            }
            if (l2 != null) {
                l2.X.c(false);
            }
            this.x = false;
            gl.r(bcaVar);
        }
        return this.x;
    }

    public void setMessageCell(tf0 tf0Var) {
        tf0 tf0Var2 = this.b;
        if (tf0Var2 == tf0Var) {
            return;
        }
        if (tf0Var2 instanceof yc2) {
            ((yc2) tf0Var2).setScrimReaction(null);
            ((yc2) this.b).setInvalidateListener(null);
            this.b.invalidate();
        } else if (tf0Var2 instanceof rl1) {
            ((rl1) tf0Var2).setScrimReaction(null);
            ((rl1) this.b).setInvalidateListener(null);
            this.b.invalidate();
        }
        this.b = tf0Var;
        this.c = getMessageObject() == null ? 0 : getMessageObject().e1();
        tf0 tf0Var3 = this.b;
        if (tf0Var3 instanceof yc2) {
            tf0Var3.invalidate();
            ((yc2) this.b).setInvalidateListener(new j0b(this, (byte) 1));
        } else if (tf0Var3 instanceof rl1) {
            tf0Var3.invalidate();
            ((rl1) this.b).setInvalidateListener(new j0b(this, (byte) 1));
        }
        invalidate();
    }
}
