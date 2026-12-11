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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class rs1 extends crc {
    public final /* synthetic */ byte W;
    public final /* synthetic */ Object a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rs1(byte b, Context context, Object obj) {
        super(context, null);
        this.W = b;
        this.a0 = obj;
    }

    @Override // crc
    public final int F() {
        switch (this.W) {
            case 10:
                return 12;
            default:
                return super.F();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    @Override // crc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(MotionEvent motionEvent) {
        byte b;
        View F;
        int S;
        byte b2 = this.W;
        Object obj = this.a0;
        switch (b2) {
            case 0:
                ts1 ts1Var = ((hw1) obj).E1;
                return ts1Var != null && ts1Var.b > 0.5f;
            case 8:
                eib eibVar = (eib) obj;
                View currentView = eibVar.h1.getCurrentView();
                if (currentView instanceof zhb) {
                    if (getCurrentPosition() > 0) {
                        eibVar.A0();
                    } else {
                        zhb zhbVar = (zhb) currentView;
                        ArrayList arrayList = zhbVar.M;
                        ye9 ye9Var = zhbVar.f;
                        if (zhbVar.a == 0 && motionEvent != null && (F = ye9Var.F(motionEvent.getX(), motionEvent.getY() - zhbVar.e.getPaddingTop())) != null && (S = RecyclerView.S(F)) >= 0 && S < arrayList.size()) {
                            phb phbVar = (phb) arrayList.get(S);
                            if (phbVar.a == 3 && !phbVar.n) {
                                boolean z = jh6.a0;
                                float x = motionEvent.getX();
                                if (!z ? x > am.M(100.0f) : x < zhbVar.getWidth() - am.M(100.0f)) {
                                    b = phbVar.i;
                                    if (b != -1) {
                                        eibVar.C1 = b;
                                        if (b == 3) {
                                            if (!eibVar.n1.isEmpty() && !eibVar.o1.isEmpty()) {
                                                eibVar.D1 = b;
                                            }
                                        } else if (b != 4) {
                                            eibVar.D1 = b;
                                        } else if (!eibVar.j1.isEmpty() && !eibVar.k1.isEmpty()) {
                                            eibVar.D1 = b;
                                        }
                                        zhbVar.g(true);
                                        zhbVar.f(true);
                                    }
                                    if (b != -1) {
                                        return false;
                                    }
                                    eibVar.A0();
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

    @Override // crc, android.view.View
    public final boolean canScrollHorizontally(int i) {
        switch (this.W) {
            case 4:
                return false;
            default:
                return super.canScrollHorizontally(i);
        }
    }

    @Override // crc
    public final boolean d(MotionEvent motionEvent) {
        switch (this.W) {
            case 1:
                return getCurrentPosition() != 2;
            case 4:
                ms7 ms7Var = (ms7) this.a0;
                return (ms7Var.a1() || ms7Var.c1(false)) ? false : true;
            default:
                return super.d(motionEvent);
        }
    }

    @Override // crc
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

    @Override // crc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.W) {
            case 0:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // crc
    public final void q(View view, View view2, int i, int i2) {
        switch (this.W) {
            case 8:
                eib eibVar = (eib) this.a0;
                if (eibVar.d) {
                    eibVar.A0();
                    break;
                }
                break;
        }
    }

    @Override // crc
    public final void s() {
        switch (this.W) {
            case 1:
                if (getCurrentPosition() == 1) {
                    ((wq2) this.a0).q1.d.h3.O(false);
                    break;
                }
                break;
        }
    }

    @Override // crc
    public final void t() {
        ij9 ij9Var;
        switch (this.W) {
            case 4:
                ms7 ms7Var = (ms7) this.a0;
                if (ms7Var.N && TextUtils.isEmpty(ms7Var.R)) {
                    ms7Var.y0();
                    break;
                }
                break;
            case 7:
                if ((getCurrentView() instanceof jj9) && (ij9Var = ((jj9) getCurrentView()).n) != null) {
                    am.w1(ij9Var);
                    break;
                }
                break;
        }
    }

    @Override // crc
    public final void u(boolean z) {
        int i;
        rs1 rs1Var;
        byte b = this.W;
        Object obj = this.a0;
        switch (b) {
            case 0:
                ((hw1) obj).y5();
                break;
            case 1:
                ((wq2) obj).b.invalidate();
                break;
            case 2:
                kz3 kz3Var = (kz3) obj;
                rs1 rs1Var2 = kz3Var.l1;
                jz3 jz3Var = kz3Var.m1;
                if (jz3Var != null) {
                    jz3Var.G = rs1Var2.getPositionAnimated();
                    jz3Var.invalidate();
                }
                kz3Var.b.invalidate();
                invalidate();
                kz3.y1 = rs1Var2.getCurrentPosition();
                break;
            case 3:
                ((hq7) obj).b.invalidate();
                break;
            case 4:
                ms7 ms7Var = (ms7) obj;
                as7 as7Var = ms7Var.y;
                if (as7Var != null && (rs1Var = ms7Var.x) != null && !as7Var.Q) {
                    int currentPosition = rs1Var.getCurrentPosition();
                    float positionAnimated = ms7Var.x.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    as7 as7Var2 = ms7Var.y;
                    if (abs < 0.001f) {
                        as7Var2.j(1.0f, currentPosition);
                    } else {
                        as7Var2.j(abs, positionAnimated > f ? currentPosition + 1 : currentPosition - 1);
                    }
                }
                ms7Var.g2();
                int currentPosition2 = getCurrentPosition();
                ms7Var.F1(currentPosition2);
                if (currentPosition2 != ms7Var.f0 && (currentPosition2 == 0 || currentPosition2 == 1)) {
                    ms7Var.f0 = currentPosition2;
                    if (!ms7Var.g0) {
                        ms7Var.h0 = true;
                        i = ((e) ms7Var).currentAccount;
                        boolean z2 = currentPosition2 == 1;
                        et7 e = et7.e(i);
                        if (e.c != z2) {
                            e.c = z2;
                            e.q(i);
                            TL_feed.TL_feed_setSelectedTab tL_feed_setSelectedTab = new TL_feed.TL_feed_setSelectedTab();
                            tL_feed_setSelectedTab.open_added = z2;
                            ConnectionsManager.getInstance(i).sendRequest(tL_feed_setSelectedTab, new nx0(i, (byte) 4));
                        }
                    }
                }
                if (currentPosition2 != ms7Var.e0) {
                    ms7Var.e0 = currentPosition2;
                    ms7Var.x1(currentPosition2);
                    ms7Var.X1(currentPosition2);
                    ms7Var.d2(currentPosition2, true);
                    ms7Var.b2(true);
                    break;
                }
                break;
            case 5:
                sb8 sb8Var = (sb8) obj;
                float positionAnimated2 = sb8Var.J.getPositionAnimated();
                sb8Var.N.setSelected(positionAnimated2);
                sb8Var.e.setProgressToGradient(1.0f - i2f.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                sb8Var.L0();
                lb8 G0 = sb8Var.G0();
                l61 l61Var = sb8Var.R;
                if (l61Var != null && G0 != null && G0 != sb8Var.S) {
                    sb8Var.S = G0;
                    bq4 bq4Var = G0.e;
                    l61Var.i((CharSequence) bq4Var.b, true, true);
                    sb8Var.R.g((SpannableStringBuilder) bq4Var.c, true);
                    break;
                }
                break;
            case 6:
                ((aq8) obj).e();
                break;
            case 7:
                ((kj9) obj).b.invalidate();
                break;
            case 8:
                ((eib) obj).b.invalidate();
                break;
            case 9:
                ((t1c) obj).e();
                break;
            default:
                hzc hzcVar = (hzc) obj;
                hzcVar.k1();
                k1d k1dVar = hzcVar.p0;
                if (k1dVar != null && k1dVar.i1) {
                    k1dVar.h0();
                    break;
                }
                break;
        }
    }

    @Override // crc
    public final void w(int i) {
        y1d y1dVar;
        switch (this.W) {
            case 10:
                hzc hzcVar = (hzc) this.a0;
                hzcVar.k0 = i;
                if (i != 1 && (y1dVar = hzcVar.o0) != null) {
                    y1dVar.b(false);
                }
                if (i == 1) {
                    hzcVar.x0.post(new nxc(hzcVar, (byte) 9));
                    break;
                }
                break;
        }
    }

    @Override // crc
    public final void y(int i) {
        switch (this.W) {
            case 0:
                if (i == 0) {
                    hw1 hw1Var = (hw1) this.a0;
                    if (hw1Var.H1) {
                        hw1Var.H1 = false;
                        hw1Var.F1.h.clear();
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rs1(e eVar, Context context, ewb ewbVar, byte b) {
        super(context, ewbVar);
        this.W = b;
        this.a0 = eVar;
    }
}
