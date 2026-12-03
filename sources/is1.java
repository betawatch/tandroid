// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class is1 extends voc {
    public final /* synthetic */ byte W;
    public final /* synthetic */ Object a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ is1(byte b, Context context, Object obj) {
        super(context, null);
        this.W = b;
        this.a0 = obj;
    }

    @Override // voc
    public final int G() {
        switch (this.W) {
            case 10:
                return 12;
            default:
                return super.G();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    @Override // voc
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
                ks1 ks1Var = ((bw1) obj).E1;
                return ks1Var != null && ks1Var.b > 0.5f;
            case 8:
                rfb rfbVar = (rfb) obj;
                View currentView = rfbVar.h1.getCurrentView();
                if (currentView instanceof mfb) {
                    if (getCurrentPosition() > 0) {
                        rfbVar.A0();
                    } else {
                        mfb mfbVar = (mfb) currentView;
                        ArrayList arrayList = mfbVar.M;
                        lc9 lc9Var = mfbVar.f;
                        if (mfbVar.a == 0 && motionEvent != null && (F = lc9Var.F(motionEvent.getX(), motionEvent.getY() - mfbVar.e.getPaddingTop())) != null && (S = RecyclerView.S(F)) >= 0 && S < arrayList.size()) {
                            bfb bfbVar = (bfb) arrayList.get(S);
                            if (bfbVar.a == 3 && !bfbVar.n) {
                                boolean z = of6.a0;
                                float x = motionEvent.getX();
                                if (!z ? x > ol.M(100.0f) : x < mfbVar.getWidth() - ol.M(100.0f)) {
                                    b = bfbVar.i;
                                    if (b != -1) {
                                        rfbVar.C1 = b;
                                        if (b == 3) {
                                            if (!rfbVar.n1.isEmpty() && !rfbVar.o1.isEmpty()) {
                                                rfbVar.D1 = b;
                                            }
                                        } else if (b != 4) {
                                            rfbVar.D1 = b;
                                        } else if (!rfbVar.j1.isEmpty() && !rfbVar.k1.isEmpty()) {
                                            rfbVar.D1 = b;
                                        }
                                        mfbVar.g(true);
                                        mfbVar.f(true);
                                    }
                                    if (b != -1) {
                                        return false;
                                    }
                                    rfbVar.A0();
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

    @Override // voc, android.view.View
    public final boolean canScrollHorizontally(int i) {
        switch (this.W) {
            case 4:
                return false;
            default:
                return super.canScrollHorizontally(i);
        }
    }

    @Override // voc
    public final boolean d(MotionEvent motionEvent) {
        switch (this.W) {
            case 1:
                return getCurrentPosition() != 2;
            case 4:
                return !((wq7) this.a0).K0(false);
            default:
                return super.d(motionEvent);
        }
    }

    @Override // voc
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

    @Override // voc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.W) {
            case 0:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // voc
    public final void r(View view, View view2, int i, int i2) {
        switch (this.W) {
            case 8:
                rfb rfbVar = (rfb) this.a0;
                if (rfbVar.d) {
                    rfbVar.A0();
                    break;
                }
                break;
        }
    }

    @Override // voc
    public final void t() {
        switch (this.W) {
            case 1:
                if (getCurrentPosition() == 1) {
                    ((nq2) this.a0).q1.d.g3.O(false);
                    break;
                }
                break;
        }
    }

    @Override // voc
    public final void u() {
        vg9 vg9Var;
        switch (this.W) {
            case 4:
                wq7 wq7Var = (wq7) this.a0;
                if (wq7Var.N && TextUtils.isEmpty(wq7Var.R)) {
                    wq7Var.n0();
                    break;
                }
                break;
            case 7:
                if ((getCurrentView() instanceof wg9) && (vg9Var = ((wg9) getCurrentView()).n) != null) {
                    ol.u1(vg9Var);
                    break;
                }
                break;
        }
    }

    @Override // voc
    public final void v(boolean z) {
        is1 is1Var;
        byte b = this.W;
        Object obj = this.a0;
        switch (b) {
            case 0:
                bw1 bw1Var = (bw1) obj;
                bw1Var.m1.getClass();
                bw1Var.m1.getClass();
                bw1Var.x5();
                break;
            case 1:
                ((nq2) obj).b.invalidate();
                break;
            case 2:
                cz3 cz3Var = (cz3) obj;
                is1 is1Var2 = cz3Var.l1;
                bz3 bz3Var = cz3Var.m1;
                if (bz3Var != null) {
                    bz3Var.G = is1Var2.getPositionAnimated();
                    bz3Var.invalidate();
                }
                cz3Var.b.invalidate();
                invalidate();
                cz3.y1 = is1Var2.getCurrentPosition();
                break;
            case 3:
                ((uo7) obj).b.invalidate();
                break;
            case 4:
                wq7 wq7Var = (wq7) obj;
                kq7 kq7Var = wq7Var.y;
                if (kq7Var != null && (is1Var = wq7Var.x) != null && !kq7Var.Q) {
                    int currentPosition = is1Var.getCurrentPosition();
                    float positionAnimated = wq7Var.x.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    kq7 kq7Var2 = wq7Var.y;
                    if (abs < 0.001f) {
                        kq7Var2.j(1.0f, currentPosition);
                    } else {
                        kq7Var2.j(abs, positionAnimated > f ? currentPosition + 1 : currentPosition - 1);
                    }
                }
                wq7Var.x1();
                int currentPosition2 = getCurrentPosition();
                wq7Var.b1(currentPosition2);
                if (currentPosition2 != wq7Var.e0) {
                    wq7Var.e0 = currentPosition2;
                    wq7Var.U0(currentPosition2);
                    wq7Var.p1(currentPosition2);
                    wq7Var.u1(currentPosition2, true);
                    wq7Var.s1(true);
                    break;
                }
                break;
            case 5:
                g98 g98Var = (g98) obj;
                float positionAnimated2 = g98Var.J.getPositionAnimated();
                g98Var.N.setSelected(positionAnimated2);
                g98Var.e.setProgressToGradient(1.0f - yze.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                g98Var.K0();
                z88 F0 = g98Var.F0();
                a61 a61Var = g98Var.R;
                if (a61Var != null && F0 != null && F0 != g98Var.S) {
                    g98Var.S = F0;
                    dm4 dm4Var = F0.e;
                    a61Var.i((CharSequence) dm4Var.b, true, true);
                    g98Var.R.g((SpannableStringBuilder) dm4Var.c, true);
                    break;
                }
                break;
            case 6:
                ((on8) obj).e();
                break;
            case 7:
                ((xg9) obj).b.invalidate();
                break;
            case 8:
                ((rfb) obj).b.invalidate();
                break;
            case 9:
                ((izb) obj).e();
                break;
            default:
                xwc xwcVar = (xwc) obj;
                xwcVar.j1();
                dzc dzcVar = xwcVar.p0;
                if (dzcVar != null && dzcVar.i1) {
                    dzcVar.h0();
                    break;
                }
                break;
        }
    }

    @Override // voc
    public final void x(int i) {
        szc szcVar;
        switch (this.W) {
            case 10:
                xwc xwcVar = (xwc) this.a0;
                xwcVar.k0 = i;
                if (i != 1 && (szcVar = xwcVar.o0) != null) {
                    szcVar.b(false);
                }
                if (i == 1) {
                    xwcVar.x0.post(new fvc(xwcVar, (byte) 9));
                    break;
                }
                break;
        }
    }

    @Override // voc
    public final void z(int i) {
        switch (this.W) {
            case 0:
                if (i == 0) {
                    bw1 bw1Var = (bw1) this.a0;
                    if (bw1Var.H1) {
                        bw1Var.H1 = false;
                        bw1Var.F1.h.clear();
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ is1(e eVar, Context context, rtb rtbVar, byte b) {
        super(context, rtbVar);
        this.W = b;
        this.a0 = eVar;
    }
}
