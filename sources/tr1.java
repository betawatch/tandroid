// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class tr1 extends urf {
    public final /* synthetic */ byte c0;
    public final /* synthetic */ Object d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tr1(byte b, Context context, Object obj) {
        super(context, null);
        this.c0 = b;
        this.d0 = obj;
    }

    @Override // urf
    public final void D(View view, float f) {
        View view2;
        r15 r15Var;
        r15 r15Var2;
        lwa lwaVar;
        lwa lwaVar2;
        lwa lwaVar3;
        switch (this.c0) {
            case 9:
                zxa zxaVar = (zxa) this.d0;
                if (getMeasuredWidth() <= 0) {
                    view.setTranslationX(f);
                    break;
                } else {
                    float i = Utilities.i(f / getMeasuredWidth(), 1.0f, -1.0f);
                    view.setTranslationX(((-i) * 2.0f * zxaVar.v0) + f);
                    view.setPivotX(i <= 0.0f ? view.getMeasuredWidth() : 0.0f);
                    view.setCameraDistance(view.getMeasuredHeight() * 3.4f);
                    view.setScaleX(1.0f - Math.abs(0.25f * i));
                    view.setRotationY(i * 10.0f);
                    if (view instanceof FrameLayout) {
                        FrameLayout frameLayout = (FrameLayout) view;
                        if (frameLayout.getChildCount() > 0) {
                            view2 = frameLayout.getChildAt(0);
                            r15Var = zxaVar.W1;
                            if (r15Var != null && view2 == r15Var.S1 && (lwaVar3 = r15Var.Y1) != null) {
                                lwaVar3.invalidate();
                            }
                            if (view2 == zxaVar.S1 && (lwaVar2 = zxaVar.Y1) != null) {
                                lwaVar2.invalidate();
                            }
                            r15Var2 = zxaVar.X1;
                            if (r15Var2 == null && view2 == r15Var2.S1 && (lwaVar = r15Var2.Y1) != null) {
                                lwaVar.invalidate();
                                break;
                            }
                        }
                    }
                    view2 = null;
                    r15Var = zxaVar.W1;
                    if (r15Var != null) {
                        lwaVar3.invalidate();
                    }
                    if (view2 == zxaVar.S1) {
                        lwaVar2.invalidate();
                    }
                    r15Var2 = zxaVar.X1;
                    if (r15Var2 == null) {
                    }
                }
                break;
            default:
                super.D(view, f);
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [boolean] */
    @Override // urf
    public final void E() {
        switch (this.c0) {
            case 9:
                super.E();
                int i = this.b;
                zxa zxaVar = (zxa) this.d0;
                if (i != zxaVar.C1(false)) {
                    pm.h3(new xw7((Object) this, this.b > zxaVar.C1(false), (byte) 17));
                    break;
                }
                break;
            default:
                super.E();
                break;
        }
    }

    @Override // urf
    public final int F() {
        switch (this.c0) {
            case 12:
                return 12;
            default:
                return super.F();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    @Override // urf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(MotionEvent motionEvent) {
        byte b;
        View H;
        int U;
        byte b2 = this.c0;
        Object obj = this.d0;
        switch (b2) {
            case 0:
                vr1 vr1Var = ((wu1) obj).I1;
                return vr1Var != null && vr1Var.b > 0.5f;
            case 9:
                cxa cxaVar = ((zxa) obj).c3;
                return cxaVar == null || cxaVar.c(0);
            case 10:
                tcb tcbVar = (tcb) obj;
                View currentView = tcbVar.k1.getCurrentView();
                if (currentView instanceof ncb) {
                    if (getCurrentPosition() > 0) {
                        tcbVar.A0();
                    } else {
                        ncb ncbVar = (ncb) currentView;
                        ArrayList arrayList = ncbVar.P;
                        rb9 rb9Var = ncbVar.f;
                        if (ncbVar.a == 0 && motionEvent != null && (H = rb9Var.H(motionEvent.getX(), motionEvent.getY() - ncbVar.e.getPaddingTop())) != null && (U = RecyclerView.U(H)) >= 0 && U < arrayList.size()) {
                            dcb dcbVar = (dcb) arrayList.get(U);
                            if (dcbVar.a == 3 && !dcbVar.n) {
                                boolean z = rf6.a0;
                                float x = motionEvent.getX();
                                if (!z ? x > pm.M(100.0f) : x < ncbVar.getWidth() - pm.M(100.0f)) {
                                    b = dcbVar.i;
                                    if (b != -1) {
                                        tcbVar.F1 = b;
                                        if (b == 3) {
                                            if (!tcbVar.q1.isEmpty() && !tcbVar.r1.isEmpty()) {
                                                tcbVar.G1 = b;
                                            }
                                        } else if (b != 4) {
                                            tcbVar.G1 = b;
                                        } else if (!tcbVar.m1.isEmpty() && !tcbVar.n1.isEmpty()) {
                                            tcbVar.G1 = b;
                                        }
                                        ncbVar.g(true);
                                        ncbVar.f(true);
                                    }
                                    if (b != -1) {
                                        return false;
                                    }
                                    tcbVar.A0();
                                }
                            }
                        }
                        b = -1;
                        if (b != -1) {
                        }
                        if (b != -1) {
                        }
                    }
                }
                return true;
            default:
                return super.c(motionEvent);
        }
    }

    @Override // urf, android.view.View
    public final boolean canScrollHorizontally(int i) {
        switch (this.c0) {
            case 5:
                return false;
            default:
                return super.canScrollHorizontally(i);
        }
    }

    @Override // urf
    public final boolean d(MotionEvent motionEvent) {
        switch (this.c0) {
            case 1:
                return getCurrentPosition() != 2;
            case 5:
                rq7 rq7Var = (rq7) this.d0;
                nq7[] nq7VarArr = rq7Var.b;
                int length = nq7VarArr.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        mq7 mq7Var = nq7VarArr[i].h;
                        if (!qp8.B(mq7Var) || !mq7Var.x3) {
                            i++;
                        }
                    } else if (!rq7Var.f1(false)) {
                        return true;
                    }
                }
                return false;
            default:
                return super.d(motionEvent);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.c0) {
            case 9:
                canvas.save();
                zxa zxaVar = (zxa) this.d0;
                canvas.clipRect(zxaVar.v0, -getHeight(), getWidth() - zxaVar.v0, getHeight() << 1);
                super.dispatchDraw(canvas);
                canvas.restore();
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // urf
    public final boolean f(MotionEvent motionEvent) {
        switch (this.c0) {
            case 1:
            case 5:
            case 8:
                return false;
            default:
                return super.f(motionEvent);
        }
    }

    @Override // urf
    public final float getAvailableTranslationX() {
        switch (this.c0) {
            case 9:
                return Math.max(1, getMeasuredWidth() - (((zxa) this.d0).v0 << 1));
            default:
                return super.getAvailableTranslationX();
        }
    }

    @Override // urf, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        switch (this.c0) {
            case 0:
                return false;
            case 3:
                y87 y87Var = (y87) this.d0;
                int i = 0;
                while (true) {
                    View[] viewArr = y87Var.f.e;
                    if (i < viewArr.length) {
                        View view = viewArr[i];
                        if (view != null) {
                            s87 s87Var = (s87) view;
                            if (s87Var.a == 0) {
                                z = s87Var.e.i;
                            }
                        }
                        i++;
                    } else {
                        z = false;
                    }
                }
                if (z) {
                    return false;
                }
                return z(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // urf
    public final void r(View view, View view2, int i, int i2) {
        switch (this.c0) {
            case 10:
                tcb tcbVar = (tcb) this.d0;
                if (tcbVar.d) {
                    tcbVar.A0();
                    break;
                }
                break;
        }
    }

    @Override // urf
    public final void s() {
        switch (this.c0) {
            case 1:
                if (getCurrentPosition() == 1) {
                    ((fp2) this.d0).t1.d.j3.O(false);
                    break;
                }
                break;
            case 3:
                View view = this.e[0];
                if (view instanceof s87) {
                    ((s87) view).e.U();
                    break;
                }
                break;
        }
    }

    @Override // urf
    public final void t() {
        kf1 kf1Var;
        switch (this.c0) {
            case 5:
                rq7 rq7Var = (rq7) this.d0;
                if (rq7Var.Q && TextUtils.isEmpty(rq7Var.U)) {
                    rq7Var.D0();
                    break;
                }
                break;
            case 8:
                if ((getCurrentView() instanceof ag9) && (kf1Var = ((ag9) getCurrentView()).n) != null) {
                    pm.x1(kf1Var);
                    break;
                }
                break;
        }
    }

    @Override // urf
    public final void u(boolean z) {
        int i;
        tr1 tr1Var;
        byte b = this.c0;
        Object obj = this.d0;
        switch (b) {
            case 0:
                ((wu1) obj).E5();
                break;
            case 1:
                ((fp2) obj).b.invalidate();
                break;
            case 2:
                fz3 fz3Var = (fz3) obj;
                tr1 tr1Var2 = fz3Var.o1;
                ez3 ez3Var = fz3Var.p1;
                if (ez3Var != null) {
                    ez3Var.J = tr1Var2.getPositionAnimated();
                    ez3Var.invalidate();
                }
                fz3Var.b.invalidate();
                invalidate();
                fz3.B1 = tr1Var2.getCurrentPosition();
                break;
            case 3:
                y87 y87Var = (y87) obj;
                y87Var.e.setSelectedTab(y87Var.f.getPositionAnimated());
                View[] viewArr = this.e;
                View view = viewArr[0];
                if (view instanceof s87) {
                    ((s87) view).e.F();
                }
                View view2 = viewArr[1];
                if (view2 instanceof s87) {
                    ((s87) view2).e.F();
                    break;
                }
                break;
            case 4:
                ((no7) obj).b.invalidate();
                break;
            case 5:
                rq7 rq7Var = (rq7) obj;
                fq7 fq7Var = rq7Var.y;
                if (fq7Var != null && (tr1Var = rq7Var.x) != null && !fq7Var.T) {
                    int currentPosition = tr1Var.getCurrentPosition();
                    float positionAnimated = rq7Var.x.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    fq7 fq7Var2 = rq7Var.y;
                    if (abs < 0.001f) {
                        fq7Var2.j(1.0f, currentPosition);
                    } else {
                        fq7Var2.j(abs, positionAnimated > f ? currentPosition + 1 : currentPosition - 1);
                    }
                }
                rq7Var.m2();
                int currentPosition2 = getCurrentPosition();
                rq7Var.J1(currentPosition2);
                if (currentPosition2 != rq7Var.k0 && (currentPosition2 == 0 || currentPosition2 == 1)) {
                    rq7Var.k0 = currentPosition2;
                    if (!rq7Var.l0) {
                        rq7Var.m0 = true;
                        i = ((e) rq7Var).currentAccount;
                        boolean z2 = currentPosition2 == 1;
                        ir7 e = ir7.e(i);
                        if (e.c != z2) {
                            e.c = z2;
                            e.q(i);
                            k6e k6eVar = new k6e();
                            k6eVar.open_added = z2;
                            ConnectionsManager.getInstance(i).sendRequest(k6eVar, new kx0(i, (byte) 4));
                        }
                    }
                }
                if (currentPosition2 != rq7Var.h0) {
                    rq7Var.h0 = currentPosition2;
                    rq7Var.A1(currentPosition2);
                    rq7Var.d2(currentPosition2);
                    rq7Var.j2(currentPosition2, true);
                    rq7Var.h2(true);
                    break;
                }
                break;
            case 6:
                w98 w98Var = (w98) obj;
                float positionAnimated2 = w98Var.M.getPositionAnimated();
                w98Var.Q.setSelected(positionAnimated2);
                w98Var.e.setProgressToGradient(1.0f - o3i.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                w98Var.S0();
                o98 N0 = w98Var.N0();
                k61 k61Var = w98Var.U;
                if (k61Var != null && N0 != null && N0 != w98Var.V) {
                    w98Var.V = N0;
                    nw3 nw3Var = N0.e;
                    k61Var.i((CharSequence) nw3Var.b, true, true);
                    w98Var.U.g((SpannableStringBuilder) nw3Var.c, true);
                    break;
                }
                break;
            case 7:
                ((sn8) obj).e();
                break;
            case 8:
                ((bg9) obj).b.invalidate();
                break;
            case 10:
                ((tcb) obj).b.invalidate();
                break;
            case 11:
                ((l0f) obj).e();
                break;
            case 12:
                wzf wzfVar = (wzf) obj;
                wzfVar.u1();
                y1g y1gVar = wzfVar.s0;
                if (y1gVar != null && y1gVar.l1) {
                    y1gVar.h0();
                    break;
                }
                break;
        }
    }

    @Override // urf
    public final void w(int i) {
        o2g o2gVar;
        switch (this.c0) {
            case 12:
                wzf wzfVar = (wzf) this.d0;
                wzfVar.n0 = i;
                if (i != 1 && (o2gVar = wzfVar.r0) != null) {
                    o2gVar.b(false);
                }
                if (i == 1) {
                    wzfVar.A0.post(new hyf(wzfVar, (byte) 9));
                    break;
                }
                break;
        }
    }

    @Override // urf
    public final void y(int i) {
        switch (this.c0) {
            case 0:
                if (i == 0) {
                    wu1 wu1Var = (wu1) this.d0;
                    if (wu1Var.L1) {
                        wu1Var.L1 = false;
                        wu1Var.J1.h.clear();
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tr1(Object obj, Context context, wue wueVar, byte b) {
        super(context, wueVar);
        this.c0 = b;
        this.d0 = obj;
    }
}
