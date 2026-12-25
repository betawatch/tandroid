// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_feed_setSelectedTab;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class eu1 extends o4d {
    public final /* synthetic */ byte c0;
    public final /* synthetic */ Object d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eu1(byte b, Context context, Object obj) {
        super(context, null);
        this.c0 = b;
        this.d0 = obj;
    }

    @Override // o4d
    public final void A(int i) {
        switch (this.c0) {
            case 0:
                if (i == 0) {
                    wx1 wx1Var = (wx1) this.d0;
                    if (wx1Var.L1) {
                        wx1Var.L1 = false;
                        wx1Var.J1.h.clear();
                        break;
                    }
                }
                break;
        }
    }

    @Override // o4d
    public final int H() {
        switch (this.c0) {
            case 10:
                return 12;
            default:
                return super.H();
        }
    }

    @Override // o4d, android.view.View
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
    @Override // o4d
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
                hu1 hu1Var = ((wx1) obj).I1;
                return hu1Var != null && hu1Var.b > 0.5f;
            case 8:
                ysb ysbVar = (ysb) obj;
                View currentView = ysbVar.k1.getCurrentView();
                if (currentView instanceof ssb) {
                    if (getCurrentPosition() > 0) {
                        ysbVar.B0();
                    } else {
                        ssb ssbVar = (ssb) currentView;
                        ArrayList arrayList = ssbVar.P;
                        un9 un9Var = ssbVar.f;
                        if (ssbVar.a == 0 && motionEvent != null && (H = un9Var.H(motionEvent.getX(), motionEvent.getY() - ssbVar.e.getPaddingTop())) != null && (U = RecyclerView.U(H)) >= 0 && U < arrayList.size()) {
                            isb isbVar = (isb) arrayList.get(U);
                            if (isbVar.a == 3 && !isbVar.n) {
                                boolean z = uo6.a0;
                                float x = motionEvent.getX();
                                if (!z ? x > cn.M(100.0f) : x < ssbVar.getWidth() - cn.M(100.0f)) {
                                    b = isbVar.i;
                                    if (b != -1) {
                                        ysbVar.F1 = b;
                                        if (b == 3) {
                                            if (!ysbVar.q1.isEmpty() && !ysbVar.r1.isEmpty()) {
                                                ysbVar.G1 = b;
                                            }
                                        } else if (b != 4) {
                                            ysbVar.G1 = b;
                                        } else if (!ysbVar.m1.isEmpty() && !ysbVar.n1.isEmpty()) {
                                            ysbVar.G1 = b;
                                        }
                                        ssbVar.g(true);
                                        ssbVar.f(true);
                                    }
                                    if (b != -1) {
                                        return false;
                                    }
                                    ysbVar.B0();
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

    @Override // o4d
    public final boolean h(MotionEvent motionEvent) {
        switch (this.c0) {
            case 1:
                return getCurrentPosition() != 2;
            case 4:
                o08 o08Var = (o08) this.d0;
                k08[] k08VarArr = o08Var.b;
                int length = k08VarArr.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        j08 j08Var = k08VarArr[i].h;
                        if (!k09.B(j08Var) || !j08Var.x3) {
                            i++;
                        }
                    } else if (!o08Var.f1(false)) {
                        return true;
                    }
                }
                return false;
            default:
                return super.h(motionEvent);
        }
    }

    @Override // o4d
    public final boolean i(MotionEvent motionEvent) {
        switch (this.c0) {
            case 1:
            case 4:
            case 7:
                return false;
            default:
                return super.i(motionEvent);
        }
    }

    @Override // o4d, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.c0) {
            case 0:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // o4d
    public final void t(View view, View view2, int i, int i2) {
        switch (this.c0) {
            case 8:
                ysb ysbVar = (ysb) this.d0;
                if (ysbVar.d) {
                    ysbVar.B0();
                    break;
                }
                break;
        }
    }

    @Override // o4d
    public final void u() {
        switch (this.c0) {
            case 1:
                if (getCurrentPosition() == 1) {
                    ((ot2) this.d0).t1.d.j3.O(false);
                    break;
                }
                break;
        }
    }

    @Override // o4d
    public final void v() {
        es9 es9Var;
        switch (this.c0) {
            case 4:
                o08 o08Var = (o08) this.d0;
                if (o08Var.Q && TextUtils.isEmpty(o08Var.U)) {
                    o08Var.E0();
                    break;
                }
                break;
            case 7:
                if ((getCurrentView() instanceof fs9) && (es9Var = ((fs9) getCurrentView()).n) != null) {
                    cn.x1(es9Var);
                    break;
                }
                break;
        }
    }

    @Override // o4d
    public final void w(boolean z) {
        int i;
        eu1 eu1Var;
        byte b = this.c0;
        Object obj = this.d0;
        switch (b) {
            case 0:
                ((wx1) obj).D5();
                break;
            case 1:
                ((ot2) obj).b.invalidate();
                break;
            case 2:
                b44 b44Var = (b44) obj;
                eu1 eu1Var2 = b44Var.o1;
                a44 a44Var = b44Var.p1;
                if (a44Var != null) {
                    a44Var.J = eu1Var2.getPositionAnimated();
                    a44Var.invalidate();
                }
                b44Var.b.invalidate();
                invalidate();
                b44.B1 = eu1Var2.getCurrentPosition();
                break;
            case 3:
                ((jy7) obj).b.invalidate();
                break;
            case 4:
                o08 o08Var = (o08) obj;
                c08 c08Var = o08Var.y;
                if (c08Var != null && (eu1Var = o08Var.x) != null && !c08Var.T) {
                    int currentPosition = eu1Var.getCurrentPosition();
                    float positionAnimated = o08Var.x.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    c08 c08Var2 = o08Var.y;
                    if (abs < 0.001f) {
                        c08Var2.j(1.0f, currentPosition);
                    } else {
                        c08Var2.j(abs, positionAnimated > f ? currentPosition + 1 : currentPosition - 1);
                    }
                }
                o08Var.m2();
                int currentPosition2 = getCurrentPosition();
                o08Var.J1(currentPosition2);
                if (currentPosition2 != o08Var.k0 && (currentPosition2 == 0 || currentPosition2 == 1)) {
                    o08Var.k0 = currentPosition2;
                    if (!o08Var.l0) {
                        o08Var.m0 = true;
                        i = ((e) o08Var).currentAccount;
                        boolean z2 = currentPosition2 == 1;
                        g18 e = g18.e(i);
                        if (e.c != z2) {
                            e.c = z2;
                            e.q(i);
                            TLMethod_feed_setSelectedTab tLMethod_feed_setSelectedTab = new TLMethod_feed_setSelectedTab();
                            tLMethod_feed_setSelectedTab.open_added = z2;
                            ConnectionsManager.getInstance(i).sendRequest(tLMethod_feed_setSelectedTab, new zy0(i, (byte) 4));
                        }
                    }
                }
                if (currentPosition2 != o08Var.h0) {
                    o08Var.h0 = currentPosition2;
                    o08Var.A1(currentPosition2);
                    o08Var.d2(currentPosition2);
                    o08Var.j2(currentPosition2, true);
                    o08Var.h2(true);
                    break;
                }
                break;
            case 5:
                ck8 ck8Var = (ck8) obj;
                float positionAnimated2 = ck8Var.M.getPositionAnimated();
                ck8Var.Q.setSelected(positionAnimated2);
                ck8Var.e.setProgressToGradient(1.0f - igf.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                ck8Var.S0();
                vj8 N0 = ck8Var.N0();
                d81 d81Var = ck8Var.U;
                if (d81Var != null && N0 != null && N0 != ck8Var.V) {
                    ck8Var.V = N0;
                    yi4 yi4Var = N0.e;
                    d81Var.i((CharSequence) yi4Var.b, true, true);
                    ck8Var.U.g((SpannableStringBuilder) yi4Var.c, true);
                    break;
                }
                break;
            case 6:
                ((ky8) obj).e();
                break;
            case 7:
                ((gs9) obj).b.invalidate();
                break;
            case 8:
                ((ysb) obj).b.invalidate();
                break;
            case 9:
                ((adc) obj).e();
                break;
            default:
                ycd ycdVar = (ycd) obj;
                ycdVar.u1();
                dfd dfdVar = ycdVar.s0;
                if (dfdVar != null && dfdVar.l1) {
                    dfdVar.h0();
                    break;
                }
                break;
        }
    }

    @Override // o4d
    public final void y(int i) {
        ufd ufdVar;
        switch (this.c0) {
            case 10:
                ycd ycdVar = (ycd) this.d0;
                ycdVar.n0 = i;
                if (i != 1 && (ufdVar = ycdVar.r0) != null) {
                    ufdVar.b(false);
                }
                if (i == 1) {
                    ycdVar.A0.post(new gbd(ycdVar, (byte) 9));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eu1(e eVar, Context context, z6c z6cVar, byte b) {
        super(context, z6cVar);
        this.c0 = b;
        this.d0 = eVar;
    }
}
