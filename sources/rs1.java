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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class rs1 extends dtc {
    public final /* synthetic */ byte W;
    public final /* synthetic */ Object a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rs1(byte b, Context context, Object obj) {
        super(context, null);
        this.W = b;
        this.a0 = obj;
    }

    @Override // dtc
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

    @Override // dtc
    public final int H() {
        switch (this.W) {
            case 10:
                return 12;
            default:
                return super.H();
        }
    }

    @Override // dtc, android.view.View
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
    @Override // dtc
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
                yjb yjbVar = (yjb) obj;
                View currentView = yjbVar.h1.getCurrentView();
                if (currentView instanceof sjb) {
                    if (getCurrentPosition() > 0) {
                        yjbVar.A0();
                    } else {
                        sjb sjbVar = (sjb) currentView;
                        ArrayList arrayList = sjbVar.M;
                        dg9 dg9Var = sjbVar.f;
                        if (sjbVar.a == 0 && motionEvent != null && (G = dg9Var.G(motionEvent.getX(), motionEvent.getY() - sjbVar.e.getPaddingTop())) != null && (T = RecyclerView.T(G)) >= 0 && T < arrayList.size()) {
                            ijb ijbVar = (ijb) arrayList.get(T);
                            if (ijbVar.a == 3 && !ijbVar.n) {
                                boolean z = hi6.a0;
                                float x = motionEvent.getX();
                                if (!z ? x > bm.M(100.0f) : x < sjbVar.getWidth() - bm.M(100.0f)) {
                                    b = ijbVar.i;
                                    if (b != -1) {
                                        yjbVar.C1 = b;
                                        if (b == 3) {
                                            if (!yjbVar.n1.isEmpty() && !yjbVar.o1.isEmpty()) {
                                                yjbVar.D1 = b;
                                            }
                                        } else if (b != 4) {
                                            yjbVar.D1 = b;
                                        } else if (!yjbVar.j1.isEmpty() && !yjbVar.k1.isEmpty()) {
                                            yjbVar.D1 = b;
                                        }
                                        sjbVar.g(true);
                                        sjbVar.f(true);
                                    }
                                    if (b != -1) {
                                        return false;
                                    }
                                    yjbVar.A0();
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

    @Override // dtc
    public final boolean f(MotionEvent motionEvent) {
        switch (this.W) {
            case 1:
                return getCurrentPosition() != 2;
            case 4:
                mt7 mt7Var = (mt7) this.a0;
                it7[] it7VarArr = mt7Var.b;
                int length = it7VarArr.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        ht7 ht7Var = it7VarArr[i].g;
                        if (!ct8.B(ht7Var) || !ht7Var.v3) {
                            i++;
                        }
                    } else if (!mt7Var.b1(false)) {
                        return true;
                    }
                }
                return false;
            default:
                return super.f(motionEvent);
        }
    }

    @Override // dtc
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

    @Override // dtc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.W) {
            case 0:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // dtc
    public final void s(View view, View view2, int i, int i2) {
        switch (this.W) {
            case 8:
                yjb yjbVar = (yjb) this.a0;
                if (yjbVar.d) {
                    yjbVar.A0();
                    break;
                }
                break;
        }
    }

    @Override // dtc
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

    @Override // dtc
    public final void v() {
        mk9 mk9Var;
        switch (this.W) {
            case 4:
                mt7 mt7Var = (mt7) this.a0;
                if (mt7Var.N && TextUtils.isEmpty(mt7Var.R)) {
                    mt7Var.y0();
                    break;
                }
                break;
            case 7:
                if ((getCurrentView() instanceof nk9) && (mk9Var = ((nk9) getCurrentView()).n) != null) {
                    bm.w1(mk9Var);
                    break;
                }
                break;
        }
    }

    @Override // dtc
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
                a04 a04Var = (a04) obj;
                rs1 rs1Var2 = a04Var.l1;
                zz3 zz3Var = a04Var.m1;
                if (zz3Var != null) {
                    zz3Var.G = rs1Var2.getPositionAnimated();
                    zz3Var.invalidate();
                }
                a04Var.b.invalidate();
                invalidate();
                a04.y1 = rs1Var2.getCurrentPosition();
                break;
            case 3:
                ((gr7) obj).b.invalidate();
                break;
            case 4:
                mt7 mt7Var = (mt7) obj;
                at7 at7Var = mt7Var.y;
                if (at7Var != null && (rs1Var = mt7Var.x) != null && !at7Var.Q) {
                    int currentPosition = rs1Var.getCurrentPosition();
                    float positionAnimated = mt7Var.x.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    at7 at7Var2 = mt7Var.y;
                    if (abs < 0.001f) {
                        at7Var2.j(1.0f, currentPosition);
                    } else {
                        at7Var2.j(abs, positionAnimated > f ? currentPosition + 1 : currentPosition - 1);
                    }
                }
                mt7Var.f2();
                int currentPosition2 = getCurrentPosition();
                mt7Var.E1(currentPosition2);
                if (currentPosition2 != mt7Var.f0 && (currentPosition2 == 0 || currentPosition2 == 1)) {
                    mt7Var.f0 = currentPosition2;
                    if (!mt7Var.g0) {
                        mt7Var.h0 = true;
                        i = ((e) mt7Var).currentAccount;
                        boolean z2 = currentPosition2 == 1;
                        eu7 e = eu7.e(i);
                        if (e.c != z2) {
                            e.c = z2;
                            e.q(i);
                            TL_feed.TL_feed_setSelectedTab tL_feed_setSelectedTab = new TL_feed.TL_feed_setSelectedTab();
                            tL_feed_setSelectedTab.open_added = z2;
                            ConnectionsManager.getInstance(i).sendRequest(tL_feed_setSelectedTab, new nx0(i, (byte) 4));
                        }
                    }
                }
                if (currentPosition2 != mt7Var.e0) {
                    mt7Var.e0 = currentPosition2;
                    mt7Var.w1(currentPosition2);
                    mt7Var.W1(currentPosition2);
                    mt7Var.c2(currentPosition2, true);
                    mt7Var.a2(true);
                    break;
                }
                break;
            case 5:
                xc8 xc8Var = (xc8) obj;
                float positionAnimated2 = xc8Var.J.getPositionAnimated();
                xc8Var.N.setSelected(positionAnimated2);
                xc8Var.e.setProgressToGradient(1.0f - m4f.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                xc8Var.L0();
                qc8 G0 = xc8Var.G0();
                o61 o61Var = xc8Var.R;
                if (o61Var != null && G0 != null && G0 != xc8Var.S) {
                    xc8Var.S = G0;
                    qq4 qq4Var = G0.e;
                    o61Var.i((CharSequence) qq4Var.b, true, true);
                    xc8Var.R.g((SpannableStringBuilder) qq4Var.c, true);
                    break;
                }
                break;
            case 6:
                ((dr8) obj).e();
                break;
            case 7:
                ((ok9) obj).b.invalidate();
                break;
            case 8:
                ((yjb) obj).b.invalidate();
                break;
            case 9:
                ((s3c) obj).e();
                break;
            default:
                i1d i1dVar = (i1d) obj;
                i1dVar.k1();
                n3d n3dVar = i1dVar.p0;
                if (n3dVar != null && n3dVar.i1) {
                    n3dVar.h0();
                    break;
                }
                break;
        }
    }

    @Override // dtc
    public final void y(int i) {
        c4d c4dVar;
        switch (this.W) {
            case 10:
                i1d i1dVar = (i1d) this.a0;
                i1dVar.k0 = i;
                if (i != 1 && (c4dVar = i1dVar.o0) != null) {
                    c4dVar.b(false);
                }
                if (i == 1) {
                    i1dVar.x0.post(new pzc(i1dVar, (byte) 9));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rs1(e eVar, Context context, yxb yxbVar, byte b) {
        super(context, yxbVar);
        this.W = b;
        this.a0 = eVar;
    }
}
