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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class os1 extends qjf {
    public final /* synthetic */ byte c0;
    public final /* synthetic */ Object d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ os1(byte b, Context context, Object obj) {
        super(context, null);
        this.c0 = b;
        this.d0 = obj;
    }

    @Override // qjf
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

    @Override // qjf
    public final int H() {
        switch (this.c0) {
            case 11:
                return 12;
            default:
                return super.H();
        }
    }

    @Override // qjf, android.view.View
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
    @Override // qjf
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
                rs1 rs1Var = ((yv1) obj).I1;
                return rs1Var != null && rs1Var.b > 0.5f;
            case 9:
                xjb xjbVar = (xjb) obj;
                View currentView = xjbVar.k1.getCurrentView();
                if (currentView instanceof sjb) {
                    if (getCurrentPosition() > 0) {
                        xjbVar.B0();
                    } else {
                        sjb sjbVar = (sjb) currentView;
                        ArrayList arrayList = sjbVar.P;
                        ch9 ch9Var = sjbVar.f;
                        if (sjbVar.a == 0 && motionEvent != null && (H = ch9Var.H(motionEvent.getX(), motionEvent.getY() - sjbVar.e.getPaddingTop())) != null && (U = RecyclerView.U(H)) >= 0 && U < arrayList.size()) {
                            ijb ijbVar = (ijb) arrayList.get(U);
                            if (ijbVar.a == 3 && !ijbVar.n) {
                                boolean z = fj6.a0;
                                float x = motionEvent.getX();
                                if (!z ? x > nm.M(100.0f) : x < sjbVar.getWidth() - nm.M(100.0f)) {
                                    b = ijbVar.i;
                                    if (b != -1) {
                                        xjbVar.F1 = b;
                                        if (b == 3) {
                                            if (!xjbVar.q1.isEmpty() && !xjbVar.r1.isEmpty()) {
                                                xjbVar.G1 = b;
                                            }
                                        } else if (b != 4) {
                                            xjbVar.G1 = b;
                                        } else if (!xjbVar.m1.isEmpty() && !xjbVar.n1.isEmpty()) {
                                            xjbVar.G1 = b;
                                        }
                                        sjbVar.g(true);
                                        sjbVar.f(true);
                                    }
                                    if (b != -1) {
                                        return false;
                                    }
                                    xjbVar.B0();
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

    @Override // qjf
    public final boolean f(MotionEvent motionEvent) {
        switch (this.c0) {
            case 1:
                return getCurrentPosition() != 2;
            case 5:
                xu7 xu7Var = (xu7) this.d0;
                tu7[] tu7VarArr = xu7Var.b;
                int length = tu7VarArr.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        su7 su7Var = tu7VarArr[i].h;
                        if (!nu8.B(su7Var) || !su7Var.x3) {
                            i++;
                        }
                    } else if (!xu7Var.f1(false)) {
                        return true;
                    }
                }
                return false;
            default:
                return super.f(motionEvent);
        }
    }

    @Override // qjf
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

    @Override // qjf, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        switch (this.c0) {
            case 0:
                return false;
            case 3:
                cd7 cd7Var = (cd7) this.d0;
                int i = 0;
                while (true) {
                    View[] viewArr = cd7Var.f.e;
                    if (i < viewArr.length) {
                        View view = viewArr[i];
                        if (view != null) {
                            wc7 wc7Var = (wc7) view;
                            if (wc7Var.a == 0) {
                                z = wc7Var.e.i;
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

    @Override // qjf
    public final void t(View view, View view2, int i, int i2) {
        switch (this.c0) {
            case 9:
                xjb xjbVar = (xjb) this.d0;
                if (xjbVar.d) {
                    xjbVar.B0();
                    break;
                }
                break;
        }
    }

    @Override // qjf
    public final void u() {
        switch (this.c0) {
            case 1:
                if (getCurrentPosition() == 1) {
                    ((uq2) this.d0).t1.d.j3.O(false);
                    break;
                }
                break;
            case 3:
                View view = this.e[0];
                if (view instanceof wc7) {
                    ((wc7) view).e.U();
                    break;
                }
                break;
        }
    }

    @Override // qjf
    public final void v() {
        zf1 zf1Var;
        switch (this.c0) {
            case 5:
                xu7 xu7Var = (xu7) this.d0;
                if (xu7Var.Q && TextUtils.isEmpty(xu7Var.U)) {
                    xu7Var.E0();
                    break;
                }
                break;
            case 8:
                if ((getCurrentView() instanceof ll9) && (zf1Var = ((ll9) getCurrentView()).n) != null) {
                    nm.x1(zf1Var);
                    break;
                }
                break;
        }
    }

    @Override // qjf
    public final void w(boolean z) {
        int i;
        os1 os1Var;
        byte b = this.c0;
        Object obj = this.d0;
        switch (b) {
            case 0:
                ((yv1) obj).E5();
                break;
            case 1:
                ((uq2) obj).b.invalidate();
                break;
            case 2:
                w04 w04Var = (w04) obj;
                os1 os1Var2 = w04Var.o1;
                v04 v04Var = w04Var.p1;
                if (v04Var != null) {
                    v04Var.J = os1Var2.getPositionAnimated();
                    v04Var.invalidate();
                }
                w04Var.b.invalidate();
                invalidate();
                w04.B1 = os1Var2.getCurrentPosition();
                break;
            case 3:
                cd7 cd7Var = (cd7) obj;
                cd7Var.e.setSelectedTab(cd7Var.f.getPositionAnimated());
                View[] viewArr = this.e;
                View view = viewArr[0];
                if (view instanceof wc7) {
                    ((wc7) view).e.F();
                }
                View view2 = viewArr[1];
                if (view2 instanceof wc7) {
                    ((wc7) view2).e.F();
                    break;
                }
                break;
            case 4:
                ((ts7) obj).b.invalidate();
                break;
            case 5:
                xu7 xu7Var = (xu7) obj;
                lu7 lu7Var = xu7Var.y;
                if (lu7Var != null && (os1Var = xu7Var.x) != null && !lu7Var.T) {
                    int currentPosition = os1Var.getCurrentPosition();
                    float positionAnimated = xu7Var.x.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    lu7 lu7Var2 = xu7Var.y;
                    if (abs < 0.001f) {
                        lu7Var2.j(1.0f, currentPosition);
                    } else {
                        lu7Var2.j(abs, positionAnimated > f ? currentPosition + 1 : currentPosition - 1);
                    }
                }
                xu7Var.m2();
                int currentPosition2 = getCurrentPosition();
                xu7Var.J1(currentPosition2);
                if (currentPosition2 != xu7Var.k0 && (currentPosition2 == 0 || currentPosition2 == 1)) {
                    xu7Var.k0 = currentPosition2;
                    if (!xu7Var.l0) {
                        xu7Var.m0 = true;
                        i = ((e) xu7Var).currentAccount;
                        boolean z2 = currentPosition2 == 1;
                        rv7 e = rv7.e(i);
                        if (e.c != z2) {
                            e.c = z2;
                            e.q(i);
                            ixd ixdVar = new ixd();
                            ixdVar.open_added = z2;
                            ConnectionsManager.getInstance(i).sendRequest(ixdVar, new vx0(i, (byte) 4));
                        }
                    }
                }
                if (currentPosition2 != xu7Var.h0) {
                    xu7Var.h0 = currentPosition2;
                    xu7Var.A1(currentPosition2);
                    xu7Var.d2(currentPosition2);
                    xu7Var.j2(currentPosition2, true);
                    xu7Var.h2(true);
                    break;
                }
                break;
            case 6:
                ne8 ne8Var = (ne8) obj;
                float positionAnimated2 = ne8Var.M.getPositionAnimated();
                ne8Var.Q.setSelected(positionAnimated2);
                ne8Var.e.setProgressToGradient(1.0f - mvh.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                ne8Var.S0();
                fe8 N0 = ne8Var.N0();
                w61 w61Var = ne8Var.U;
                if (w61Var != null && N0 != null && N0 != ne8Var.V) {
                    ne8Var.V = N0;
                    kf4 kf4Var = N0.e;
                    w61Var.i((CharSequence) kf4Var.b, true, true);
                    ne8Var.U.g((SpannableStringBuilder) kf4Var.c, true);
                    break;
                }
                break;
            case 7:
                ((ns8) obj).e();
                break;
            case 8:
                ((ml9) obj).b.invalidate();
                break;
            case 9:
                ((xjb) obj).b.invalidate();
                break;
            case 10:
                ((pre) obj).e();
                break;
            default:
                wrf wrfVar = (wrf) obj;
                wrfVar.u1();
                auf aufVar = wrfVar.s0;
                if (aufVar != null && aufVar.l1) {
                    aufVar.h0();
                    break;
                }
                break;
        }
    }

    @Override // qjf
    public final void y(int i) {
        quf qufVar;
        switch (this.c0) {
            case 11:
                wrf wrfVar = (wrf) this.d0;
                wrfVar.n0 = i;
                if (i != 1 && (qufVar = wrfVar.r0) != null) {
                    qufVar.b(false);
                }
                if (i == 1) {
                    wrfVar.A0.post(new eqf(wrfVar, (byte) 9));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ os1(Object obj, Context context, ule uleVar, byte b) {
        super(context, uleVar);
        this.c0 = b;
        this.d0 = obj;
    }
}
