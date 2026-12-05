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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class r2b extends View {
    public float E;
    public ValueAnimator F;
    public long G;
    public float H;
    public final q2b I;
    public boolean J;
    public final ArrayList K;
    public final int[] L;
    public final bw1 a;
    public hg0 b;
    public int c;
    public final int[] d;
    public final int[] e;
    public final RectF f;
    public final RectF h;
    public final Paint n;
    public boolean r;
    public final um s;
    public final un w;
    public boolean x;
    public final pza y;

    public r2b(bw1 bw1Var) {
        super(bw1Var.getParentActivity());
        this.d = new int[2];
        this.e = new int[2];
        this.f = new RectF();
        this.h = new RectF();
        this.n = new Paint();
        this.s = new um(this, 0L, 420L, j63.h);
        un unVar = new un(false, false, false);
        this.w = unVar;
        this.K = new ArrayList();
        this.L = new int[]{R.raw.star_reaction_effect1, R.raw.star_reaction_effect2, R.raw.star_reaction_effect3, R.raw.star_reaction_effect4, R.raw.star_reaction_effect5};
        this.a = bw1Var;
        unVar.setCallback(this);
        unVar.r(false, true);
        unVar.w(pl.M(40.0f));
        unVar.x(pl.p1("fonts/num.otf"));
        unVar.s(pl.M(12.0f), pl.M(3.5f), 0);
        unVar.N = pl.q.x;
        unVar.u(-1);
        unVar.b = 17;
        this.I = new q2b(this, (byte) 0);
        this.y = new pza((Object) this, (Object) bw1Var, (byte) 9);
    }

    private e97 getMessageObject() {
        hg0 hg0Var = this.b;
        if (hg0Var instanceof ld2) {
            return ((ld2) hg0Var).getPrimaryMessageObject();
        }
        if (hg0Var instanceof em1) {
            return ((em1) hg0Var).getMessageObject();
        }
        return null;
    }

    public final void a() {
        String str;
        if (getMessageObject() != null) {
            e97 messageObject = getMessageObject();
            bw1 bw1Var = this.a;
            o4b v = o4b.v(bw1Var.getCurrentAccount(), false);
            long B = v.B(messageObject);
            if (!v.e || v.n(null, false, false).amount >= B) {
                return;
            }
            m4b m4bVar = o4b.v(bw1Var.getCurrentAccount(), false).B;
            if (m4bVar != null) {
                m4bVar.a();
            }
            long a = bw1Var.a();
            if (a >= 0) {
                str = bjc.l(bw1Var.getMessagesController().X1(Long.valueOf(a)));
            } else {
                TLRPC.Chat M0 = bw1Var.getMessagesController().M0(Long.valueOf(-a));
                str = M0 == null ? "" : M0.title;
            }
            new h6b(bw1Var.getParentActivity(), bw1Var.getResourceProvider(), B, 5, str, new s79((Object) this, (Object) v, (Object) messageObject, B, (byte) 6), 0L).show();
        }
    }

    public final void b(float f, q2b q2bVar) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            this.F = null;
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E, f);
        this.F = ofFloat;
        ofFloat.addUpdateListener(new saa(this, (byte) 14));
        this.F.addListener(new qn4(this, f, q2bVar, (byte) 4));
        this.F.setInterpolator(j63.h);
        this.F.setDuration(320L);
        this.F.start();
    }

    public final void c() {
        this.J = true;
        pl.r(this.I);
        this.w.t("", true, true);
        this.r = false;
        invalidate();
        b(0.0f, new q2b(this, (byte) 2));
    }

    public final void d(float f, float f2, boolean z) {
        ArrayList arrayList;
        if (this.b == null || this.J) {
            return;
        }
        e97 messageObject = getMessageObject();
        ob9 reactionsLayoutInBubble = getReactionsLayoutInBubble();
        if (messageObject == null || reactionsLayoutInBubble == null) {
            return;
        }
        bw1 bw1Var = this.a;
        o4b v = o4b.v(bw1Var.getCurrentAccount(), false);
        while (true) {
            arrayList = this.K;
            if (arrayList.size() <= 4) {
                break;
            } else {
                ((u89) arrayList.remove(0)).y(true);
            }
        }
        vbd vbdVar = Utilities.c;
        int[] iArr = this.L;
        u89 u89Var = new u89(iArr[vbdVar.nextInt(iArr.length)], pl.M(70.0f), pl.M(70.0f));
        u89Var.N(this);
        u89Var.F(true);
        u89Var.G(0);
        u89Var.start();
        arrayList.add(u89Var);
        invalidate();
        lb9 l = reactionsLayoutInBubble.l("stars");
        if (l != null) {
            l.p();
        }
        if (z) {
            try {
                performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
            o4b.v(bw1Var.getCurrentAccount(), false).c0(messageObject, this.a, 1L, true, false, null);
        }
        un unVar = this.w;
        unVar.a();
        unVar.t("+" + v.B(messageObject), true, true);
        this.r = true;
        q2b q2bVar = this.I;
        pl.r(q2bVar);
        pl.f3(q2bVar, 1500L);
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
        if (measuredWidth != 0 || bw1Var.getLayoutContainer() == null) {
            getLocationInWindow(iArr2);
        } else {
            bw1Var.getLayoutContainer().getLocationInWindow(iArr2);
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
        hg0 hg0Var = this.b;
        if (hg0Var instanceof ld2) {
            if (!((ld2) hg0Var).O0) {
                return;
            }
        } else if ((hg0Var instanceof em1) && !((em1) hg0Var).j2) {
            return;
        }
        e97 messageObject = getMessageObject();
        if ((messageObject != null ? messageObject.f1() : 0) != this.c) {
            setMessageCell(null);
            return;
        }
        ob9 reactionsLayoutInBubble = getReactionsLayoutInBubble();
        if (reactionsLayoutInBubble == null) {
            setMessageCell(null);
            return;
        }
        float T1 = pl.T1(1.0f, 1.8f, this.E);
        bw1 bw1Var = this.a;
        float y = bw1Var.A0.getY() + (((bw1Var.ua == null || (bw1Var.qa && !bw1Var.ra)) && !bw1Var.ob) ? (bw1Var.R9 - bw1Var.T9) - pl.M(4.0f) : 0.0f);
        float bottom = (bw1Var.fragmentView.getBottom() - bw1Var.A0.getBottom()) + (((bw1Var.ua == null || (bw1Var.qa && !bw1Var.ra)) && !bw1Var.ob) ? bw1Var.ab : 0);
        canvas.save();
        canvas.clipRect(0.0f, (1.0f - this.E) * y, getWidth(), wx6.B(1.0f, this.E, bottom, getHeight()));
        int[] iArr = this.e;
        getLocationInWindow(iArr);
        hg0 hg0Var2 = this.b;
        int[] iArr2 = this.d;
        hg0Var2.getLocationInWindow(iArr2);
        iArr2[1] = iArr2[1] + ((int) bw1Var.Ya);
        canvas.save();
        lb9 l = reactionsLayoutInBubble.l("stars");
        RectF rectF2 = this.f;
        if (l != null) {
            f = 4.0f;
            int i2 = (iArr2[0] - iArr[0]) + reactionsLayoutInBubble.b + l.w;
            int i3 = (iArr2[1] - iArr[1]) + reactionsLayoutInBubble.c + l.x;
            float f5 = i2;
            float f6 = i3;
            z = 1;
            rectF2.set(f5, f6, i2 + l.z, i3 + l.A);
            pl.g3(rectF2, T1, (l.z * 0.1f) + f5, (l.A / 2.0f) + f6);
            Paint paint = this.n;
            paint.setColor(0);
            i = 0;
            paint.setShadowLayer(pl.M(12.0f), 0.0f, pl.M(3.0f), lvb.p1(this.E, 1426063360));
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
        hg0 hg0Var3 = this.b;
        if (hg0Var3 instanceof ld2) {
            ld2 ld2Var = (ld2) hg0Var3;
            ld2Var.setScrimReaction(null);
            ld2Var.q1(canvas, 1.0f, num);
            ld2Var.r1(canvas);
            ld2Var.setScrimReaction(num);
        } else if (hg0Var3 instanceof em1) {
            em1 em1Var = (em1) hg0Var3;
            em1Var.setScrimReaction(null);
            em1Var.K(canvas, z, num);
            dm1 dm1Var = em1Var.x2;
            ob9 ob9Var = em1Var.F0;
            float alpha = em1Var.getAlpha();
            hvb hvbVar = em1Var.h1;
            if (hvbVar != null) {
                f2 = 255.0f;
                hvbVar.c(em1Var.v0, em1Var.u0 + pl.M(f), em1Var.getMeasuredWidth(), em1Var.w0);
            } else {
                f2 = 255.0f;
                lvb.q(em1Var.v0, em1Var.u0 + pl.M(f), em1Var.getMeasuredWidth(), em1Var.w0);
            }
            e97 e97Var = em1Var.Q0;
            if (e97Var == null || !e97Var.P5()) {
                rectF = rectF2;
            } else {
                ob9Var.getClass();
                ob9Var.a = 1.0f;
                if (alpha < 1.0f) {
                    rectF = rectF2;
                    canvas.saveLayerAlpha(0.0f, 0.0f, em1Var.getWidth(), em1Var.getHeight(), (int) (alpha * f2), 31);
                } else {
                    rectF = rectF2;
                }
                ob9Var.e(canvas, dm1Var.b ? dm1Var.c : 1.0f);
                if (alpha < 1.0f) {
                    canvas.restore();
                }
            }
            em1Var.setScrimReaction(num);
            canvas.restore();
            canvas.restore();
            if (l != null) {
                RectF rectF3 = this.h;
                rectF3.set(rectF);
                rectF3.inset(-pl.M(42.0f), -pl.M(42.0f));
                int M = (int) (pl.M(90.0f) * T1);
                int i4 = i;
                while (true) {
                    ArrayList arrayList = this.K;
                    if (i4 >= arrayList.size()) {
                        break;
                    }
                    u89 u89Var = (u89) arrayList.get(i4);
                    if (u89Var.b0 >= u89Var.e[i]) {
                        arrayList.remove(i4);
                        i4--;
                    } else {
                        float f7 = M / 2.0f;
                        u89Var.setBounds((int) (((pl.M(15.0f) * T1) + rectF.left) - f7), (int) (rectF.centerY() - f7), (int) zt2.h(pl.M(15.0f), T1, rectF.left, f7), (int) (rectF.centerY() + f7));
                        u89Var.setAlpha((int) (this.E * f2));
                        u89Var.draw(canvas);
                    }
                    i4++;
                }
                float centerX = rectF.centerX();
                float M2 = rectF.top - pl.M(36.0f);
                canvas.save();
                float d = this.s.d(this.r);
                if (this.r) {
                    f4 = pl.M(60.0f);
                    f3 = 1.0f;
                } else {
                    f3 = 1.0f;
                    f4 = -pl.M(30.0f);
                }
                canvas.translate(0.0f, (f3 - d) * f4);
                float T12 = pl.T1(this.r ? 1.8f : 1.3f, f3, d);
                canvas.scale(T12, T12, centerX, M2);
                un unVar = this.w;
                unVar.C = (int) (d * f2);
                unVar.s(pl.M(12.0f), pl.M(3.5f), lvb.p1(d, -1442840576));
                unVar.o(centerX - pl.M(100.0f), rectF.top - pl.M(48.0f), centerX + pl.M(100.0f), rectF.top - pl.M(24.0f));
                unVar.draw(canvas);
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

    public ob9 getReactionsLayoutInBubble() {
        hg0 hg0Var = this.b;
        if (hg0Var instanceof ld2) {
            return ((ld2) hg0Var).O;
        }
        if (hg0Var instanceof em1) {
            return ((em1) hg0Var).F0;
        }
        return null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ob9 reactionsLayoutInBubble;
        if (this.b == null || this.J || (reactionsLayoutInBubble = getReactionsLayoutInBubble()) == null) {
            return false;
        }
        int action = motionEvent.getAction();
        pza pzaVar = this.y;
        if (action == 0) {
            if (this.h.contains(motionEvent.getX(), motionEvent.getY())) {
                this.x = true;
                lb9 l = reactionsLayoutInBubble.l("stars");
                if (l != null) {
                    l.X.c(true);
                }
                pl.r(pzaVar);
                pl.f3(pzaVar, ViewConfiguration.getLongPressTimeout());
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            lb9 l2 = reactionsLayoutInBubble.l("stars");
            if (motionEvent.getAction() == 1) {
                d(motionEvent.getX(), motionEvent.getY(), true);
            }
            if (l2 != null) {
                l2.X.c(false);
            }
            this.x = false;
            pl.r(pzaVar);
        }
        return this.x;
    }

    public void setMessageCell(hg0 hg0Var) {
        hg0 hg0Var2 = this.b;
        if (hg0Var2 == hg0Var) {
            return;
        }
        if (hg0Var2 instanceof ld2) {
            ((ld2) hg0Var2).setScrimReaction(null);
            ((ld2) this.b).setInvalidateListener(null);
            this.b.invalidate();
        } else if (hg0Var2 instanceof em1) {
            ((em1) hg0Var2).setScrimReaction(null);
            ((em1) this.b).setInvalidateListener(null);
            this.b.invalidate();
        }
        this.b = hg0Var;
        this.c = getMessageObject() == null ? 0 : getMessageObject().f1();
        hg0 hg0Var3 = this.b;
        if (hg0Var3 instanceof ld2) {
            hg0Var3.invalidate();
            ((ld2) this.b).setInvalidateListener(new q2b(this, (byte) 1));
        } else if (hg0Var3 instanceof em1) {
            hg0Var3.invalidate();
            ((em1) this.b).setInvalidateListener(new q2b(this, (byte) 1));
        }
        invalidate();
    }
}
