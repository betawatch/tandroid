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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ts1 extends mrc {
    public final /* synthetic */ byte W;
    public final /* synthetic */ Object a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ts1(byte b, Context context, Object obj) {
        super(context, null);
        this.W = b;
        this.a0 = obj;
    }

    @Override // mrc
    public final void A(int i) {
        switch (this.W) {
            case 0:
                if (i == 0) {
                    kw1 kw1Var = (kw1) this.a0;
                    if (kw1Var.H1) {
                        kw1Var.H1 = false;
                        kw1Var.F1.h.clear();
                        break;
                    }
                }
                break;
        }
    }

    @Override // mrc
    public final int H() {
        switch (this.W) {
            case 10:
                return 12;
            default:
                return super.H();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    @Override // mrc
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
                vs1 vs1Var = ((kw1) obj).E1;
                return vs1Var != null && vs1Var.b > 0.5f;
            case 8:
                kib kibVar = (kib) obj;
                View currentView = kibVar.h1.getCurrentView();
                if (currentView instanceof fib) {
                    if (getCurrentPosition() > 0) {
                        kibVar.A0();
                    } else {
                        fib fibVar = (fib) currentView;
                        ArrayList arrayList = fibVar.M;
                        hf9 hf9Var = fibVar.f;
                        if (fibVar.a == 0 && motionEvent != null && (F = hf9Var.F(motionEvent.getX(), motionEvent.getY() - fibVar.e.getPaddingTop())) != null && (S = RecyclerView.S(F)) >= 0 && S < arrayList.size()) {
                            uhb uhbVar = (uhb) arrayList.get(S);
                            if (uhbVar.a == 3 && !uhbVar.n) {
                                boolean z = kh6.a0;
                                float x = motionEvent.getX();
                                if (!z ? x > bm.M(100.0f) : x < fibVar.getWidth() - bm.M(100.0f)) {
                                    b = uhbVar.i;
                                    if (b != -1) {
                                        kibVar.C1 = b;
                                        if (b == 3) {
                                            if (!kibVar.n1.isEmpty() && !kibVar.o1.isEmpty()) {
                                                kibVar.D1 = b;
                                            }
                                        } else if (b != 4) {
                                            kibVar.D1 = b;
                                        } else if (!kibVar.j1.isEmpty() && !kibVar.k1.isEmpty()) {
                                            kibVar.D1 = b;
                                        }
                                        fibVar.g(true);
                                        fibVar.f(true);
                                    }
                                    if (b != -1) {
                                        return false;
                                    }
                                    kibVar.A0();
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

    @Override // mrc, android.view.View
    public final boolean canScrollHorizontally(int i) {
        switch (this.W) {
            case 4:
                return false;
            default:
                return super.canScrollHorizontally(i);
        }
    }

    @Override // mrc
    public final boolean d(MotionEvent motionEvent) {
        switch (this.W) {
            case 1:
                return getCurrentPosition() != 2;
            case 4:
                zs7 zs7Var = (zs7) this.a0;
                vs7[] vs7VarArr = zs7Var.b;
                int length = vs7VarArr.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        us7 us7Var = vs7VarArr[i].g;
                        if (!js8.A(us7Var) || !us7Var.v3) {
                            i++;
                        }
                    } else if (!zs7Var.a1(false)) {
                        return true;
                    }
                }
                return false;
            default:
                return super.d(motionEvent);
        }
    }

    @Override // mrc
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

    @Override // mrc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.W) {
            case 0:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // mrc
    public final void s(View view, View view2, int i, int i2) {
        switch (this.W) {
            case 8:
                kib kibVar = (kib) this.a0;
                if (kibVar.d) {
                    kibVar.A0();
                    break;
                }
                break;
        }
    }

    @Override // mrc
    public final void t() {
        switch (this.W) {
            case 1:
                if (getCurrentPosition() == 1) {
                    ((xq2) this.a0).q1.d.h3.O(false);
                    break;
                }
                break;
        }
    }

    @Override // mrc
    public final void u() {
        rj9 rj9Var;
        switch (this.W) {
            case 4:
                zs7 zs7Var = (zs7) this.a0;
                if (zs7Var.N && TextUtils.isEmpty(zs7Var.R)) {
                    zs7Var.x0();
                    break;
                }
                break;
            case 7:
                if ((getCurrentView() instanceof sj9) && (rj9Var = ((sj9) getCurrentView()).n) != null) {
                    bm.w1(rj9Var);
                    break;
                }
                break;
        }
    }

    @Override // mrc
    public final void v(boolean z) {
        int i;
        ts1 ts1Var;
        byte b = this.W;
        Object obj = this.a0;
        switch (b) {
            case 0:
                ((kw1) obj).x5();
                break;
            case 1:
                ((xq2) obj).b.invalidate();
                break;
            case 2:
                mz3 mz3Var = (mz3) obj;
                ts1 ts1Var2 = mz3Var.l1;
                lz3 lz3Var = mz3Var.m1;
                if (lz3Var != null) {
                    lz3Var.G = ts1Var2.getPositionAnimated();
                    lz3Var.invalidate();
                }
                mz3Var.b.invalidate();
                invalidate();
                mz3.y1 = ts1Var2.getCurrentPosition();
                break;
            case 3:
                ((uq7) obj).b.invalidate();
                break;
            case 4:
                zs7 zs7Var = (zs7) obj;
                ns7 ns7Var = zs7Var.y;
                if (ns7Var != null && (ts1Var = zs7Var.x) != null && !ns7Var.Q) {
                    int currentPosition = ts1Var.getCurrentPosition();
                    float positionAnimated = zs7Var.x.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    ns7 ns7Var2 = zs7Var.y;
                    if (abs < 0.001f) {
                        ns7Var2.j(1.0f, currentPosition);
                    } else {
                        ns7Var2.j(abs, positionAnimated > f ? currentPosition + 1 : currentPosition - 1);
                    }
                }
                zs7Var.e2();
                int currentPosition2 = getCurrentPosition();
                zs7Var.D1(currentPosition2);
                if (currentPosition2 != zs7Var.f0 && (currentPosition2 == 0 || currentPosition2 == 1)) {
                    zs7Var.f0 = currentPosition2;
                    if (!zs7Var.g0) {
                        zs7Var.h0 = true;
                        i = ((e) zs7Var).currentAccount;
                        boolean z2 = currentPosition2 == 1;
                        qt7 e = qt7.e(i);
                        if (e.c != z2) {
                            e.c = z2;
                            e.q(i);
                            TL_feed.TL_feed_setSelectedTab tL_feed_setSelectedTab = new TL_feed.TL_feed_setSelectedTab();
                            tL_feed_setSelectedTab.open_added = z2;
                            ConnectionsManager.getInstance(i).sendRequest(tL_feed_setSelectedTab, new nx0(i, (byte) 4));
                        }
                    }
                }
                if (currentPosition2 != zs7Var.e0) {
                    zs7Var.e0 = currentPosition2;
                    zs7Var.v1(currentPosition2);
                    zs7Var.V1(currentPosition2);
                    zs7Var.b2(currentPosition2, true);
                    zs7Var.Z1(true);
                    break;
                }
                break;
            case 5:
                bc8 bc8Var = (bc8) obj;
                float positionAnimated2 = bc8Var.J.getPositionAnimated();
                bc8Var.N.setSelected(positionAnimated2);
                bc8Var.e.setProgressToGradient(1.0f - r2f.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                bc8Var.K0();
                ub8 F0 = bc8Var.F0();
                l61 l61Var = bc8Var.R;
                if (l61Var != null && F0 != null && F0 != bc8Var.S) {
                    bc8Var.S = F0;
                    dq4 dq4Var = F0.e;
                    l61Var.i((CharSequence) dq4Var.b, true, true);
                    bc8Var.R.g((SpannableStringBuilder) dq4Var.c, true);
                    break;
                }
                break;
            case 6:
                ((kq8) obj).e();
                break;
            case 7:
                ((tj9) obj).b.invalidate();
                break;
            case 8:
                ((kib) obj).b.invalidate();
                break;
            case 9:
                ((z1c) obj).e();
                break;
            default:
                ozc ozcVar = (ozc) obj;
                ozcVar.j1();
                t1d t1dVar = ozcVar.p0;
                if (t1dVar != null && t1dVar.i1) {
                    t1dVar.h0();
                    break;
                }
                break;
        }
    }

    @Override // mrc
    public final void y(int i) {
        i2d i2dVar;
        switch (this.W) {
            case 10:
                ozc ozcVar = (ozc) this.a0;
                ozcVar.k0 = i;
                if (i != 1 && (i2dVar = ozcVar.o0) != null) {
                    i2dVar.b(false);
                }
                if (i == 1) {
                    ozcVar.x0.post(new wxc(ozcVar, (byte) 9));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ts1(e eVar, Context context, iwb iwbVar, byte b) {
        super(context, iwbVar);
        this.W = b;
        this.a0 = eVar;
    }
}
