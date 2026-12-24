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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class gu1 extends z5d {
    public final /* synthetic */ byte c0;
    public final /* synthetic */ Object d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gu1(byte b, Context context, Object obj) {
        super(context, null);
        this.c0 = b;
        this.d0 = obj;
    }

    @Override // z5d
    public final void A(int i) {
        switch (this.c0) {
            case 0:
                if (i == 0) {
                    yx1 yx1Var = (yx1) this.d0;
                    if (yx1Var.L1) {
                        yx1Var.L1 = false;
                        yx1Var.J1.h.clear();
                        break;
                    }
                }
                break;
        }
    }

    @Override // z5d
    public final int H() {
        switch (this.c0) {
            case 10:
                return 12;
            default:
                return super.H();
        }
    }

    @Override // z5d, android.view.View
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
    @Override // z5d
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
                ju1 ju1Var = ((yx1) obj).I1;
                return ju1Var != null && ju1Var.b > 0.5f;
            case 8:
                wtb wtbVar = (wtb) obj;
                View currentView = wtbVar.k1.getCurrentView();
                if (currentView instanceof rtb) {
                    if (getCurrentPosition() > 0) {
                        wtbVar.B0();
                    } else {
                        rtb rtbVar = (rtb) currentView;
                        ArrayList arrayList = rtbVar.P;
                        uo9 uo9Var = rtbVar.f;
                        if (rtbVar.a == 0 && motionEvent != null && (H = uo9Var.H(motionEvent.getX(), motionEvent.getY() - rtbVar.e.getPaddingTop())) != null && (U = RecyclerView.U(H)) >= 0 && U < arrayList.size()) {
                            htb htbVar = (htb) arrayList.get(U);
                            if (htbVar.a == 3 && !htbVar.n) {
                                boolean z = xo6.a0;
                                float x = motionEvent.getX();
                                if (!z ? x > cn.M(100.0f) : x < rtbVar.getWidth() - cn.M(100.0f)) {
                                    b = htbVar.i;
                                    if (b != -1) {
                                        wtbVar.F1 = b;
                                        if (b == 3) {
                                            if (!wtbVar.q1.isEmpty() && !wtbVar.r1.isEmpty()) {
                                                wtbVar.G1 = b;
                                            }
                                        } else if (b != 4) {
                                            wtbVar.G1 = b;
                                        } else if (!wtbVar.m1.isEmpty() && !wtbVar.n1.isEmpty()) {
                                            wtbVar.G1 = b;
                                        }
                                        rtbVar.g(true);
                                        rtbVar.f(true);
                                    }
                                    if (b != -1) {
                                        return false;
                                    }
                                    wtbVar.B0();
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

    @Override // z5d
    public final boolean h(MotionEvent motionEvent) {
        switch (this.c0) {
            case 1:
                return getCurrentPosition() != 2;
            case 4:
                c18 c18Var = (c18) this.d0;
                y08[] y08VarArr = c18Var.b;
                int length = y08VarArr.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        x08 x08Var = y08VarArr[i].h;
                        if (!j19.B(x08Var) || !x08Var.x3) {
                            i++;
                        }
                    } else if (!c18Var.f1(false)) {
                        return true;
                    }
                }
                return false;
            default:
                return super.h(motionEvent);
        }
    }

    @Override // z5d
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

    @Override // z5d, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.c0) {
            case 0:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // z5d
    public final void t(View view, View view2, int i, int i2) {
        switch (this.c0) {
            case 8:
                wtb wtbVar = (wtb) this.d0;
                if (wtbVar.d) {
                    wtbVar.B0();
                    break;
                }
                break;
        }
    }

    @Override // z5d
    public final void u() {
        switch (this.c0) {
            case 1:
                if (getCurrentPosition() == 1) {
                    ((qt2) this.d0).t1.d.j3.O(false);
                    break;
                }
                break;
        }
    }

    @Override // z5d
    public final void v() {
        et9 et9Var;
        switch (this.c0) {
            case 4:
                c18 c18Var = (c18) this.d0;
                if (c18Var.Q && TextUtils.isEmpty(c18Var.U)) {
                    c18Var.E0();
                    break;
                }
                break;
            case 7:
                if ((getCurrentView() instanceof ft9) && (et9Var = ((ft9) getCurrentView()).n) != null) {
                    cn.x1(et9Var);
                    break;
                }
                break;
        }
    }

    @Override // z5d
    public final void w(boolean z) {
        int i;
        gu1 gu1Var;
        byte b = this.c0;
        Object obj = this.d0;
        switch (b) {
            case 0:
                ((yx1) obj).D5();
                break;
            case 1:
                ((qt2) obj).b.invalidate();
                break;
            case 2:
                d44 d44Var = (d44) obj;
                gu1 gu1Var2 = d44Var.o1;
                c44 c44Var = d44Var.p1;
                if (c44Var != null) {
                    c44Var.J = gu1Var2.getPositionAnimated();
                    c44Var.invalidate();
                }
                d44Var.b.invalidate();
                invalidate();
                d44.B1 = gu1Var2.getCurrentPosition();
                break;
            case 3:
                ((xy7) obj).b.invalidate();
                break;
            case 4:
                c18 c18Var = (c18) obj;
                q08 q08Var = c18Var.y;
                if (q08Var != null && (gu1Var = c18Var.x) != null && !q08Var.T) {
                    int currentPosition = gu1Var.getCurrentPosition();
                    float positionAnimated = c18Var.x.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    q08 q08Var2 = c18Var.y;
                    if (abs < 0.001f) {
                        q08Var2.j(1.0f, currentPosition);
                    } else {
                        q08Var2.j(abs, positionAnimated > f ? currentPosition + 1 : currentPosition - 1);
                    }
                }
                c18Var.m2();
                int currentPosition2 = getCurrentPosition();
                c18Var.J1(currentPosition2);
                if (currentPosition2 != c18Var.k0 && (currentPosition2 == 0 || currentPosition2 == 1)) {
                    c18Var.k0 = currentPosition2;
                    if (!c18Var.l0) {
                        c18Var.m0 = true;
                        i = ((e) c18Var).currentAccount;
                        boolean z2 = currentPosition2 == 1;
                        u18 e = u18.e(i);
                        if (e.c != z2) {
                            e.c = z2;
                            e.q(i);
                            TLMethod_feed_setSelectedTab tLMethod_feed_setSelectedTab = new TLMethod_feed_setSelectedTab();
                            tLMethod_feed_setSelectedTab.open_added = z2;
                            ConnectionsManager.getInstance(i).sendRequest(tLMethod_feed_setSelectedTab, new az0(i, (byte) 4));
                        }
                    }
                }
                if (currentPosition2 != c18Var.h0) {
                    c18Var.h0 = currentPosition2;
                    c18Var.A1(currentPosition2);
                    c18Var.d2(currentPosition2);
                    c18Var.j2(currentPosition2, true);
                    c18Var.h2(true);
                    break;
                }
                break;
            case 5:
                dl8 dl8Var = (dl8) obj;
                float positionAnimated2 = dl8Var.M.getPositionAnimated();
                dl8Var.Q.setSelected(positionAnimated2);
                dl8Var.e.setProgressToGradient(1.0f - qhf.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                dl8Var.S0();
                wk8 N0 = dl8Var.N0();
                f81 f81Var = dl8Var.U;
                if (f81Var != null && N0 != null && N0 != dl8Var.V) {
                    dl8Var.V = N0;
                    aj4 aj4Var = N0.e;
                    f81Var.i((CharSequence) aj4Var.b, true, true);
                    dl8Var.U.g((SpannableStringBuilder) aj4Var.c, true);
                    break;
                }
                break;
            case 6:
                ((kz8) obj).e();
                break;
            case 7:
                ((gt9) obj).b.invalidate();
                break;
            case 8:
                ((wtb) obj).b.invalidate();
                break;
            case 9:
                ((kec) obj).e();
                break;
            default:
                ied iedVar = (ied) obj;
                iedVar.r1();
                mgd mgdVar = iedVar.s0;
                if (mgdVar != null && mgdVar.l1) {
                    mgdVar.h0();
                    break;
                }
                break;
        }
    }

    @Override // z5d
    public final void y(int i) {
        chd chdVar;
        switch (this.c0) {
            case 10:
                ied iedVar = (ied) this.d0;
                iedVar.n0 = i;
                if (i != 1 && (chdVar = iedVar.r0) != null) {
                    chdVar.b(false);
                }
                if (i == 1) {
                    iedVar.A0.post(new pcd(iedVar, (byte) 9));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gu1(e eVar, Context context, h8c h8cVar, byte b) {
        super(context, h8cVar);
        this.c0 = b;
        this.d0 = eVar;
    }
}
