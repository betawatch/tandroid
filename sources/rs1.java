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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class rs1 extends vsc {
    public final /* synthetic */ byte W;
    public final /* synthetic */ Object a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rs1(byte b, Context context, Object obj) {
        super(context, null);
        this.W = b;
        this.a0 = obj;
    }

    @Override // vsc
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

    @Override // vsc
    public final int H() {
        switch (this.W) {
            case 10:
                return 12;
            default:
                return super.H();
        }
    }

    @Override // vsc, android.view.View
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
    @Override // vsc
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
                rjb rjbVar = (rjb) obj;
                View currentView = rjbVar.h1.getCurrentView();
                if (currentView instanceof ljb) {
                    if (getCurrentPosition() > 0) {
                        rjbVar.A0();
                    } else {
                        ljb ljbVar = (ljb) currentView;
                        ArrayList arrayList = ljbVar.M;
                        ag9 ag9Var = ljbVar.f;
                        if (ljbVar.a == 0 && motionEvent != null && (G = ag9Var.G(motionEvent.getX(), motionEvent.getY() - ljbVar.e.getPaddingTop())) != null && (T = RecyclerView.T(G)) >= 0 && T < arrayList.size()) {
                            bjb bjbVar = (bjb) arrayList.get(T);
                            if (bjbVar.a == 3 && !bjbVar.n) {
                                boolean z = fi6.a0;
                                float x = motionEvent.getX();
                                if (!z ? x > bm.M(100.0f) : x < ljbVar.getWidth() - bm.M(100.0f)) {
                                    b = bjbVar.i;
                                    if (b != -1) {
                                        rjbVar.C1 = b;
                                        if (b == 3) {
                                            if (!rjbVar.n1.isEmpty() && !rjbVar.o1.isEmpty()) {
                                                rjbVar.D1 = b;
                                            }
                                        } else if (b != 4) {
                                            rjbVar.D1 = b;
                                        } else if (!rjbVar.j1.isEmpty() && !rjbVar.k1.isEmpty()) {
                                            rjbVar.D1 = b;
                                        }
                                        ljbVar.g(true);
                                        ljbVar.f(true);
                                    }
                                    if (b != -1) {
                                        return false;
                                    }
                                    rjbVar.A0();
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

    @Override // vsc
    public final boolean f(MotionEvent motionEvent) {
        switch (this.W) {
            case 1:
                return getCurrentPosition() != 2;
            case 4:
                jt7 jt7Var = (jt7) this.a0;
                ft7[] ft7VarArr = jt7Var.b;
                int length = ft7VarArr.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        et7 et7Var = ft7VarArr[i].g;
                        if (!zs8.B(et7Var) || !et7Var.v3) {
                            i++;
                        }
                    } else if (!jt7Var.b1(false)) {
                        return true;
                    }
                }
                return false;
            default:
                return super.f(motionEvent);
        }
    }

    @Override // vsc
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

    @Override // vsc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.W) {
            case 0:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // vsc
    public final void s(View view, View view2, int i, int i2) {
        switch (this.W) {
            case 8:
                rjb rjbVar = (rjb) this.a0;
                if (rjbVar.d) {
                    rjbVar.A0();
                    break;
                }
                break;
        }
    }

    @Override // vsc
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

    @Override // vsc
    public final void v() {
        jk9 jk9Var;
        switch (this.W) {
            case 4:
                jt7 jt7Var = (jt7) this.a0;
                if (jt7Var.N && TextUtils.isEmpty(jt7Var.R)) {
                    jt7Var.y0();
                    break;
                }
                break;
            case 7:
                if ((getCurrentView() instanceof kk9) && (jk9Var = ((kk9) getCurrentView()).n) != null) {
                    bm.w1(jk9Var);
                    break;
                }
                break;
        }
    }

    @Override // vsc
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
                yz3 yz3Var = (yz3) obj;
                rs1 rs1Var2 = yz3Var.l1;
                xz3 xz3Var = yz3Var.m1;
                if (xz3Var != null) {
                    xz3Var.G = rs1Var2.getPositionAnimated();
                    xz3Var.invalidate();
                }
                yz3Var.b.invalidate();
                invalidate();
                yz3.y1 = rs1Var2.getCurrentPosition();
                break;
            case 3:
                ((dr7) obj).b.invalidate();
                break;
            case 4:
                jt7 jt7Var = (jt7) obj;
                xs7 xs7Var = jt7Var.y;
                if (xs7Var != null && (rs1Var = jt7Var.x) != null && !xs7Var.Q) {
                    int currentPosition = rs1Var.getCurrentPosition();
                    float positionAnimated = jt7Var.x.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    xs7 xs7Var2 = jt7Var.y;
                    if (abs < 0.001f) {
                        xs7Var2.j(1.0f, currentPosition);
                    } else {
                        xs7Var2.j(abs, positionAnimated > f ? currentPosition + 1 : currentPosition - 1);
                    }
                }
                jt7Var.f2();
                int currentPosition2 = getCurrentPosition();
                jt7Var.E1(currentPosition2);
                if (currentPosition2 != jt7Var.f0 && (currentPosition2 == 0 || currentPosition2 == 1)) {
                    jt7Var.f0 = currentPosition2;
                    if (!jt7Var.g0) {
                        jt7Var.h0 = true;
                        i = ((e) jt7Var).currentAccount;
                        boolean z2 = currentPosition2 == 1;
                        bu7 e = bu7.e(i);
                        if (e.c != z2) {
                            e.c = z2;
                            e.q(i);
                            TL_feed.TL_feed_setSelectedTab tL_feed_setSelectedTab = new TL_feed.TL_feed_setSelectedTab();
                            tL_feed_setSelectedTab.open_added = z2;
                            ConnectionsManager.getInstance(i).sendRequest(tL_feed_setSelectedTab, new nx0(i, (byte) 4));
                        }
                    }
                }
                if (currentPosition2 != jt7Var.e0) {
                    jt7Var.e0 = currentPosition2;
                    jt7Var.w1(currentPosition2);
                    jt7Var.W1(currentPosition2);
                    jt7Var.c2(currentPosition2, true);
                    jt7Var.a2(true);
                    break;
                }
                break;
            case 5:
                uc8 uc8Var = (uc8) obj;
                float positionAnimated2 = uc8Var.J.getPositionAnimated();
                uc8Var.N.setSelected(positionAnimated2);
                uc8Var.e.setProgressToGradient(1.0f - c4f.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                uc8Var.L0();
                nc8 G0 = uc8Var.G0();
                o61 o61Var = uc8Var.R;
                if (o61Var != null && G0 != null && G0 != uc8Var.S) {
                    uc8Var.S = G0;
                    oq4 oq4Var = G0.e;
                    o61Var.i((CharSequence) oq4Var.b, true, true);
                    uc8Var.R.g((SpannableStringBuilder) oq4Var.c, true);
                    break;
                }
                break;
            case 6:
                ((ar8) obj).e();
                break;
            case 7:
                ((lk9) obj).b.invalidate();
                break;
            case 8:
                ((rjb) obj).b.invalidate();
                break;
            case 9:
                ((l3c) obj).e();
                break;
            default:
                z0d z0dVar = (z0d) obj;
                z0dVar.k1();
                e3d e3dVar = z0dVar.p0;
                if (e3dVar != null && e3dVar.i1) {
                    e3dVar.h0();
                    break;
                }
                break;
        }
    }

    @Override // vsc
    public final void y(int i) {
        s3d s3dVar;
        switch (this.W) {
            case 10:
                z0d z0dVar = (z0d) this.a0;
                z0dVar.k0 = i;
                if (i != 1 && (s3dVar = z0dVar.o0) != null) {
                    s3dVar.b(false);
                }
                if (i == 1) {
                    z0dVar.x0.post(new gzc(z0dVar, (byte) 9));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rs1(e eVar, Context context, rxb rxbVar, byte b) {
        super(context, rxbVar);
        this.W = b;
        this.a0 = eVar;
    }
}
