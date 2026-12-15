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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class rs1 extends ftc {
    public final /* synthetic */ byte W;
    public final /* synthetic */ Object a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rs1(byte b, Context context, Object obj) {
        super(context, null);
        this.W = b;
        this.a0 = obj;
    }

    @Override // ftc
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

    @Override // ftc
    public final int H() {
        switch (this.W) {
            case 10:
                return 12;
            default:
                return super.H();
        }
    }

    @Override // ftc, android.view.View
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
    @Override // ftc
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
                bkb bkbVar = (bkb) obj;
                View currentView = bkbVar.h1.getCurrentView();
                if (currentView instanceof vjb) {
                    if (getCurrentPosition() > 0) {
                        bkbVar.A0();
                    } else {
                        vjb vjbVar = (vjb) currentView;
                        ArrayList arrayList = vjbVar.M;
                        eg9 eg9Var = vjbVar.f;
                        if (vjbVar.a == 0 && motionEvent != null && (G = eg9Var.G(motionEvent.getX(), motionEvent.getY() - vjbVar.e.getPaddingTop())) != null && (T = RecyclerView.T(G)) >= 0 && T < arrayList.size()) {
                            ljb ljbVar = (ljb) arrayList.get(T);
                            if (ljbVar.a == 3 && !ljbVar.n) {
                                boolean z = ii6.a0;
                                float x = motionEvent.getX();
                                if (!z ? x > bm.M(100.0f) : x < vjbVar.getWidth() - bm.M(100.0f)) {
                                    b = ljbVar.i;
                                    if (b != -1) {
                                        bkbVar.C1 = b;
                                        if (b == 3) {
                                            if (!bkbVar.n1.isEmpty() && !bkbVar.o1.isEmpty()) {
                                                bkbVar.D1 = b;
                                            }
                                        } else if (b != 4) {
                                            bkbVar.D1 = b;
                                        } else if (!bkbVar.j1.isEmpty() && !bkbVar.k1.isEmpty()) {
                                            bkbVar.D1 = b;
                                        }
                                        vjbVar.g(true);
                                        vjbVar.f(true);
                                    }
                                    if (b != -1) {
                                        return false;
                                    }
                                    bkbVar.A0();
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

    @Override // ftc
    public final boolean f(MotionEvent motionEvent) {
        switch (this.W) {
            case 1:
                return getCurrentPosition() != 2;
            case 4:
                nt7 nt7Var = (nt7) this.a0;
                jt7[] jt7VarArr = nt7Var.b;
                int length = jt7VarArr.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        it7 it7Var = jt7VarArr[i].g;
                        if (!dt8.B(it7Var) || !it7Var.v3) {
                            i++;
                        }
                    } else if (!nt7Var.b1(false)) {
                        return true;
                    }
                }
                return false;
            default:
                return super.f(motionEvent);
        }
    }

    @Override // ftc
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

    @Override // ftc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.W) {
            case 0:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // ftc
    public final void s(View view, View view2, int i, int i2) {
        switch (this.W) {
            case 8:
                bkb bkbVar = (bkb) this.a0;
                if (bkbVar.d) {
                    bkbVar.A0();
                    break;
                }
                break;
        }
    }

    @Override // ftc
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

    @Override // ftc
    public final void v() {
        nk9 nk9Var;
        switch (this.W) {
            case 4:
                nt7 nt7Var = (nt7) this.a0;
                if (nt7Var.N && TextUtils.isEmpty(nt7Var.R)) {
                    nt7Var.y0();
                    break;
                }
                break;
            case 7:
                if ((getCurrentView() instanceof ok9) && (nk9Var = ((ok9) getCurrentView()).n) != null) {
                    bm.w1(nk9Var);
                    break;
                }
                break;
        }
    }

    @Override // ftc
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
                ((hr7) obj).b.invalidate();
                break;
            case 4:
                nt7 nt7Var = (nt7) obj;
                bt7 bt7Var = nt7Var.y;
                if (bt7Var != null && (rs1Var = nt7Var.x) != null && !bt7Var.Q) {
                    int currentPosition = rs1Var.getCurrentPosition();
                    float positionAnimated = nt7Var.x.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    bt7 bt7Var2 = nt7Var.y;
                    if (abs < 0.001f) {
                        bt7Var2.j(1.0f, currentPosition);
                    } else {
                        bt7Var2.j(abs, positionAnimated > f ? currentPosition + 1 : currentPosition - 1);
                    }
                }
                nt7Var.f2();
                int currentPosition2 = getCurrentPosition();
                nt7Var.E1(currentPosition2);
                if (currentPosition2 != nt7Var.f0 && (currentPosition2 == 0 || currentPosition2 == 1)) {
                    nt7Var.f0 = currentPosition2;
                    if (!nt7Var.g0) {
                        nt7Var.h0 = true;
                        i = ((e) nt7Var).currentAccount;
                        boolean z2 = currentPosition2 == 1;
                        fu7 e = fu7.e(i);
                        if (e.c != z2) {
                            e.c = z2;
                            e.q(i);
                            TL_feed.TL_feed_setSelectedTab tL_feed_setSelectedTab = new TL_feed.TL_feed_setSelectedTab();
                            tL_feed_setSelectedTab.open_added = z2;
                            ConnectionsManager.getInstance(i).sendRequest(tL_feed_setSelectedTab, new nx0(i, (byte) 4));
                        }
                    }
                }
                if (currentPosition2 != nt7Var.e0) {
                    nt7Var.e0 = currentPosition2;
                    nt7Var.w1(currentPosition2);
                    nt7Var.W1(currentPosition2);
                    nt7Var.c2(currentPosition2, true);
                    nt7Var.a2(true);
                    break;
                }
                break;
            case 5:
                yc8 yc8Var = (yc8) obj;
                float positionAnimated2 = yc8Var.J.getPositionAnimated();
                yc8Var.N.setSelected(positionAnimated2);
                yc8Var.e.setProgressToGradient(1.0f - o4f.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                yc8Var.L0();
                rc8 G0 = yc8Var.G0();
                o61 o61Var = yc8Var.R;
                if (o61Var != null && G0 != null && G0 != yc8Var.S) {
                    yc8Var.S = G0;
                    rq4 rq4Var = G0.e;
                    o61Var.i((CharSequence) rq4Var.b, true, true);
                    yc8Var.R.g((SpannableStringBuilder) rq4Var.c, true);
                    break;
                }
                break;
            case 6:
                ((er8) obj).e();
                break;
            case 7:
                ((pk9) obj).b.invalidate();
                break;
            case 8:
                ((bkb) obj).b.invalidate();
                break;
            case 9:
                ((u3c) obj).e();
                break;
            default:
                k1d k1dVar = (k1d) obj;
                k1dVar.k1();
                p3d p3dVar = k1dVar.p0;
                if (p3dVar != null && p3dVar.i1) {
                    p3dVar.h0();
                    break;
                }
                break;
        }
    }

    @Override // ftc
    public final void y(int i) {
        e4d e4dVar;
        switch (this.W) {
            case 10:
                k1d k1dVar = (k1d) this.a0;
                k1dVar.k0 = i;
                if (i != 1 && (e4dVar = k1dVar.o0) != null) {
                    e4dVar.b(false);
                }
                if (i == 1) {
                    k1dVar.x0.post(new rzc(k1dVar, (byte) 9));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rs1(e eVar, Context context, ayb aybVar, byte b) {
        super(context, aybVar);
        this.W = b;
        this.a0 = eVar;
    }
}
