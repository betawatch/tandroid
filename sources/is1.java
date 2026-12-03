// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class is1 extends woc {
    public final /* synthetic */ byte W;
    public final /* synthetic */ Object a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ is1(byte b, Context context, Object obj) {
        super(context, null);
        this.W = b;
        this.a0 = obj;
    }

    @Override // woc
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
    @Override // woc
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
                sfb sfbVar = (sfb) obj;
                View currentView = sfbVar.h1.getCurrentView();
                if (currentView instanceof nfb) {
                    if (getCurrentPosition() > 0) {
                        sfbVar.A0();
                    } else {
                        nfb nfbVar = (nfb) currentView;
                        ArrayList arrayList = nfbVar.M;
                        mc9 mc9Var = nfbVar.f;
                        if (nfbVar.a == 0 && motionEvent != null && (F = mc9Var.F(motionEvent.getX(), motionEvent.getY() - nfbVar.e.getPaddingTop())) != null && (S = RecyclerView.S(F)) >= 0 && S < arrayList.size()) {
                            cfb cfbVar = (cfb) arrayList.get(S);
                            if (cfbVar.a == 3 && !cfbVar.n) {
                                boolean z = pf6.a0;
                                float x = motionEvent.getX();
                                if (!z ? x > ol.M(100.0f) : x < nfbVar.getWidth() - ol.M(100.0f)) {
                                    b = cfbVar.i;
                                    if (b != -1) {
                                        sfbVar.C1 = b;
                                        if (b == 3) {
                                            if (!sfbVar.n1.isEmpty() && !sfbVar.o1.isEmpty()) {
                                                sfbVar.D1 = b;
                                            }
                                        } else if (b != 4) {
                                            sfbVar.D1 = b;
                                        } else if (!sfbVar.j1.isEmpty() && !sfbVar.k1.isEmpty()) {
                                            sfbVar.D1 = b;
                                        }
                                        nfbVar.g(true);
                                        nfbVar.f(true);
                                    }
                                    if (b != -1) {
                                        return false;
                                    }
                                    sfbVar.A0();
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

    @Override // woc, android.view.View
    public final boolean canScrollHorizontally(int i) {
        switch (this.W) {
            case 4:
                return false;
            default:
                return super.canScrollHorizontally(i);
        }
    }

    @Override // woc
    public final boolean d(MotionEvent motionEvent) {
        switch (this.W) {
            case 1:
                return getCurrentPosition() != 2;
            case 4:
                return !((xq7) this.a0).K0(false);
            default:
                return super.d(motionEvent);
        }
    }

    @Override // woc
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

    @Override // woc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.W) {
            case 0:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // woc
    public final void r(View view, View view2, int i, int i2) {
        switch (this.W) {
            case 8:
                sfb sfbVar = (sfb) this.a0;
                if (sfbVar.d) {
                    sfbVar.A0();
                    break;
                }
                break;
        }
    }

    @Override // woc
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

    @Override // woc
    public final void u() {
        wg9 wg9Var;
        switch (this.W) {
            case 4:
                xq7 xq7Var = (xq7) this.a0;
                if (xq7Var.N && TextUtils.isEmpty(xq7Var.R)) {
                    xq7Var.n0();
                    break;
                }
                break;
            case 7:
                if ((getCurrentView() instanceof xg9) && (wg9Var = ((xg9) getCurrentView()).n) != null) {
                    ol.u1(wg9Var);
                    break;
                }
                break;
        }
    }

    @Override // woc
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
                ((vo7) obj).b.invalidate();
                break;
            case 4:
                xq7 xq7Var = (xq7) obj;
                lq7 lq7Var = xq7Var.y;
                if (lq7Var != null && (is1Var = xq7Var.x) != null && !lq7Var.Q) {
                    int currentPosition = is1Var.getCurrentPosition();
                    float positionAnimated = xq7Var.x.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    lq7 lq7Var2 = xq7Var.y;
                    if (abs < 0.001f) {
                        lq7Var2.j(1.0f, currentPosition);
                    } else {
                        lq7Var2.j(abs, positionAnimated > f ? currentPosition + 1 : currentPosition - 1);
                    }
                }
                xq7Var.x1();
                int currentPosition2 = getCurrentPosition();
                xq7Var.b1(currentPosition2);
                if (currentPosition2 != xq7Var.e0) {
                    xq7Var.e0 = currentPosition2;
                    xq7Var.U0(currentPosition2);
                    xq7Var.p1(currentPosition2);
                    xq7Var.u1(currentPosition2, true);
                    xq7Var.s1(true);
                    break;
                }
                break;
            case 5:
                h98 h98Var = (h98) obj;
                float positionAnimated2 = h98Var.J.getPositionAnimated();
                h98Var.N.setSelected(positionAnimated2);
                h98Var.e.setProgressToGradient(1.0f - zze.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                h98Var.K0();
                a98 F0 = h98Var.F0();
                a61 a61Var = h98Var.R;
                if (a61Var != null && F0 != null && F0 != h98Var.S) {
                    h98Var.S = F0;
                    em4 em4Var = F0.e;
                    a61Var.i((CharSequence) em4Var.b, true, true);
                    h98Var.R.g((SpannableStringBuilder) em4Var.c, true);
                    break;
                }
                break;
            case 6:
                ((pn8) obj).e();
                break;
            case 7:
                ((yg9) obj).b.invalidate();
                break;
            case 8:
                ((sfb) obj).b.invalidate();
                break;
            case 9:
                ((jzb) obj).e();
                break;
            default:
                ywc ywcVar = (ywc) obj;
                ywcVar.j1();
                ezc ezcVar = ywcVar.p0;
                if (ezcVar != null && ezcVar.i1) {
                    ezcVar.h0();
                    break;
                }
                break;
        }
    }

    @Override // woc
    public final void x(int i) {
        tzc tzcVar;
        switch (this.W) {
            case 10:
                ywc ywcVar = (ywc) this.a0;
                ywcVar.k0 = i;
                if (i != 1 && (tzcVar = ywcVar.o0) != null) {
                    tzcVar.b(false);
                }
                if (i == 1) {
                    ywcVar.x0.post(new gvc(ywcVar, (byte) 9));
                    break;
                }
                break;
        }
    }

    @Override // woc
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
    public /* synthetic */ is1(e eVar, Context context, stb stbVar, byte b) {
        super(context, stbVar);
        this.W = b;
        this.a0 = eVar;
    }
}
