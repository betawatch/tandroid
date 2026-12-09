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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class v3b extends View {
    public float E;
    public ValueAnimator F;
    public long G;
    public float H;
    public final u3b I;
    public boolean J;
    public final ArrayList K;
    public final int[] L;
    public final kw1 a;
    public rg0 b;
    public int c;
    public final int[] d;
    public final int[] e;
    public final RectF f;
    public final RectF h;
    public final Paint n;
    public boolean r;
    public final gn s;
    public final ho w;
    public boolean x;
    public final fqa y;

    public v3b(kw1 kw1Var) {
        super(kw1Var.getParentActivity());
        this.d = new int[2];
        this.e = new int[2];
        this.f = new RectF();
        this.h = new RectF();
        this.n = new Paint();
        this.s = new gn(this, 0L, 420L, t63.h);
        ho hoVar = new ho(false, false, false);
        this.w = hoVar;
        this.K = new ArrayList();
        this.L = new int[]{R.raw.star_reaction_effect1, R.raw.star_reaction_effect2, R.raw.star_reaction_effect3, R.raw.star_reaction_effect4, R.raw.star_reaction_effect5};
        this.a = kw1Var;
        hoVar.setCallback(this);
        hoVar.r(false, true);
        hoVar.w(bm.M(40.0f));
        hoVar.x(bm.q1("fonts/num.otf"));
        hoVar.s(bm.M(12.0f), bm.M(3.5f), 0);
        hoVar.N = bm.q.x;
        hoVar.u(-1);
        hoVar.b = 17;
        this.I = new u3b(this, (byte) 0);
        this.y = new fqa((Object) this, (Object) kw1Var, (byte) 19);
    }

    private pa7 getMessageObject() {
        rg0 rg0Var = this.b;
        if (rg0Var instanceof vd2) {
            return ((vd2) rg0Var).getPrimaryMessageObject();
        }
        if (rg0Var instanceof pm1) {
            return ((pm1) rg0Var).getMessageObject();
        }
        return null;
    }

    public final void a() {
        String str;
        if (getMessageObject() != null) {
            pa7 messageObject = getMessageObject();
            kw1 kw1Var = this.a;
            s5b v = s5b.v(kw1Var.getCurrentAccount(), false);
            long B = v.B(messageObject);
            if (!v.e || v.n(null, false, false).amount >= B) {
                return;
            }
            q5b q5bVar = s5b.v(kw1Var.getCurrentAccount(), false).B;
            if (q5bVar != null) {
                q5bVar.a();
            }
            long a = kw1Var.a();
            if (a >= 0) {
                str = bkc.l(kw1Var.getMessagesController().X1(Long.valueOf(a)));
            } else {
                TLRPC.Chat M0 = kw1Var.getMessagesController().M0(Long.valueOf(-a));
                str = M0 == null ? "" : M0.title;
            }
            new m7b(kw1Var.getParentActivity(), kw1Var.getResourceProvider(), B, 5, str, new g99((Object) this, (Object) v, (Object) messageObject, B, (byte) 6), 0L).show();
        }
    }

    public final void b(float f, u3b u3bVar) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            this.F = null;
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E, f);
        this.F = ofFloat;
        ofFloat.addUpdateListener(new y8a(this, (byte) 18));
        this.F.addListener(new wn4(this, f, u3bVar, (byte) 4));
        this.F.setInterpolator(t63.h);
        this.F.setDuration(320L);
        this.F.start();
    }

    public final void c() {
        this.J = true;
        bm.r(this.I);
        this.w.t("", true, true);
        this.r = false;
        invalidate();
        b(0.0f, new u3b(this, (byte) 2));
    }

    public final void d(float f, float f2, boolean z) {
        ArrayList arrayList;
        if (this.b == null || this.J) {
            return;
        }
        pa7 messageObject = getMessageObject();
        cd9 reactionsLayoutInBubble = getReactionsLayoutInBubble();
        if (messageObject == null || reactionsLayoutInBubble == null) {
            return;
        }
        kw1 kw1Var = this.a;
        s5b v = s5b.v(kw1Var.getCurrentAccount(), false);
        while (true) {
            arrayList = this.K;
            if (arrayList.size() <= 4) {
                break;
            } else {
                ((ia9) arrayList.remove(0)).y(true);
            }
        }
        ucd ucdVar = Utilities.c;
        int[] iArr = this.L;
        ia9 ia9Var = new ia9(iArr[ucdVar.nextInt(iArr.length)], bm.M(70.0f), bm.M(70.0f));
        ia9Var.N(this);
        ia9Var.F(true);
        ia9Var.G(0);
        ia9Var.start();
        arrayList.add(ia9Var);
        invalidate();
        zc9 l = reactionsLayoutInBubble.l("stars");
        if (l != null) {
            l.p();
        }
        if (z) {
            try {
                performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
            s5b.v(kw1Var.getCurrentAccount(), false).c0(messageObject, this.a, 1L, true, false, null);
        }
        ho hoVar = this.w;
        hoVar.a();
        hoVar.t("+" + v.B(messageObject), true, true);
        this.r = true;
        u3b u3bVar = this.I;
        bm.r(u3bVar);
        bm.g3(u3bVar, 1500L);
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
        if (measuredWidth != 0 || kw1Var.getLayoutContainer() == null) {
            getLocationInWindow(iArr2);
        } else {
            kw1Var.getLayoutContainer().getLocationInWindow(iArr2);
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
        if (rg0Var instanceof vd2) {
            if (!((vd2) rg0Var).N0) {
                return;
            }
        } else if ((rg0Var instanceof pm1) && !((pm1) rg0Var).i2) {
            return;
        }
        pa7 messageObject = getMessageObject();
        if ((messageObject != null ? messageObject.f1() : 0) != this.c) {
            setMessageCell(null);
            return;
        }
        cd9 reactionsLayoutInBubble = getReactionsLayoutInBubble();
        if (reactionsLayoutInBubble == null) {
            setMessageCell(null);
            return;
        }
        float U1 = bm.U1(1.0f, 1.8f, this.E);
        kw1 kw1Var = this.a;
        float y = kw1Var.A0.getY() + (((kw1Var.ua == null || (kw1Var.qa && !kw1Var.ra)) && !kw1Var.ob) ? (kw1Var.R9 - kw1Var.T9) - bm.M(4.0f) : 0.0f);
        float bottom = (kw1Var.fragmentView.getBottom() - kw1Var.A0.getBottom()) + (((kw1Var.ua == null || (kw1Var.qa && !kw1Var.ra)) && !kw1Var.ob) ? kw1Var.ab : 0);
        canvas.save();
        canvas.clipRect(0.0f, (1.0f - this.E) * y, getWidth(), j07.B(1.0f, this.E, bottom, getHeight()));
        int[] iArr = this.e;
        getLocationInWindow(iArr);
        rg0 rg0Var2 = this.b;
        int[] iArr2 = this.d;
        rg0Var2.getLocationInWindow(iArr2);
        iArr2[1] = iArr2[1] + ((int) kw1Var.Ya);
        canvas.save();
        zc9 l = reactionsLayoutInBubble.l("stars");
        RectF rectF2 = this.f;
        if (l != null) {
            f = 4.0f;
            int i2 = (iArr2[0] - iArr[0]) + reactionsLayoutInBubble.b + l.w;
            int i3 = (iArr2[1] - iArr[1]) + reactionsLayoutInBubble.c + l.x;
            float f5 = i2;
            float f6 = i3;
            z = 1;
            rectF2.set(f5, f6, i2 + l.z, i3 + l.A);
            bm.h3(rectF2, U1, (l.z * 0.1f) + f5, (l.A / 2.0f) + f6);
            Paint paint = this.n;
            paint.setColor(0);
            i = 0;
            paint.setShadowLayer(bm.M(12.0f), 0.0f, bm.M(3.0f), nwb.r1(this.E, 1426063360));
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
        if (rg0Var3 instanceof vd2) {
            vd2 vd2Var = (vd2) rg0Var3;
            vd2Var.setScrimReaction(null);
            vd2Var.p1(canvas, 1.0f, num);
            vd2Var.q1(canvas);
            vd2Var.setScrimReaction(num);
        } else if (rg0Var3 instanceof pm1) {
            pm1 pm1Var = (pm1) rg0Var3;
            pm1Var.setScrimReaction(null);
            pm1Var.J(canvas, z, num);
            om1 om1Var = pm1Var.w2;
            cd9 cd9Var = pm1Var.E0;
            float alpha = pm1Var.getAlpha();
            iwb iwbVar = pm1Var.g1;
            if (iwbVar != null) {
                f2 = 255.0f;
                iwbVar.c(pm1Var.u0, pm1Var.t0 + bm.M(f), pm1Var.getMeasuredWidth(), pm1Var.v0);
            } else {
                f2 = 255.0f;
                nwb.q(pm1Var.u0, pm1Var.t0 + bm.M(f), pm1Var.getMeasuredWidth(), pm1Var.v0);
            }
            pa7 pa7Var = pm1Var.P0;
            if (pa7Var == null || !pa7Var.P5()) {
                rectF = rectF2;
            } else {
                cd9Var.getClass();
                cd9Var.a = 1.0f;
                if (alpha < 1.0f) {
                    rectF = rectF2;
                    canvas.saveLayerAlpha(0.0f, 0.0f, pm1Var.getWidth(), pm1Var.getHeight(), (int) (alpha * f2), 31);
                } else {
                    rectF = rectF2;
                }
                cd9Var.e(canvas, om1Var.b ? om1Var.c : 1.0f);
                if (alpha < 1.0f) {
                    canvas.restore();
                }
            }
            pm1Var.setScrimReaction(num);
            canvas.restore();
            canvas.restore();
            if (l != null) {
                RectF rectF3 = this.h;
                rectF3.set(rectF);
                rectF3.inset(-bm.M(42.0f), -bm.M(42.0f));
                int M = (int) (bm.M(90.0f) * U1);
                int i4 = i;
                while (true) {
                    ArrayList arrayList = this.K;
                    if (i4 >= arrayList.size()) {
                        break;
                    }
                    ia9 ia9Var = (ia9) arrayList.get(i4);
                    if (ia9Var.b0 >= ia9Var.e[i]) {
                        arrayList.remove(i4);
                        i4--;
                    } else {
                        float f7 = M / 2.0f;
                        ia9Var.setBounds((int) (((bm.M(15.0f) * U1) + rectF.left) - f7), (int) (rectF.centerY() - f7), (int) lu2.g(bm.M(15.0f), U1, rectF.left, f7), (int) (rectF.centerY() + f7));
                        ia9Var.setAlpha((int) (this.E * f2));
                        ia9Var.draw(canvas);
                    }
                    i4++;
                }
                float centerX = rectF.centerX();
                float M2 = rectF.top - bm.M(36.0f);
                canvas.save();
                float d = this.s.d(this.r);
                if (this.r) {
                    f4 = bm.M(60.0f);
                    f3 = 1.0f;
                } else {
                    f3 = 1.0f;
                    f4 = -bm.M(30.0f);
                }
                canvas.translate(0.0f, (f3 - d) * f4);
                float U12 = bm.U1(this.r ? 1.8f : 1.3f, f3, d);
                canvas.scale(U12, U12, centerX, M2);
                ho hoVar = this.w;
                hoVar.C = (int) (d * f2);
                hoVar.s(bm.M(12.0f), bm.M(3.5f), nwb.r1(d, -1442840576));
                hoVar.o(centerX - bm.M(100.0f), rectF.top - bm.M(48.0f), centerX + bm.M(100.0f), rectF.top - bm.M(24.0f));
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

    public cd9 getReactionsLayoutInBubble() {
        rg0 rg0Var = this.b;
        if (rg0Var instanceof vd2) {
            return ((vd2) rg0Var).N;
        }
        if (rg0Var instanceof pm1) {
            return ((pm1) rg0Var).E0;
        }
        return null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        cd9 reactionsLayoutInBubble;
        if (this.b == null || this.J || (reactionsLayoutInBubble = getReactionsLayoutInBubble()) == null) {
            return false;
        }
        int action = motionEvent.getAction();
        fqa fqaVar = this.y;
        if (action == 0) {
            if (this.h.contains(motionEvent.getX(), motionEvent.getY())) {
                this.x = true;
                zc9 l = reactionsLayoutInBubble.l("stars");
                if (l != null) {
                    l.X.c(true);
                }
                bm.r(fqaVar);
                bm.g3(fqaVar, ViewConfiguration.getLongPressTimeout());
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            zc9 l2 = reactionsLayoutInBubble.l("stars");
            if (motionEvent.getAction() == 1) {
                d(motionEvent.getX(), motionEvent.getY(), true);
            }
            if (l2 != null) {
                l2.X.c(false);
            }
            this.x = false;
            bm.r(fqaVar);
        }
        return this.x;
    }

    public void setMessageCell(rg0 rg0Var) {
        rg0 rg0Var2 = this.b;
        if (rg0Var2 == rg0Var) {
            return;
        }
        if (rg0Var2 instanceof vd2) {
            ((vd2) rg0Var2).setScrimReaction(null);
            ((vd2) this.b).setInvalidateListener(null);
            this.b.invalidate();
        } else if (rg0Var2 instanceof pm1) {
            ((pm1) rg0Var2).setScrimReaction(null);
            ((pm1) this.b).setInvalidateListener(null);
            this.b.invalidate();
        }
        this.b = rg0Var;
        this.c = getMessageObject() == null ? 0 : getMessageObject().f1();
        rg0 rg0Var3 = this.b;
        if (rg0Var3 instanceof vd2) {
            rg0Var3.invalidate();
            ((vd2) this.b).setInvalidateListener(new u3b(this, (byte) 1));
        } else if (rg0Var3 instanceof pm1) {
            rg0Var3.invalidate();
            ((pm1) this.b).setInvalidateListener(new u3b(this, (byte) 1));
        }
        invalidate();
    }
}
