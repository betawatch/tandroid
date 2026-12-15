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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class rs1 extends htc {
    public final /* synthetic */ byte W;
    public final /* synthetic */ Object a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rs1(byte b, Context context, Object obj) {
        super(context, null);
        this.W = b;
        this.a0 = obj;
    }

    @Override // htc
    public final void A(int i) {
        switch (this.W) {
            case 0:
                if (i == 0) {
                    gw1 gw1Var = (gw1) this.a0;
                    if (gw1Var.H1) {
                        gw1Var.H1 = false;
                        gw1Var.F1.h.clear();
                        break;
                    }
                }
                break;
        }
    }

    @Override // htc
    public final int H() {
        switch (this.W) {
            case 10:
                return 12;
            default:
                return super.H();
        }
    }

    @Override // htc, android.view.View
    public final boolean canScrollHorizontally(int i) {
        switch (this.W) {
            case 4:
                return false;
            default:
                return super.canScrollHorizontally(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    @Override // htc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(MotionEvent motionEvent) {
        byte b;
        View G;
        int T;
        byte b2 = this.W;
        Object obj = this.a0;
        switch (b2) {
            case 0:
                ts1 ts1Var = ((gw1) obj).E1;
                return ts1Var != null && ts1Var.b > 0.5f;
            case 8:
                dkb dkbVar = (dkb) obj;
                View currentView = dkbVar.h1.getCurrentView();
                if (currentView instanceof xjb) {
                    if (getCurrentPosition() > 0) {
                        dkbVar.A0();
                    } else {
                        xjb xjbVar = (xjb) currentView;
                        ArrayList arrayList = xjbVar.M;
                        gg9 gg9Var = xjbVar.f;
                        if (xjbVar.a == 0 && motionEvent != null && (G = gg9Var.G(motionEvent.getX(), motionEvent.getY() - xjbVar.e.getPaddingTop())) != null && (T = RecyclerView.T(G)) >= 0 && T < arrayList.size()) {
                            njb njbVar = (njb) arrayList.get(T);
                            if (njbVar.a == 3 && !njbVar.n) {
                                boolean z = ki6.a0;
                                float x = motionEvent.getX();
                                if (!z ? x > bm.M(100.0f) : x < xjbVar.getWidth() - bm.M(100.0f)) {
                                    b = njbVar.i;
                                    if (b != -1) {
                                        dkbVar.C1 = b;
                                        if (b == 3) {
                                            if (!dkbVar.n1.isEmpty() && !dkbVar.o1.isEmpty()) {
                                                dkbVar.D1 = b;
                                            }
                                        } else if (b != 4) {
                                            dkbVar.D1 = b;
                                        } else if (!dkbVar.j1.isEmpty() && !dkbVar.k1.isEmpty()) {
                                            dkbVar.D1 = b;
                                        }
                                        xjbVar.g(true);
                                        xjbVar.f(true);
                                    }
                                    if (b != -1) {
                                        return false;
                                    }
                                    dkbVar.A0();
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

    @Override // htc
    public final boolean f(MotionEvent motionEvent) {
        switch (this.W) {
            case 1:
                return getCurrentPosition() != 2;
            case 4:
                pt7 pt7Var = (pt7) this.a0;
                lt7[] lt7VarArr = pt7Var.b;
                int length = lt7VarArr.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        kt7 kt7Var = lt7VarArr[i].g;
                        if (!ft8.B(kt7Var) || !kt7Var.v3) {
                            i++;
                        }
                    } else if (!pt7Var.b1(false)) {
                        return true;
                    }
                }
                return false;
            default:
                return super.f(motionEvent);
        }
    }

    @Override // htc
    public final boolean g(MotionEvent motionEvent) {
        switch (this.W) {
            case 1:
            case 4:
            case 7:
                return false;
            default:
                return super.g(motionEvent);
        }
    }

    @Override // htc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.W) {
            case 0:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // htc
    public final void s(View view, View view2, int i, int i2) {
        switch (this.W) {
            case 8:
                dkb dkbVar = (dkb) this.a0;
                if (dkbVar.d) {
                    dkbVar.A0();
                    break;
                }
                break;
        }
    }

    @Override // htc
    public final void t() {
        switch (this.W) {
            case 1:
                if (getCurrentPosition() == 1) {
                    ((ir2) this.a0).q1.d.h3.O(false);
                    break;
                }
                break;
        }
    }

    @Override // htc
    public final void v() {
        pk9 pk9Var;
        switch (this.W) {
            case 4:
                pt7 pt7Var = (pt7) this.a0;
                if (pt7Var.N && TextUtils.isEmpty(pt7Var.R)) {
                    pt7Var.y0();
                    break;
                }
                break;
            case 7:
                if ((getCurrentView() instanceof qk9) && (pk9Var = ((qk9) getCurrentView()).n) != null) {
                    bm.w1(pk9Var);
                    break;
                }
                break;
        }
    }

    @Override // htc
    public final void w(boolean z) {
        int i;
        rs1 rs1Var;
        byte b = this.W;
        Object obj = this.a0;
        switch (b) {
            case 0:
                ((gw1) obj).w5();
                break;
            case 1:
                ((ir2) obj).b.invalidate();
                break;
            case 2:
                b04 b04Var = (b04) obj;
                rs1 rs1Var2 = b04Var.l1;
                a04 a04Var = b04Var.m1;
                if (a04Var != null) {
                    a04Var.G = rs1Var2.getPositionAnimated();
                    a04Var.invalidate();
                }
                b04Var.b.invalidate();
                invalidate();
                b04.y1 = rs1Var2.getCurrentPosition();
                break;
            case 3:
                ((jr7) obj).b.invalidate();
                break;
            case 4:
                pt7 pt7Var = (pt7) obj;
                dt7 dt7Var = pt7Var.y;
                if (dt7Var != null && (rs1Var = pt7Var.x) != null && !dt7Var.Q) {
                    int currentPosition = rs1Var.getCurrentPosition();
                    float positionAnimated = pt7Var.x.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    dt7 dt7Var2 = pt7Var.y;
                    if (abs < 0.001f) {
                        dt7Var2.j(1.0f, currentPosition);
                    } else {
                        dt7Var2.j(abs, positionAnimated > f ? currentPosition + 1 : currentPosition - 1);
                    }
                }
                pt7Var.f2();
                int currentPosition2 = getCurrentPosition();
                pt7Var.E1(currentPosition2);
                if (currentPosition2 != pt7Var.f0 && (currentPosition2 == 0 || currentPosition2 == 1)) {
                    pt7Var.f0 = currentPosition2;
                    if (!pt7Var.g0) {
                        pt7Var.h0 = true;
                        i = ((e) pt7Var).currentAccount;
                        boolean z2 = currentPosition2 == 1;
                        hu7 e = hu7.e(i);
                        if (e.c != z2) {
                            e.c = z2;
                            e.q(i);
                            TL_feed.TL_feed_setSelectedTab tL_feed_setSelectedTab = new TL_feed.TL_feed_setSelectedTab();
                            tL_feed_setSelectedTab.open_added = z2;
                            ConnectionsManager.getInstance(i).sendRequest(tL_feed_setSelectedTab, new nx0(i, (byte) 4));
                        }
                    }
                }
                if (currentPosition2 != pt7Var.e0) {
                    pt7Var.e0 = currentPosition2;
                    pt7Var.w1(currentPosition2);
                    pt7Var.W1(currentPosition2);
                    pt7Var.c2(currentPosition2, true);
                    pt7Var.a2(true);
                    break;
                }
                break;
            case 5:
                ad8 ad8Var = (ad8) obj;
                float positionAnimated2 = ad8Var.J.getPositionAnimated();
                ad8Var.N.setSelected(positionAnimated2);
                ad8Var.e.setProgressToGradient(1.0f - q4f.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                ad8Var.L0();
                tc8 G0 = ad8Var.G0();
                o61 o61Var = ad8Var.R;
                if (o61Var != null && G0 != null && G0 != ad8Var.S) {
                    ad8Var.S = G0;
                    rq4 rq4Var = G0.e;
                    o61Var.i((CharSequence) rq4Var.b, true, true);
                    ad8Var.R.g((SpannableStringBuilder) rq4Var.c, true);
                    break;
                }
                break;
            case 6:
                ((gr8) obj).e();
                break;
            case 7:
                ((rk9) obj).b.invalidate();
                break;
            case 8:
                ((dkb) obj).b.invalidate();
                break;
            case 9:
                ((w3c) obj).e();
                break;
            default:
                m1d m1dVar = (m1d) obj;
                m1dVar.k1();
                r3d r3dVar = m1dVar.p0;
                if (r3dVar != null && r3dVar.i1) {
                    r3dVar.h0();
                    break;
                }
                break;
        }
    }

    @Override // htc
    public final void y(int i) {
        g4d g4dVar;
        switch (this.W) {
            case 10:
                m1d m1dVar = (m1d) this.a0;
                m1dVar.k0 = i;
                if (i != 1 && (g4dVar = m1dVar.o0) != null) {
                    g4dVar.b(false);
                }
                if (i == 1) {
                    m1dVar.x0.post(new tzc(m1dVar, (byte) 9));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rs1(e eVar, Context context, cyb cybVar, byte b) {
        super(context, cybVar);
        this.W = b;
        this.a0 = eVar;
    }
}
