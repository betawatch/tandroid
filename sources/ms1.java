// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ms1 extends tff {
    public final /* synthetic */ byte c0;
    public final /* synthetic */ Object d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ms1(byte b, Context context, Object obj) {
        super(context, null);
        this.c0 = b;
        this.d0 = obj;
    }

    @Override // tff
    public final void A(int i) {
        switch (this.c0) {
            case 0:
                if (i == 0) {
                    yv1 yv1Var = (yv1) this.d0;
                    if (yv1Var.L1) {
                        yv1Var.L1 = false;
                        yv1Var.J1.h.clear();
                        break;
                    }
                }
                break;
        }
    }

    @Override // tff
    public final int H() {
        switch (this.c0) {
            case 11:
                return 12;
            default:
                return super.H();
        }
    }

    @Override // tff, android.view.View
    public final boolean canScrollHorizontally(int i) {
        switch (this.c0) {
            case 5:
                return false;
            default:
                return super.canScrollHorizontally(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    @Override // tff
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(MotionEvent motionEvent) {
        byte b;
        View H;
        int U;
        byte b2 = this.c0;
        Object obj = this.d0;
        switch (b2) {
            case 0:
                ps1 ps1Var = ((yv1) obj).I1;
                return ps1Var != null && ps1Var.b > 0.5f;
            case 9:
                cib cibVar = (cib) obj;
                View currentView = cibVar.k1.getCurrentView();
                if (currentView instanceof xhb) {
                    if (getCurrentPosition() > 0) {
                        cibVar.B0();
                    } else {
                        xhb xhbVar = (xhb) currentView;
                        ArrayList arrayList = xhbVar.P;
                        kf9 kf9Var = xhbVar.f;
                        if (xhbVar.a == 0 && motionEvent != null && (H = kf9Var.H(motionEvent.getX(), motionEvent.getY() - xhbVar.e.getPaddingTop())) != null && (U = RecyclerView.U(H)) >= 0 && U < arrayList.size()) {
                            nhb nhbVar = (nhb) arrayList.get(U);
                            if (nhbVar.a == 3 && !nhbVar.n) {
                                boolean z = ki6.a0;
                                float x = motionEvent.getX();
                                if (!z ? x > nm.M(100.0f) : x < xhbVar.getWidth() - nm.M(100.0f)) {
                                    b = nhbVar.i;
                                    if (b != -1) {
                                        cibVar.F1 = b;
                                        if (b == 3) {
                                            if (!cibVar.q1.isEmpty() && !cibVar.r1.isEmpty()) {
                                                cibVar.G1 = b;
                                            }
                                        } else if (b != 4) {
                                            cibVar.G1 = b;
                                        } else if (!cibVar.m1.isEmpty() && !cibVar.n1.isEmpty()) {
                                            cibVar.G1 = b;
                                        }
                                        xhbVar.g(true);
                                        xhbVar.f(true);
                                    }
                                    if (b != -1) {
                                        return false;
                                    }
                                    cibVar.B0();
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
                return super.d(motionEvent);
        }
    }

    @Override // tff
    public final boolean f(MotionEvent motionEvent) {
        switch (this.c0) {
            case 1:
                return getCurrentPosition() != 2;
            case 5:
                st7 st7Var = (st7) this.d0;
                ot7[] ot7VarArr = st7Var.b;
                int length = ot7VarArr.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        nt7 nt7Var = ot7VarArr[i].h;
                        if (!vs8.B(nt7Var) || !nt7Var.x3) {
                            i++;
                        }
                    } else if (!st7Var.f1(false)) {
                        return true;
                    }
                }
                return false;
            default:
                return super.f(motionEvent);
        }
    }

    @Override // tff
    public final boolean h(MotionEvent motionEvent) {
        switch (this.c0) {
            case 1:
            case 5:
            case 8:
                return false;
            default:
                return super.h(motionEvent);
        }
    }

    @Override // tff, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        switch (this.c0) {
            case 0:
                return false;
            case 3:
                wb7 wb7Var = (wb7) this.d0;
                int i = 0;
                while (true) {
                    View[] viewArr = wb7Var.f.e;
                    if (i < viewArr.length) {
                        View view = viewArr[i];
                        if (view != null) {
                            qb7 qb7Var = (qb7) view;
                            if (qb7Var.a == 0) {
                                z = qb7Var.e.i;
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
                return B(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // tff
    public final void t(View view, View view2, int i, int i2) {
        switch (this.c0) {
            case 9:
                cib cibVar = (cib) this.d0;
                if (cibVar.d) {
                    cibVar.B0();
                    break;
                }
                break;
        }
    }

    @Override // tff
    public final void u() {
        switch (this.c0) {
            case 1:
                if (getCurrentPosition() == 1) {
                    ((tq2) this.d0).t1.d.j3.O(false);
                    break;
                }
                break;
            case 3:
                View view = this.e[0];
                if (view instanceof qb7) {
                    ((qb7) view).e.U();
                    break;
                }
                break;
        }
    }

    @Override // tff
    public final void v() {
        yf1 yf1Var;
        switch (this.c0) {
            case 5:
                st7 st7Var = (st7) this.d0;
                if (st7Var.Q && TextUtils.isEmpty(st7Var.U)) {
                    st7Var.E0();
                    break;
                }
                break;
            case 8:
                if ((getCurrentView() instanceof tj9) && (yf1Var = ((tj9) getCurrentView()).n) != null) {
                    nm.x1(yf1Var);
                    break;
                }
                break;
        }
    }

    @Override // tff
    public final void w(boolean z) {
        int i;
        ms1 ms1Var;
        byte b = this.c0;
        Object obj = this.d0;
        switch (b) {
            case 0:
                ((yv1) obj).E5();
                break;
            case 1:
                ((tq2) obj).b.invalidate();
                break;
            case 2:
                v04 v04Var = (v04) obj;
                ms1 ms1Var2 = v04Var.o1;
                u04 u04Var = v04Var.p1;
                if (u04Var != null) {
                    u04Var.J = ms1Var2.getPositionAnimated();
                    u04Var.invalidate();
                }
                v04Var.b.invalidate();
                invalidate();
                v04.B1 = ms1Var2.getCurrentPosition();
                break;
            case 3:
                wb7 wb7Var = (wb7) obj;
                wb7Var.e.setSelectedTab(wb7Var.f.getPositionAnimated());
                View[] viewArr = this.e;
                View view = viewArr[0];
                if (view instanceof qb7) {
                    ((qb7) view).e.F();
                }
                View view2 = viewArr[1];
                if (view2 instanceof qb7) {
                    ((qb7) view2).e.F();
                    break;
                }
                break;
            case 4:
                ((or7) obj).b.invalidate();
                break;
            case 5:
                st7 st7Var = (st7) obj;
                gt7 gt7Var = st7Var.y;
                if (gt7Var != null && (ms1Var = st7Var.x) != null && !gt7Var.T) {
                    int currentPosition = ms1Var.getCurrentPosition();
                    float positionAnimated = st7Var.x.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    gt7 gt7Var2 = st7Var.y;
                    if (abs < 0.001f) {
                        gt7Var2.j(1.0f, currentPosition);
                    } else {
                        gt7Var2.j(abs, positionAnimated > f ? currentPosition + 1 : currentPosition - 1);
                    }
                }
                st7Var.m2();
                int currentPosition2 = getCurrentPosition();
                st7Var.J1(currentPosition2);
                if (currentPosition2 != st7Var.k0 && (currentPosition2 == 0 || currentPosition2 == 1)) {
                    st7Var.k0 = currentPosition2;
                    if (!st7Var.l0) {
                        st7Var.m0 = true;
                        i = ((e) st7Var).currentAccount;
                        boolean z2 = currentPosition2 == 1;
                        ju7 e = ju7.e(i);
                        if (e.c != z2) {
                            e.c = z2;
                            e.q(i);
                            nud nudVar = new nud();
                            nudVar.open_added = z2;
                            ConnectionsManager.getInstance(i).sendRequest(nudVar, new vx0(i, (byte) 4));
                        }
                    }
                }
                if (currentPosition2 != st7Var.h0) {
                    st7Var.h0 = currentPosition2;
                    st7Var.A1(currentPosition2);
                    st7Var.d2(currentPosition2);
                    st7Var.j2(currentPosition2, true);
                    st7Var.h2(true);
                    break;
                }
                break;
            case 6:
                uc8 uc8Var = (uc8) obj;
                float positionAnimated2 = uc8Var.M.getPositionAnimated();
                uc8Var.Q.setSelected(positionAnimated2);
                uc8Var.e.setProgressToGradient(1.0f - trh.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                uc8Var.S0();
                mc8 N0 = uc8Var.N0();
                v61 v61Var = uc8Var.U;
                if (v61Var != null && N0 != null && N0 != uc8Var.V) {
                    uc8Var.V = N0;
                    jf4 jf4Var = N0.e;
                    v61Var.i((CharSequence) jf4Var.b, true, true);
                    uc8Var.U.g((SpannableStringBuilder) jf4Var.c, true);
                    break;
                }
                break;
            case 7:
                ((vq8) obj).e();
                break;
            case 8:
                ((uj9) obj).b.invalidate();
                break;
            case 9:
                ((cib) obj).b.invalidate();
                break;
            case 10:
                ((ooe) obj).e();
                break;
            default:
                cof cofVar = (cof) obj;
                cofVar.u1();
                hqf hqfVar = cofVar.s0;
                if (hqfVar != null && hqfVar.l1) {
                    hqfVar.h0();
                    break;
                }
                break;
        }
    }

    @Override // tff
    public final void y(int i) {
        xqf xqfVar;
        switch (this.c0) {
            case 11:
                cof cofVar = (cof) this.d0;
                cofVar.n0 = i;
                if (i != 1 && (xqfVar = cofVar.r0) != null) {
                    xqfVar.b(false);
                }
                if (i == 1) {
                    cofVar.A0.post(new kmf(cofVar, (byte) 9));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ms1(Object obj, Context context, wie wieVar, byte b) {
        super(context, wieVar);
        this.c0 = b;
        this.d0 = obj;
    }
}
