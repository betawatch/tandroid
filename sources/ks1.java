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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ks1 extends owc {
    public final /* synthetic */ byte W;
    public final /* synthetic */ Object a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ks1(byte b, Context context, Object obj) {
        super(context, null);
        this.W = b;
        this.a0 = obj;
    }

    @Override // owc
    public final void A(int i) {
        switch (this.W) {
            case 0:
                if (i == 0) {
                    zv1 zv1Var = (zv1) this.a0;
                    if (zv1Var.I1) {
                        zv1Var.I1 = false;
                        zv1Var.G1.h.clear();
                        break;
                    }
                }
                break;
        }
    }

    @Override // owc
    public final int H() {
        switch (this.W) {
            case 10:
                return 12;
            default:
                return super.H();
        }
    }

    @Override // owc, android.view.View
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
    @Override // owc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g(MotionEvent motionEvent) {
        byte b;
        View H;
        int U;
        byte b2 = this.W;
        Object obj = this.a0;
        switch (b2) {
            case 0:
                ns1 ns1Var = ((zv1) obj).F1;
                return ns1Var != null && ns1Var.b > 0.5f;
            case 8:
                bmb bmbVar = (bmb) obj;
                View currentView = bmbVar.h1.getCurrentView();
                if (currentView instanceof vlb) {
                    if (getCurrentPosition() > 0) {
                        bmbVar.B0();
                    } else {
                        vlb vlbVar = (vlb) currentView;
                        ArrayList arrayList = vlbVar.M;
                        bi9 bi9Var = vlbVar.f;
                        if (vlbVar.a == 0 && motionEvent != null && (H = bi9Var.H(motionEvent.getX(), motionEvent.getY() - vlbVar.e.getPaddingTop())) != null && (U = RecyclerView.U(H)) >= 0 && U < arrayList.size()) {
                            llb llbVar = (llb) arrayList.get(U);
                            if (llbVar.a == 3 && !llbVar.n) {
                                boolean z = wi6.a0;
                                float x = motionEvent.getX();
                                if (!z ? x > bm.M(100.0f) : x < vlbVar.getWidth() - bm.M(100.0f)) {
                                    b = llbVar.i;
                                    if (b != -1) {
                                        bmbVar.C1 = b;
                                        if (b == 3) {
                                            if (!bmbVar.n1.isEmpty() && !bmbVar.o1.isEmpty()) {
                                                bmbVar.D1 = b;
                                            }
                                        } else if (b != 4) {
                                            bmbVar.D1 = b;
                                        } else if (!bmbVar.j1.isEmpty() && !bmbVar.k1.isEmpty()) {
                                            bmbVar.D1 = b;
                                        }
                                        vlbVar.g(true);
                                        vlbVar.f(true);
                                    }
                                    if (b != -1) {
                                        return false;
                                    }
                                    bmbVar.B0();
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
                return super.g(motionEvent);
        }
    }

    @Override // owc
    public final boolean i(MotionEvent motionEvent) {
        switch (this.W) {
            case 1:
                return getCurrentPosition() != 2;
            case 4:
                su7 su7Var = (su7) this.a0;
                ou7[] ou7VarArr = su7Var.b;
                int length = ou7VarArr.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        nu7 nu7Var = ou7VarArr[i].h;
                        if (!vu8.B(nu7Var) || !nu7Var.u3) {
                            i++;
                        }
                    } else if (!su7Var.Y0(false)) {
                        return true;
                    }
                }
                return false;
            default:
                return super.i(motionEvent);
        }
    }

    @Override // owc
    public final boolean j(MotionEvent motionEvent) {
        switch (this.W) {
            case 1:
            case 4:
            case 7:
                return false;
            default:
                return super.j(motionEvent);
        }
    }

    @Override // owc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.W) {
            case 0:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // owc
    public final void t(View view, View view2, int i, int i2) {
        switch (this.W) {
            case 8:
                bmb bmbVar = (bmb) this.a0;
                if (bmbVar.d) {
                    bmbVar.B0();
                    break;
                }
                break;
        }
    }

    @Override // owc
    public final void u() {
        switch (this.W) {
            case 1:
                if (getCurrentPosition() == 1) {
                    ((gr2) this.a0).q1.d.g3.O(false);
                    break;
                }
                break;
        }
    }

    @Override // owc
    public final void v() {
        km9 km9Var;
        switch (this.W) {
            case 4:
                su7 su7Var = (su7) this.a0;
                if (su7Var.N && TextUtils.isEmpty(su7Var.R)) {
                    su7Var.x0();
                    break;
                }
                break;
            case 7:
                if ((getCurrentView() instanceof lm9) && (km9Var = ((lm9) getCurrentView()).n) != null) {
                    bm.x1(km9Var);
                    break;
                }
                break;
        }
    }

    @Override // owc
    public final void w(boolean z) {
        int i;
        ks1 ks1Var;
        byte b = this.W;
        Object obj = this.a0;
        switch (b) {
            case 0:
                ((zv1) obj).w5();
                break;
            case 1:
                ((gr2) obj).b.invalidate();
                break;
            case 2:
                b04 b04Var = (b04) obj;
                ks1 ks1Var2 = b04Var.l1;
                a04 a04Var = b04Var.m1;
                if (a04Var != null) {
                    a04Var.G = ks1Var2.getPositionAnimated();
                    a04Var.invalidate();
                }
                b04Var.b.invalidate();
                invalidate();
                b04.y1 = ks1Var2.getCurrentPosition();
                break;
            case 3:
                ((ls7) obj).b.invalidate();
                break;
            case 4:
                su7 su7Var = (su7) obj;
                gu7 gu7Var = su7Var.y;
                if (gu7Var != null && (ks1Var = su7Var.x) != null && !gu7Var.Q) {
                    int currentPosition = ks1Var.getCurrentPosition();
                    float positionAnimated = su7Var.x.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    gu7 gu7Var2 = su7Var.y;
                    if (abs < 0.001f) {
                        gu7Var2.j(1.0f, currentPosition);
                    } else {
                        gu7Var2.j(abs, positionAnimated > f ? currentPosition + 1 : currentPosition - 1);
                    }
                }
                su7Var.f2();
                int currentPosition2 = getCurrentPosition();
                su7Var.C1(currentPosition2);
                if (currentPosition2 != su7Var.h0 && (currentPosition2 == 0 || currentPosition2 == 1)) {
                    su7Var.h0 = currentPosition2;
                    if (!su7Var.i0) {
                        su7Var.j0 = true;
                        i = ((e) su7Var).currentAccount;
                        boolean z2 = currentPosition2 == 1;
                        kv7 e = kv7.e(i);
                        if (e.c != z2) {
                            e.c = z2;
                            e.q(i);
                            TLMethod_feed_setSelectedTab tLMethod_feed_setSelectedTab = new TLMethod_feed_setSelectedTab();
                            tLMethod_feed_setSelectedTab.open_added = z2;
                            ConnectionsManager.getInstance(i).sendRequest(tLMethod_feed_setSelectedTab, new jx0(i, (byte) 4));
                        }
                    }
                }
                if (currentPosition2 != su7Var.e0) {
                    su7Var.e0 = currentPosition2;
                    su7Var.t1(currentPosition2);
                    su7Var.W1(currentPosition2);
                    su7Var.c2(currentPosition2, true);
                    su7Var.a2(true);
                    break;
                }
                break;
            case 5:
                oe8 oe8Var = (oe8) obj;
                float positionAnimated2 = oe8Var.J.getPositionAnimated();
                oe8Var.N.setSelected(positionAnimated2);
                oe8Var.e.setProgressToGradient(1.0f - u7f.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                oe8Var.L0();
                he8 G0 = oe8Var.G0();
                l61 l61Var = oe8Var.R;
                if (l61Var != null && G0 != null && G0 != oe8Var.S) {
                    oe8Var.S = G0;
                    fn4 fn4Var = G0.e;
                    l61Var.i((CharSequence) fn4Var.b, true, true);
                    oe8Var.R.g((SpannableStringBuilder) fn4Var.c, true);
                    break;
                }
                break;
            case 6:
                ((ws8) obj).e();
                break;
            case 7:
                ((mm9) obj).b.invalidate();
                break;
            case 8:
                ((bmb) obj).b.invalidate();
                break;
            case 9:
                ((m6c) obj).e();
                break;
            default:
                s4d s4dVar = (s4d) obj;
                s4dVar.k1();
                x6d x6dVar = s4dVar.p0;
                if (x6dVar != null && x6dVar.i1) {
                    x6dVar.h0();
                    break;
                }
                break;
        }
    }

    @Override // owc
    public final void y(int i) {
        m7d m7dVar;
        switch (this.W) {
            case 10:
                s4d s4dVar = (s4d) this.a0;
                s4dVar.k0 = i;
                if (i != 1 && (m7dVar = s4dVar.o0) != null) {
                    m7dVar.b(false);
                }
                if (i == 1) {
                    s4dVar.x0.post(new a3d(s4dVar, (byte) 9));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ks1(e eVar, Context context, k0c k0cVar, byte b) {
        super(context, k0cVar);
        this.W = b;
        this.a0 = eVar;
    }
}
