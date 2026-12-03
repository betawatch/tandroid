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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class e1b extends View {
    public float E;
    public ValueAnimator F;
    public long G;
    public float H;
    public final d1b I;
    public boolean J;
    public final ArrayList K;
    public final int[] L;
    public final cw1 a;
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
    public final kca y;

    public e1b(cw1 cw1Var) {
        super(cw1Var.getParentActivity());
        this.d = new int[2];
        this.e = new int[2];
        this.f = new RectF();
        this.h = new RectF();
        this.n = new Paint();
        this.s = new um(this, 0L, 420L, k63.h);
        un unVar = new un(false, false, false);
        this.w = unVar;
        this.K = new ArrayList();
        this.L = new int[]{R.raw.star_reaction_effect1, R.raw.star_reaction_effect2, R.raw.star_reaction_effect3, R.raw.star_reaction_effect4, R.raw.star_reaction_effect5};
        this.a = cw1Var;
        unVar.setCallback(this);
        unVar.r(false, true);
        unVar.w(pl.M(40.0f));
        unVar.x(pl.p1("fonts/num.otf"));
        unVar.s(pl.M(12.0f), pl.M(3.5f), 0);
        unVar.N = pl.q.x;
        unVar.u(-1);
        unVar.b = 17;
        this.I = new d1b(this, (byte) 0);
        this.y = new kca((Object) this, (Object) cw1Var, (byte) 28);
    }

    private u87 getMessageObject() {
        hg0 hg0Var = this.b;
        if (hg0Var instanceof md2) {
            return ((md2) hg0Var).getPrimaryMessageObject();
        }
        if (hg0Var instanceof fm1) {
            return ((fm1) hg0Var).getMessageObject();
        }
        return null;
    }

    public final void a() {
        String str;
        if (getMessageObject() != null) {
            u87 messageObject = getMessageObject();
            cw1 cw1Var = this.a;
            c3b v = c3b.v(cw1Var.getCurrentAccount(), false);
            long B = v.B(messageObject);
            if (!v.e || v.n(null, false, false).amount >= B) {
                return;
            }
            a3b a3bVar = c3b.v(cw1Var.getCurrentAccount(), false).B;
            if (a3bVar != null) {
                a3bVar.a();
            }
            long a = cw1Var.a();
            if (a >= 0) {
                str = mhc.l(cw1Var.getMessagesController().X1(Long.valueOf(a)));
            } else {
                TLRPC.Chat M0 = cw1Var.getMessagesController().M0(Long.valueOf(-a));
                str = M0 == null ? "" : M0.title;
            }
            new v4b(cw1Var.getParentActivity(), cw1Var.getResourceProvider(), B, 5, str, new j69((Object) this, (Object) v, (Object) messageObject, B, (byte) 6), 0L).show();
        }
    }

    public final void b(float f, d1b d1bVar) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            this.F = null;
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E, f);
        this.F = ofFloat;
        ofFloat.addUpdateListener(new dja(this, (byte) 10));
        this.F.addListener(new hn4(this, f, d1bVar, (byte) 4));
        this.F.setInterpolator(k63.h);
        this.F.setDuration(320L);
        this.F.start();
    }

    public final void c() {
        this.J = true;
        pl.r(this.I);
        this.w.t("", true, true);
        this.r = false;
        invalidate();
        b(0.0f, new d1b(this, (byte) 2));
    }

    public final void d(float f, float f2, boolean z) {
        ArrayList arrayList;
        if (this.b == null || this.J) {
            return;
        }
        u87 messageObject = getMessageObject();
        ha9 reactionsLayoutInBubble = getReactionsLayoutInBubble();
        if (messageObject == null || reactionsLayoutInBubble == null) {
            return;
        }
        cw1 cw1Var = this.a;
        c3b v = c3b.v(cw1Var.getCurrentAccount(), false);
        while (true) {
            arrayList = this.K;
            if (arrayList.size() <= 4) {
                break;
            } else {
                ((l79) arrayList.remove(0)).y(true);
            }
        }
        gad gadVar = Utilities.c;
        int[] iArr = this.L;
        l79 l79Var = new l79(iArr[gadVar.nextInt(iArr.length)], pl.M(70.0f), pl.M(70.0f));
        l79Var.N(this);
        l79Var.F(true);
        l79Var.G(0);
        l79Var.start();
        arrayList.add(l79Var);
        invalidate();
        ea9 l = reactionsLayoutInBubble.l("stars");
        if (l != null) {
            l.p();
        }
        if (z) {
            try {
                performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
            c3b.v(cw1Var.getCurrentAccount(), false).c0(messageObject, this.a, 1L, true, false, null);
        }
        un unVar = this.w;
        unVar.a();
        unVar.t("+" + v.B(messageObject), true, true);
        this.r = true;
        d1b d1bVar = this.I;
        pl.r(d1bVar);
        pl.f3(d1bVar, 1500L);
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
        if (measuredWidth != 0 || cw1Var.getLayoutContainer() == null) {
            getLocationInWindow(iArr2);
        } else {
            cw1Var.getLayoutContainer().getLocationInWindow(iArr2);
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
        if (hg0Var instanceof md2) {
            if (!((md2) hg0Var).O0) {
                return;
            }
        } else if ((hg0Var instanceof fm1) && !((fm1) hg0Var).j2) {
            return;
        }
        u87 messageObject = getMessageObject();
        if ((messageObject != null ? messageObject.f1() : 0) != this.c) {
            setMessageCell(null);
            return;
        }
        ha9 reactionsLayoutInBubble = getReactionsLayoutInBubble();
        if (reactionsLayoutInBubble == null) {
            setMessageCell(null);
            return;
        }
        float T1 = pl.T1(1.0f, 1.8f, this.E);
        cw1 cw1Var = this.a;
        float y = cw1Var.A0.getY() + (((cw1Var.ua == null || (cw1Var.qa && !cw1Var.ra)) && !cw1Var.ob) ? (cw1Var.R9 - cw1Var.T9) - pl.M(4.0f) : 0.0f);
        float bottom = (cw1Var.fragmentView.getBottom() - cw1Var.A0.getBottom()) + (((cw1Var.ua == null || (cw1Var.qa && !cw1Var.ra)) && !cw1Var.ob) ? cw1Var.ab : 0);
        canvas.save();
        canvas.clipRect(0.0f, (1.0f - this.E) * y, getWidth(), x07.z(1.0f, this.E, bottom, getHeight()));
        int[] iArr = this.e;
        getLocationInWindow(iArr);
        hg0 hg0Var2 = this.b;
        int[] iArr2 = this.d;
        hg0Var2.getLocationInWindow(iArr2);
        iArr2[1] = iArr2[1] + ((int) cw1Var.Ya);
        canvas.save();
        ea9 l = reactionsLayoutInBubble.l("stars");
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
            paint.setShadowLayer(pl.M(12.0f), 0.0f, pl.M(3.0f), wtb.p1(this.E, 1426063360));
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
        if (hg0Var3 instanceof md2) {
            md2 md2Var = (md2) hg0Var3;
            md2Var.setScrimReaction(null);
            md2Var.q1(canvas, 1.0f, num);
            md2Var.r1(canvas);
            md2Var.setScrimReaction(num);
        } else if (hg0Var3 instanceof fm1) {
            fm1 fm1Var = (fm1) hg0Var3;
            fm1Var.setScrimReaction(null);
            fm1Var.N(canvas, z, num);
            em1 em1Var = fm1Var.x2;
            ha9 ha9Var = fm1Var.F0;
            float alpha = fm1Var.getAlpha();
            stb stbVar = fm1Var.h1;
            if (stbVar != null) {
                f2 = 255.0f;
                stbVar.c(fm1Var.v0, fm1Var.u0 + pl.M(f), fm1Var.getMeasuredWidth(), fm1Var.w0);
            } else {
                f2 = 255.0f;
                wtb.q(fm1Var.v0, fm1Var.u0 + pl.M(f), fm1Var.getMeasuredWidth(), fm1Var.w0);
            }
            u87 u87Var = fm1Var.Q0;
            if (u87Var == null || !u87Var.P5()) {
                rectF = rectF2;
            } else {
                ha9Var.getClass();
                ha9Var.a = 1.0f;
                if (alpha < 1.0f) {
                    rectF = rectF2;
                    canvas.saveLayerAlpha(0.0f, 0.0f, fm1Var.getWidth(), fm1Var.getHeight(), (int) (alpha * f2), 31);
                } else {
                    rectF = rectF2;
                }
                ha9Var.e(canvas, em1Var.b ? em1Var.c : 1.0f);
                if (alpha < 1.0f) {
                    canvas.restore();
                }
            }
            fm1Var.setScrimReaction(num);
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
                    l79 l79Var = (l79) arrayList.get(i4);
                    if (l79Var.b0 >= l79Var.e[i]) {
                        arrayList.remove(i4);
                        i4--;
                    } else {
                        float f7 = M / 2.0f;
                        l79Var.setBounds((int) (((pl.M(15.0f) * T1) + rectF.left) - f7), (int) (rectF.centerY() - f7), (int) zt2.h(pl.M(15.0f), T1, rectF.left, f7), (int) (rectF.centerY() + f7));
                        l79Var.setAlpha((int) (this.E * f2));
                        l79Var.draw(canvas);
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
                unVar.s(pl.M(12.0f), pl.M(3.5f), wtb.p1(d, -1442840576));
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

    public ha9 getReactionsLayoutInBubble() {
        hg0 hg0Var = this.b;
        if (hg0Var instanceof md2) {
            return ((md2) hg0Var).O;
        }
        if (hg0Var instanceof fm1) {
            return ((fm1) hg0Var).F0;
        }
        return null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ha9 reactionsLayoutInBubble;
        if (this.b == null || this.J || (reactionsLayoutInBubble = getReactionsLayoutInBubble()) == null) {
            return false;
        }
        int action = motionEvent.getAction();
        kca kcaVar = this.y;
        if (action == 0) {
            if (this.h.contains(motionEvent.getX(), motionEvent.getY())) {
                this.x = true;
                ea9 l = reactionsLayoutInBubble.l("stars");
                if (l != null) {
                    l.X.c(true);
                }
                pl.r(kcaVar);
                pl.f3(kcaVar, ViewConfiguration.getLongPressTimeout());
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            ea9 l2 = reactionsLayoutInBubble.l("stars");
            if (motionEvent.getAction() == 1) {
                d(motionEvent.getX(), motionEvent.getY(), true);
            }
            if (l2 != null) {
                l2.X.c(false);
            }
            this.x = false;
            pl.r(kcaVar);
        }
        return this.x;
    }

    public void setMessageCell(hg0 hg0Var) {
        hg0 hg0Var2 = this.b;
        if (hg0Var2 == hg0Var) {
            return;
        }
        if (hg0Var2 instanceof md2) {
            ((md2) hg0Var2).setScrimReaction(null);
            ((md2) this.b).setInvalidateListener(null);
            this.b.invalidate();
        } else if (hg0Var2 instanceof fm1) {
            ((fm1) hg0Var2).setScrimReaction(null);
            ((fm1) this.b).setInvalidateListener(null);
            this.b.invalidate();
        }
        this.b = hg0Var;
        this.c = getMessageObject() == null ? 0 : getMessageObject().f1();
        hg0 hg0Var3 = this.b;
        if (hg0Var3 instanceof md2) {
            hg0Var3.invalidate();
            ((md2) this.b).setInvalidateListener(new d1b(this, (byte) 1));
        } else if (hg0Var3 instanceof fm1) {
            hg0Var3.invalidate();
            ((fm1) this.b).setInvalidateListener(new d1b(this, (byte) 1));
        }
        invalidate();
    }
}
