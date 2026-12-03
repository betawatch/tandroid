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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
    public final bw1 a;
    public gg0 b;
    public int c;
    public final int[] d;
    public final int[] e;
    public final RectF f;
    public final RectF h;
    public final Paint n;
    public boolean r;
    public final tm s;
    public final tn w;
    public boolean x;
    public final kca y;

    public e1b(bw1 bw1Var) {
        super(bw1Var.getParentActivity());
        this.d = new int[2];
        this.e = new int[2];
        this.f = new RectF();
        this.h = new RectF();
        this.n = new Paint();
        this.s = new tm(this, 0L, 420L, j63.h);
        tn tnVar = new tn(false, false, false);
        this.w = tnVar;
        this.K = new ArrayList();
        this.L = new int[]{R.raw.star_reaction_effect1, R.raw.star_reaction_effect2, R.raw.star_reaction_effect3, R.raw.star_reaction_effect4, R.raw.star_reaction_effect5};
        this.a = bw1Var;
        tnVar.setCallback(this);
        tnVar.r(false, true);
        tnVar.w(ol.M(40.0f));
        tnVar.x(ol.o1("fonts/num.otf"));
        tnVar.s(ol.M(12.0f), ol.M(3.5f), 0);
        tnVar.N = ol.q.x;
        tnVar.u(-1);
        tnVar.b = 17;
        this.I = new d1b(this, (byte) 0);
        this.y = new kca((Object) this, (Object) bw1Var, (byte) 28);
    }

    private t87 getMessageObject() {
        gg0 gg0Var = this.b;
        if (gg0Var instanceof ld2) {
            return ((ld2) gg0Var).getPrimaryMessageObject();
        }
        if (gg0Var instanceof em1) {
            return ((em1) gg0Var).getMessageObject();
        }
        return null;
    }

    public final void a() {
        String str;
        if (getMessageObject() != null) {
            t87 messageObject = getMessageObject();
            bw1 bw1Var = this.a;
            c3b v = c3b.v(bw1Var.getCurrentAccount(), false);
            long B = v.B(messageObject);
            if (!v.e || v.n(null, false, false).amount >= B) {
                return;
            }
            a3b a3bVar = c3b.v(bw1Var.getCurrentAccount(), false).B;
            if (a3bVar != null) {
                a3bVar.a();
            }
            long a = bw1Var.a();
            if (a >= 0) {
                str = mhc.l(bw1Var.getMessagesController().X1(Long.valueOf(a)));
            } else {
                TLRPC.Chat M0 = bw1Var.getMessagesController().M0(Long.valueOf(-a));
                str = M0 == null ? "" : M0.title;
            }
            new v4b(bw1Var.getParentActivity(), bw1Var.getResourceProvider(), B, 5, str, new j69((Object) this, (Object) v, (Object) messageObject, B, (byte) 6), 0L).show();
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
        this.F.addListener(new gn4(this, f, d1bVar, (byte) 4));
        this.F.setInterpolator(j63.h);
        this.F.setDuration(320L);
        this.F.start();
    }

    public final void c() {
        this.J = true;
        ol.r(this.I);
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
        t87 messageObject = getMessageObject();
        ga9 reactionsLayoutInBubble = getReactionsLayoutInBubble();
        if (messageObject == null || reactionsLayoutInBubble == null) {
            return;
        }
        bw1 bw1Var = this.a;
        c3b v = c3b.v(bw1Var.getCurrentAccount(), false);
        while (true) {
            arrayList = this.K;
            if (arrayList.size() <= 4) {
                break;
            } else {
                ((l79) arrayList.remove(0)).x(true);
            }
        }
        had hadVar = Utilities.c;
        int[] iArr = this.L;
        l79 l79Var = new l79(iArr[hadVar.nextInt(iArr.length)], ol.M(70.0f), ol.M(70.0f));
        l79Var.M(this);
        l79Var.E(true);
        l79Var.F(0);
        l79Var.start();
        arrayList.add(l79Var);
        invalidate();
        da9 l = reactionsLayoutInBubble.l("stars");
        if (l != null) {
            l.p();
        }
        if (z) {
            try {
                performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
            c3b.v(bw1Var.getCurrentAccount(), false).c0(messageObject, this.a, 1L, true, false, null);
        }
        tn tnVar = this.w;
        tnVar.a();
        tnVar.t("+" + v.B(messageObject), true, true);
        this.r = true;
        d1b d1bVar = this.I;
        ol.r(d1bVar);
        ol.e3(d1bVar, 1500L);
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
        gg0 gg0Var = this.b;
        if (gg0Var instanceof ld2) {
            if (!((ld2) gg0Var).O0) {
                return;
            }
        } else if ((gg0Var instanceof em1) && !((em1) gg0Var).j2) {
            return;
        }
        t87 messageObject = getMessageObject();
        if ((messageObject != null ? messageObject.e1() : 0) != this.c) {
            setMessageCell(null);
            return;
        }
        ga9 reactionsLayoutInBubble = getReactionsLayoutInBubble();
        if (reactionsLayoutInBubble == null) {
            setMessageCell(null);
            return;
        }
        float S1 = ol.S1(1.0f, 1.8f, this.E);
        bw1 bw1Var = this.a;
        float y = bw1Var.A0.getY() + (((bw1Var.ua == null || (bw1Var.qa && !bw1Var.ra)) && !bw1Var.ob) ? (bw1Var.R9 - bw1Var.T9) - ol.M(4.0f) : 0.0f);
        float bottom = (bw1Var.fragmentView.getBottom() - bw1Var.A0.getBottom()) + (((bw1Var.ua == null || (bw1Var.qa && !bw1Var.ra)) && !bw1Var.ob) ? bw1Var.ab : 0);
        canvas.save();
        canvas.clipRect(0.0f, (1.0f - this.E) * y, getWidth(), ny6.B(1.0f, this.E, bottom, getHeight()));
        int[] iArr = this.e;
        getLocationInWindow(iArr);
        gg0 gg0Var2 = this.b;
        int[] iArr2 = this.d;
        gg0Var2.getLocationInWindow(iArr2);
        iArr2[1] = iArr2[1] + ((int) bw1Var.Ya);
        canvas.save();
        da9 l = reactionsLayoutInBubble.l("stars");
        RectF rectF2 = this.f;
        if (l != null) {
            f = 4.0f;
            int i2 = (iArr2[0] - iArr[0]) + reactionsLayoutInBubble.b + l.w;
            int i3 = (iArr2[1] - iArr[1]) + reactionsLayoutInBubble.c + l.x;
            float f5 = i2;
            float f6 = i3;
            z = 1;
            rectF2.set(f5, f6, i2 + l.z, i3 + l.A);
            ol.f3(rectF2, S1, (l.z * 0.1f) + f5, (l.A / 2.0f) + f6);
            Paint paint = this.n;
            paint.setColor(0);
            i = 0;
            paint.setShadowLayer(ol.M(12.0f), 0.0f, ol.M(3.0f), xtb.p1(this.E, 1426063360));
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
        gg0 gg0Var3 = this.b;
        if (gg0Var3 instanceof ld2) {
            ld2 ld2Var = (ld2) gg0Var3;
            ld2Var.setScrimReaction(null);
            ld2Var.q1(canvas, 1.0f, num);
            ld2Var.r1(canvas);
            ld2Var.setScrimReaction(num);
        } else if (gg0Var3 instanceof em1) {
            em1 em1Var = (em1) gg0Var3;
            em1Var.setScrimReaction(null);
            em1Var.N(canvas, z, num);
            dm1 dm1Var = em1Var.x2;
            ga9 ga9Var = em1Var.F0;
            float alpha = em1Var.getAlpha();
            stb stbVar = em1Var.h1;
            if (stbVar != null) {
                f2 = 255.0f;
                stbVar.c(em1Var.v0, em1Var.u0 + ol.M(f), em1Var.getMeasuredWidth(), em1Var.w0);
            } else {
                f2 = 255.0f;
                xtb.q(em1Var.v0, em1Var.u0 + ol.M(f), em1Var.getMeasuredWidth(), em1Var.w0);
            }
            t87 t87Var = em1Var.Q0;
            if (t87Var == null || !t87Var.O5()) {
                rectF = rectF2;
            } else {
                ga9Var.getClass();
                ga9Var.a = 1.0f;
                if (alpha < 1.0f) {
                    rectF = rectF2;
                    canvas.saveLayerAlpha(0.0f, 0.0f, em1Var.getWidth(), em1Var.getHeight(), (int) (alpha * f2), 31);
                } else {
                    rectF = rectF2;
                }
                ga9Var.e(canvas, dm1Var.b ? dm1Var.c : 1.0f);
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
                rectF3.inset(-ol.M(42.0f), -ol.M(42.0f));
                int M = (int) (ol.M(90.0f) * S1);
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
                        l79Var.setBounds((int) (((ol.M(15.0f) * S1) + rectF.left) - f7), (int) (rectF.centerY() - f7), (int) wt2.i(ol.M(15.0f), S1, rectF.left, f7), (int) (rectF.centerY() + f7));
                        l79Var.setAlpha((int) (this.E * f2));
                        l79Var.draw(canvas);
                    }
                    i4++;
                }
                float centerX = rectF.centerX();
                float M2 = rectF.top - ol.M(36.0f);
                canvas.save();
                float d = this.s.d(this.r);
                if (this.r) {
                    f4 = ol.M(60.0f);
                    f3 = 1.0f;
                } else {
                    f3 = 1.0f;
                    f4 = -ol.M(30.0f);
                }
                canvas.translate(0.0f, (f3 - d) * f4);
                float S12 = ol.S1(this.r ? 1.8f : 1.3f, f3, d);
                canvas.scale(S12, S12, centerX, M2);
                tn tnVar = this.w;
                tnVar.C = (int) (d * f2);
                tnVar.s(ol.M(12.0f), ol.M(3.5f), xtb.p1(d, -1442840576));
                tnVar.o(centerX - ol.M(100.0f), rectF.top - ol.M(48.0f), centerX + ol.M(100.0f), rectF.top - ol.M(24.0f));
                tnVar.draw(canvas);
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

    public ga9 getReactionsLayoutInBubble() {
        gg0 gg0Var = this.b;
        if (gg0Var instanceof ld2) {
            return ((ld2) gg0Var).O;
        }
        if (gg0Var instanceof em1) {
            return ((em1) gg0Var).F0;
        }
        return null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ga9 reactionsLayoutInBubble;
        if (this.b == null || this.J || (reactionsLayoutInBubble = getReactionsLayoutInBubble()) == null) {
            return false;
        }
        int action = motionEvent.getAction();
        kca kcaVar = this.y;
        if (action == 0) {
            if (this.h.contains(motionEvent.getX(), motionEvent.getY())) {
                this.x = true;
                da9 l = reactionsLayoutInBubble.l("stars");
                if (l != null) {
                    l.X.c(true);
                }
                ol.r(kcaVar);
                ol.e3(kcaVar, ViewConfiguration.getLongPressTimeout());
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            da9 l2 = reactionsLayoutInBubble.l("stars");
            if (motionEvent.getAction() == 1) {
                d(motionEvent.getX(), motionEvent.getY(), true);
            }
            if (l2 != null) {
                l2.X.c(false);
            }
            this.x = false;
            ol.r(kcaVar);
        }
        return this.x;
    }

    public void setMessageCell(gg0 gg0Var) {
        gg0 gg0Var2 = this.b;
        if (gg0Var2 == gg0Var) {
            return;
        }
        if (gg0Var2 instanceof ld2) {
            ((ld2) gg0Var2).setScrimReaction(null);
            ((ld2) this.b).setInvalidateListener(null);
            this.b.invalidate();
        } else if (gg0Var2 instanceof em1) {
            ((em1) gg0Var2).setScrimReaction(null);
            ((em1) this.b).setInvalidateListener(null);
            this.b.invalidate();
        }
        this.b = gg0Var;
        this.c = getMessageObject() == null ? 0 : getMessageObject().e1();
        gg0 gg0Var3 = this.b;
        if (gg0Var3 instanceof ld2) {
            gg0Var3.invalidate();
            ((ld2) this.b).setInvalidateListener(new d1b(this, (byte) 1));
        } else if (gg0Var3 instanceof em1) {
            gg0Var3.invalidate();
            ((em1) this.b).setInvalidateListener(new d1b(this, (byte) 1));
        }
        invalidate();
    }
}
