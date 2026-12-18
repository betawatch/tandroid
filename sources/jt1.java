// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class jt1 extends p3d {
    public final /* synthetic */ byte c0;
    public final /* synthetic */ Object d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jt1(byte b, Context context, Object obj) {
        super(context, null);
        this.c0 = b;
        this.d0 = obj;
    }

    @Override // p3d
    public final void A(int i) {
        switch (this.c0) {
            case 0:
                if (i == 0) {
                    zw1 zw1Var = (zw1) this.d0;
                    if (zw1Var.K1) {
                        zw1Var.K1 = false;
                        zw1Var.I1.h.clear();
                        break;
                    }
                }
                break;
        }
    }

    @Override // p3d
    public final int H() {
        switch (this.c0) {
            case 10:
                return 12;
            default:
                return super.H();
        }
    }

    @Override // p3d, android.view.View
    public final boolean canScrollHorizontally(int i) {
        switch (this.c0) {
            case 4:
                return false;
            default:
                return super.canScrollHorizontally(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    @Override // p3d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(MotionEvent motionEvent) {
        byte b;
        View H;
        int U;
        byte b2 = this.c0;
        Object obj = this.d0;
        switch (b2) {
            case 0:
                lt1 lt1Var = ((zw1) obj).H1;
                return lt1Var != null && lt1Var.b > 0.5f;
            case 8:
                urb urbVar = (urb) obj;
                View currentView = urbVar.k1.getCurrentView();
                if (currentView instanceof prb) {
                    if (getCurrentPosition() > 0) {
                        urbVar.A0();
                    } else {
                        prb prbVar = (prb) currentView;
                        ArrayList arrayList = prbVar.P;
                        bn9 bn9Var = prbVar.f;
                        if (prbVar.a == 0 && motionEvent != null && (H = bn9Var.H(motionEvent.getX(), motionEvent.getY() - prbVar.e.getPaddingTop())) != null && (U = RecyclerView.U(H)) >= 0 && U < arrayList.size()) {
                            erb erbVar = (erb) arrayList.get(U);
                            if (erbVar.a == 3 && !erbVar.n) {
                                boolean z = on6.a0;
                                float x = motionEvent.getX();
                                if (!z ? x > cm.M(100.0f) : x < prbVar.getWidth() - cm.M(100.0f)) {
                                    b = erbVar.i;
                                    if (b != -1) {
                                        urbVar.F1 = b;
                                        if (b == 3) {
                                            if (!urbVar.q1.isEmpty() && !urbVar.r1.isEmpty()) {
                                                urbVar.G1 = b;
                                            }
                                        } else if (b != 4) {
                                            urbVar.G1 = b;
                                        } else if (!urbVar.m1.isEmpty() && !urbVar.n1.isEmpty()) {
                                            urbVar.G1 = b;
                                        }
                                        prbVar.g(true);
                                        prbVar.f(true);
                                    }
                                    if (b != -1) {
                                        return false;
                                    }
                                    urbVar.A0();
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
                return super.f(motionEvent);
        }
    }

    @Override // p3d
    public final boolean i(MotionEvent motionEvent) {
        switch (this.c0) {
            case 1:
                return getCurrentPosition() != 2;
            case 4:
                pz7 pz7Var = (pz7) this.d0;
                lz7[] lz7VarArr = pz7Var.b;
                int length = lz7VarArr.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        kz7 kz7Var = lz7VarArr[i].g;
                        if (!wz8.B(kz7Var) || !kz7Var.y3) {
                            i++;
                        }
                    } else if (!pz7Var.i1(false)) {
                        return true;
                    }
                }
                return false;
            default:
                return super.i(motionEvent);
        }
    }

    @Override // p3d
    public final boolean j(MotionEvent motionEvent) {
        switch (this.c0) {
            case 1:
            case 4:
            case 7:
                return false;
            default:
                return super.j(motionEvent);
        }
    }

    @Override // p3d, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.c0) {
            case 0:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // p3d
    public final void t(View view, View view2, int i, int i2) {
        switch (this.c0) {
            case 8:
                urb urbVar = (urb) this.d0;
                if (urbVar.d) {
                    urbVar.A0();
                    break;
                }
                break;
        }
    }

    @Override // p3d
    public final void u() {
        switch (this.c0) {
            case 1:
                if (getCurrentPosition() == 1) {
                    ((ns2) this.d0).t1.d.k3.O(false);
                    break;
                }
                break;
        }
    }

    @Override // p3d
    public final void v() {
        mr9 mr9Var;
        switch (this.c0) {
            case 4:
                pz7 pz7Var = (pz7) this.d0;
                if (pz7Var.Q && TextUtils.isEmpty(pz7Var.U)) {
                    pz7Var.F0();
                    break;
                }
                break;
            case 7:
                if ((getCurrentView() instanceof nr9) && (mr9Var = ((nr9) getCurrentView()).n) != null) {
                    cm.w1(mr9Var);
                    break;
                }
                break;
        }
    }

    @Override // p3d
    public final void w(boolean z) {
        int i;
        jt1 jt1Var;
        byte b = this.c0;
        Object obj = this.d0;
        switch (b) {
            case 0:
                ((zw1) obj).D5();
                break;
            case 1:
                ((ns2) obj).b.invalidate();
                break;
            case 2:
                v24 v24Var = (v24) obj;
                jt1 jt1Var2 = v24Var.o1;
                u24 u24Var = v24Var.p1;
                if (u24Var != null) {
                    u24Var.J = jt1Var2.getPositionAnimated();
                    u24Var.invalidate();
                }
                v24Var.b.invalidate();
                invalidate();
                v24.B1 = jt1Var2.getCurrentPosition();
                break;
            case 3:
                ((mx7) obj).b.invalidate();
                break;
            case 4:
                pz7 pz7Var = (pz7) obj;
                dz7 dz7Var = pz7Var.y;
                if (dz7Var != null && (jt1Var = pz7Var.x) != null && !dz7Var.T) {
                    int currentPosition = jt1Var.getCurrentPosition();
                    float positionAnimated = pz7Var.x.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    dz7 dz7Var2 = pz7Var.y;
                    if (abs < 0.001f) {
                        dz7Var2.j(1.0f, currentPosition);
                    } else {
                        dz7Var2.j(abs, positionAnimated > f ? currentPosition + 1 : currentPosition - 1);
                    }
                }
                pz7Var.m2();
                int currentPosition2 = getCurrentPosition();
                pz7Var.L1(currentPosition2);
                if (currentPosition2 != pz7Var.i0 && (currentPosition2 == 0 || currentPosition2 == 1)) {
                    pz7Var.i0 = currentPosition2;
                    if (!pz7Var.j0) {
                        pz7Var.k0 = true;
                        i = ((e) pz7Var).currentAccount;
                        boolean z2 = currentPosition2 == 1;
                        h08 e = h08.e(i);
                        if (e.c != z2) {
                            e.c = z2;
                            e.q(i);
                            TL_feed.TL_feed_setSelectedTab tL_feed_setSelectedTab = new TL_feed.TL_feed_setSelectedTab();
                            tL_feed_setSelectedTab.open_added = z2;
                            ConnectionsManager.getInstance(i).sendRequest(tL_feed_setSelectedTab, new by0(i, (byte) 4));
                        }
                    }
                }
                if (currentPosition2 != pz7Var.h0) {
                    pz7Var.h0 = currentPosition2;
                    pz7Var.D1(currentPosition2);
                    pz7Var.d2(currentPosition2);
                    pz7Var.j2(currentPosition2, true);
                    pz7Var.h2(true);
                    break;
                }
                break;
            case 5:
                qj8 qj8Var = (qj8) obj;
                float positionAnimated2 = qj8Var.M.getPositionAnimated();
                qj8Var.Q.setSelected(positionAnimated2);
                qj8Var.e.setProgressToGradient(1.0f - dff.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                qj8Var.S0();
                jj8 N0 = qj8Var.N0();
                f71 f71Var = qj8Var.U;
                if (f71Var != null && N0 != null && N0 != qj8Var.V) {
                    qj8Var.V = N0;
                    bb4 bb4Var = N0.e;
                    f71Var.i((CharSequence) bb4Var.b, true, true);
                    qj8Var.U.g((SpannableStringBuilder) bb4Var.c, true);
                    break;
                }
                break;
            case 6:
                ((xx8) obj).e();
                break;
            case 7:
                ((or9) obj).b.invalidate();
                break;
            case 8:
                ((urb) obj).b.invalidate();
                break;
            case 9:
                ((ecc) obj).e();
                break;
            default:
                vbd vbdVar = (vbd) obj;
                vbdVar.r1();
                zdd zddVar = vbdVar.s0;
                if (zddVar != null && zddVar.l1) {
                    zddVar.h0();
                    break;
                }
                break;
        }
    }

    @Override // p3d
    public final void y(int i) {
        ped pedVar;
        switch (this.c0) {
            case 10:
                vbd vbdVar = (vbd) this.d0;
                vbdVar.n0 = i;
                if (i != 1 && (pedVar = vbdVar.r0) != null) {
                    pedVar.b(false);
                }
                if (i == 1) {
                    vbdVar.A0.post(new dad(vbdVar, (byte) 9));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jt1(e eVar, Context context, f6c f6cVar, byte b) {
        super(context, f6cVar);
        this.c0 = b;
        this.d0 = eVar;
    }
}
