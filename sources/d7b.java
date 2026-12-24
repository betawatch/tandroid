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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class d7b extends View {
    public float E;
    public ValueAnimator F;
    public long G;
    public float H;
    public final b7b I;
    public boolean J;
    public final ArrayList K;
    public final int[] L;
    public final zv1 a;
    public rg0 b;
    public int c;
    public final int[] d;
    public final int[] e;
    public final RectF f;
    public final RectF h;
    public final Paint n;
    public boolean r;
    public final gn s;
    public final io w;
    public boolean x;
    public final c7b y;

    public d7b(zv1 zv1Var) {
        super(zv1Var.getParentActivity());
        this.d = new int[2];
        this.e = new int[2];
        this.f = new RectF();
        this.h = new RectF();
        this.n = new Paint();
        this.s = new gn(this, 0L, 420L, a73.h);
        io ioVar = new io(false, false, false);
        this.w = ioVar;
        this.K = new ArrayList();
        this.L = new int[]{R.raw.star_reaction_effect1, R.raw.star_reaction_effect2, R.raw.star_reaction_effect3, R.raw.star_reaction_effect4, R.raw.star_reaction_effect5};
        this.a = zv1Var;
        ioVar.setCallback(this);
        ioVar.r(false, true);
        ioVar.w(bm.M(40.0f));
        ioVar.x(bm.r1("fonts/num.otf"));
        ioVar.s(bm.M(12.0f), bm.M(3.5f), 0);
        ioVar.N = bm.q.x;
        ioVar.u(-1);
        ioVar.b = 17;
        this.I = new b7b(this, (byte) 0);
        this.y = new c7b((Object) this, (Object) zv1Var, (byte) 0);
    }

    private fc7 getMessageObject() {
        rg0 rg0Var = this.b;
        if (rg0Var instanceof yd2) {
            return ((yd2) rg0Var).getPrimaryMessageObject();
        }
        if (rg0Var instanceof im1) {
            return ((im1) rg0Var).getMessageObject();
        }
        return null;
    }

    public final void a() {
        String str;
        if (getMessageObject() != null) {
            fc7 messageObject = getMessageObject();
            zv1 zv1Var = this.a;
            a9b v = a9b.v(zv1Var.getCurrentAccount(), false);
            long B = v.B(messageObject);
            if (!v.e || v.n(null, false, false).amount >= B) {
                return;
            }
            y8b y8bVar = a9b.v(zv1Var.getCurrentAccount(), false).B;
            if (y8bVar != null) {
                y8bVar.a();
            }
            long a = zv1Var.a();
            if (a >= 0) {
                str = moc.l(zv1Var.getMessagesController().Z1(Long.valueOf(a)));
            } else {
                TLRPC.Chat M0 = zv1Var.getMessagesController().M0(Long.valueOf(-a));
                str = M0 == null ? "" : M0.title;
            }
            new uab(zv1Var.getParentActivity(), zv1Var.getResourceProvider(), B, 5, str, new zb9((Object) this, (Object) v, (Object) messageObject, B, (byte) 6), 0L).show();
        }
    }

    public final void b(float f, b7b b7bVar) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            this.F = null;
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E, f);
        this.F = ofFloat;
        ofFloat.addUpdateListener(new bca(this, (byte) 17));
        this.F.addListener(new ko4(this, f, b7bVar, (byte) 4));
        this.F.setInterpolator(a73.h);
        this.F.setDuration(320L);
        this.F.start();
    }

    public final void c() {
        this.J = true;
        bm.r(this.I);
        this.w.t("", true, true);
        this.r = false;
        invalidate();
        b(0.0f, new b7b(this, (byte) 2));
    }

    public final void d(float f, float f2, boolean z) {
        ArrayList arrayList;
        if (this.b == null || this.J) {
            return;
        }
        fc7 messageObject = getMessageObject();
        wf9 reactionsLayoutInBubble = getReactionsLayoutInBubble();
        if (messageObject == null || reactionsLayoutInBubble == null) {
            return;
        }
        zv1 zv1Var = this.a;
        a9b v = a9b.v(zv1Var.getCurrentAccount(), false);
        while (true) {
            arrayList = this.K;
            if (arrayList.size() <= 4) {
                break;
            } else {
                ((cd9) arrayList.remove(0)).y(true);
            }
        }
        cid cidVar = Utilities.c;
        int[] iArr = this.L;
        cd9 cd9Var = new cd9(iArr[cidVar.nextInt(iArr.length)], bm.M(70.0f), bm.M(70.0f));
        cd9Var.N(this);
        cd9Var.F(true);
        cd9Var.G(0);
        cd9Var.start();
        arrayList.add(cd9Var);
        invalidate();
        tf9 l = reactionsLayoutInBubble.l("stars");
        if (l != null) {
            l.q();
        }
        if (z) {
            try {
                performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
            a9b.v(zv1Var.getCurrentAccount(), false).c0(messageObject, this.a, 1L, true, false, null);
        }
        io ioVar = this.w;
        ioVar.a();
        ioVar.t("+" + v.B(messageObject), true, true);
        this.r = true;
        b7b b7bVar = this.I;
        bm.r(b7bVar);
        bm.h3(b7bVar, 1500L);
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
        LaunchActivity.b0(iArr2[0] + f, iArr2[1] + f2, Utilities.i(this.H, 0.9f, 0.3f));
        this.H = 0.0f;
        this.G = currentTimeMillis;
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
        rg0 rg0Var = this.b;
        if (rg0Var instanceof yd2) {
            if (!((yd2) rg0Var).O0) {
                return;
            }
        } else if ((rg0Var instanceof im1) && !((im1) rg0Var).p0) {
            return;
        }
        fc7 messageObject = getMessageObject();
        if ((messageObject != null ? messageObject.i1() : 0) != this.c) {
            setMessageCell(null);
            return;
        }
        wf9 reactionsLayoutInBubble = getReactionsLayoutInBubble();
        if (reactionsLayoutInBubble == null) {
            setMessageCell(null);
            return;
        }
        float V1 = bm.V1(1.0f, 1.8f, this.E);
        zv1 zv1Var = this.a;
        float y = zv1Var.B0.getY() + (((zv1Var.za == null || (zv1Var.va && !zv1Var.wa)) && !zv1Var.tb) ? (zv1Var.T9 - zv1Var.V9) - bm.M(4.0f) : 0.0f);
        float bottom = (zv1Var.fragmentView.getBottom() - zv1Var.B0.getBottom()) + (((zv1Var.za == null || (zv1Var.va && !zv1Var.wa)) && !zv1Var.tb) ? zv1Var.fb : 0);
        canvas.save();
        canvas.clipRect(0.0f, (1.0f - this.E) * y, getWidth(), j47.z(1.0f, this.E, bottom, getHeight()));
        int[] iArr = this.e;
        getLocationInWindow(iArr);
        rg0 rg0Var2 = this.b;
        int[] iArr2 = this.d;
        rg0Var2.getLocationInWindow(iArr2);
        iArr2[1] = iArr2[1] + ((int) zv1Var.db);
        canvas.save();
        tf9 l = reactionsLayoutInBubble.l("stars");
        RectF rectF = this.f;
        if (l != null) {
            int i = (iArr2[0] - iArr[0]) + reactionsLayoutInBubble.b + l.w;
            f = 12.0f;
            float f5 = i;
            f2 = 2.0f;
            float f6 = (iArr2[1] - iArr[1]) + reactionsLayoutInBubble.c + l.x;
            r19 = 1;
            rectF.set(f5, f6, i + l.z, r2 + l.A);
            bm.i3(rectF, V1, (l.z * 0.1f) + f5, (l.A / 2.0f) + f6);
            Paint paint = this.n;
            paint.setColor(0);
            z = 0;
            paint.setShadowLayer(bm.M(12.0f), 0.0f, bm.M(3.0f), p0c.p1(this.E, 1426063360));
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
        rg0 rg0Var3 = this.b;
        if (rg0Var3 instanceof yd2) {
            yd2 yd2Var = (yd2) rg0Var3;
            yd2Var.setScrimReaction(null);
            yd2Var.q1(canvas, 1.0f, num);
            yd2Var.r1(canvas);
            yd2Var.setScrimReaction(num);
        } else if (rg0Var3 instanceof im1) {
            im1 im1Var = (im1) rg0Var3;
            im1Var.setScrimReaction(null);
            boolean z2 = r19;
            im1Var.M(canvas, z2, z, num);
            im1Var.M(canvas, z2, z2, null);
            im1Var.setScrimReaction(num);
        }
        canvas.restore();
        canvas.restore();
        if (l != null) {
            RectF rectF2 = this.h;
            rectF2.set(rectF);
            rectF2.inset(-bm.M(42.0f), -bm.M(42.0f));
            int M = (int) (bm.M(90.0f) * V1);
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.K;
                if (i2 >= arrayList.size()) {
                    break;
                }
                cd9 cd9Var = (cd9) arrayList.get(i2);
                if (cd9Var.b0 >= cd9Var.e[0]) {
                    arrayList.remove(i2);
                    i2--;
                } else {
                    float f7 = M / f2;
                    cd9Var.setBounds((int) (((bm.M(15.0f) * V1) + rectF.left) - f7), (int) (rectF.centerY() - f7), (int) xu2.f(bm.M(15.0f), V1, rectF.left, f7), (int) (rectF.centerY() + f7));
                    cd9Var.setAlpha((int) (this.E * 255.0f));
                    cd9Var.draw(canvas);
                }
                i2++;
            }
            float centerX = rectF.centerX();
            float M2 = rectF.top - bm.M(36.0f);
            canvas.save();
            float e = this.s.e(this.r);
            if (this.r) {
                f4 = bm.M(60.0f);
                f3 = 1.0f;
            } else {
                f3 = 1.0f;
                f4 = -bm.M(30.0f);
            }
            canvas.translate(0.0f, (f3 - e) * f4);
            float V12 = bm.V1(this.r ? 1.8f : 1.3f, f3, e);
            canvas.scale(V12, V12, centerX, M2);
            io ioVar = this.w;
            ioVar.C = (int) (255.0f * e);
            ioVar.s(bm.M(f), bm.M(3.5f), p0c.p1(e, -1442840576));
            ioVar.o(centerX - bm.M(100.0f), rectF.top - bm.M(48.0f), centerX + bm.M(100.0f), rectF.top - bm.M(24.0f));
            ioVar.draw(canvas);
            canvas.restore();
        }
        if (!this.r) {
            a();
        }
        invalidate();
    }

    public wf9 getReactionsLayoutInBubble() {
        rg0 rg0Var = this.b;
        if (rg0Var instanceof yd2) {
            return ((yd2) rg0Var).O;
        }
        if (rg0Var instanceof im1) {
            return ((im1) rg0Var).a0;
        }
        return null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        wf9 reactionsLayoutInBubble;
        if (this.b == null || this.J || (reactionsLayoutInBubble = getReactionsLayoutInBubble()) == null) {
            return false;
        }
        int action = motionEvent.getAction();
        c7b c7bVar = this.y;
        if (action == 0) {
            if (this.h.contains(motionEvent.getX(), motionEvent.getY())) {
                this.x = true;
                tf9 l = reactionsLayoutInBubble.l("stars");
                if (l != null) {
                    l.X.c(true);
                }
                bm.r(c7bVar);
                bm.h3(c7bVar, ViewConfiguration.getLongPressTimeout());
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            tf9 l2 = reactionsLayoutInBubble.l("stars");
            if (motionEvent.getAction() == 1) {
                d(motionEvent.getX(), motionEvent.getY(), true);
            }
            if (l2 != null) {
                l2.X.c(false);
            }
            this.x = false;
            bm.r(c7bVar);
        }
        return this.x;
    }

    public void setMessageCell(rg0 rg0Var) {
        rg0 rg0Var2 = this.b;
        if (rg0Var2 == rg0Var) {
            return;
        }
        if (rg0Var2 instanceof yd2) {
            ((yd2) rg0Var2).setScrimReaction(null);
            ((yd2) this.b).setInvalidateListener(null);
            this.b.invalidate();
        } else if (rg0Var2 instanceof im1) {
            ((im1) rg0Var2).setScrimReaction(null);
            ((im1) this.b).setInvalidateListener(null);
            this.b.invalidate();
        }
        this.b = rg0Var;
        this.c = getMessageObject() == null ? 0 : getMessageObject().i1();
        rg0 rg0Var3 = this.b;
        if (rg0Var3 instanceof yd2) {
            rg0Var3.invalidate();
            ((yd2) this.b).setInvalidateListener(new b7b(this, (byte) 1));
        } else if (rg0Var3 instanceof im1) {
            rg0Var3.invalidate();
            ((im1) this.b).setInvalidateListener(new b7b(this, (byte) 1));
        }
        invalidate();
    }
}
