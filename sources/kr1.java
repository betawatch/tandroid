// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class kr1 extends mlc {
    public final /* synthetic */ byte W;
    public final /* synthetic */ Object a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kr1(byte b, Context context, Object obj) {
        super(context, null);
        this.W = b;
        this.a0 = obj;
    }

    @Override // mlc
    public final void B(int i) {
        switch (this.W) {
            case 0:
                if (i == 0) {
                    cv1 cv1Var = (cv1) this.a0;
                    if (cv1Var.H1) {
                        cv1Var.H1 = false;
                        cv1Var.F1.h.clear();
                        break;
                    }
                }
                break;
        }
    }

    @Override // mlc
    public final int I() {
        switch (this.W) {
            case 10:
                return 12;
            default:
                return super.I();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    @Override // mlc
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
                mr1 mr1Var = ((cv1) obj).E1;
                return mr1Var != null && mr1Var.b > 0.5f;
            case 8:
                ocb ocbVar = (ocb) obj;
                View currentView = ocbVar.l1.getCurrentView();
                if (currentView instanceof jcb) {
                    if (getCurrentPosition() > 0) {
                        ocbVar.G0();
                    } else {
                        jcb jcbVar = (jcb) currentView;
                        ArrayList arrayList = jcbVar.M;
                        l99 l99Var = jcbVar.f;
                        if (jcbVar.a == 0 && motionEvent != null && (F = l99Var.F(motionEvent.getX(), motionEvent.getY() - jcbVar.e.getPaddingTop())) != null && (S = RecyclerView.S(F)) >= 0 && S < arrayList.size()) {
                            zbb zbbVar = (zbb) arrayList.get(S);
                            if (zbbVar.a == 3 && !zbbVar.n) {
                                boolean z = sc6.a0;
                                float x = motionEvent.getX();
                                if (!z ? x > gl.M(100.0f) : x < jcbVar.getWidth() - gl.M(100.0f)) {
                                    b = zbbVar.i;
                                    if (b != -1) {
                                        ocbVar.G1 = b;
                                        if (b == 3) {
                                            if (!ocbVar.r1.isEmpty() && !ocbVar.s1.isEmpty()) {
                                                ocbVar.H1 = b;
                                            }
                                        } else if (b != 4) {
                                            ocbVar.H1 = b;
                                        } else if (!ocbVar.n1.isEmpty() && !ocbVar.o1.isEmpty()) {
                                            ocbVar.H1 = b;
                                        }
                                        jcbVar.g(true);
                                        jcbVar.f(true);
                                    }
                                    if (b != -1) {
                                        return false;
                                    }
                                    ocbVar.G0();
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

    @Override // mlc, android.view.View
    public final boolean canScrollHorizontally(int i) {
        switch (this.W) {
            case 4:
                return false;
            default:
                return super.canScrollHorizontally(i);
        }
    }

    @Override // mlc
    public final boolean f(MotionEvent motionEvent) {
        switch (this.W) {
            case 1:
                return getCurrentPosition() != 2;
            case 4:
                return !((zn7) this.a0).x0(false);
            default:
                return super.f(motionEvent);
        }
    }

    @Override // mlc
    public final boolean i(MotionEvent motionEvent) {
        switch (this.W) {
            case 1:
            case 4:
            case 7:
                return false;
            default:
                return super.i(motionEvent);
        }
    }

    @Override // mlc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.W) {
            case 0:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // mlc
    public final void t(View view, View view2, int i, int i2) {
        switch (this.W) {
            case 8:
                ocb ocbVar = (ocb) this.a0;
                if (ocbVar.d) {
                    ocbVar.G0();
                    break;
                }
                break;
        }
    }

    @Override // mlc
    public final void v() {
        switch (this.W) {
            case 1:
                if (getCurrentPosition() == 1) {
                    ((gp2) this.a0).u1.d.g3.O(false);
                    break;
                }
                break;
        }
    }

    @Override // mlc
    public final void w() {
        vd9 vd9Var;
        switch (this.W) {
            case 4:
                zn7 zn7Var = (zn7) this.a0;
                if (zn7Var.M && TextUtils.isEmpty(zn7Var.Q)) {
                    zn7Var.i0();
                    break;
                }
                break;
            case 7:
                if ((getCurrentView() instanceof wd9) && (vd9Var = ((wd9) getCurrentView()).n) != null) {
                    gl.u1(vd9Var);
                    break;
                }
                break;
        }
    }

    @Override // mlc
    public final void x(boolean z) {
        kr1 kr1Var;
        byte b = this.W;
        Object obj = this.a0;
        switch (b) {
            case 0:
                cv1 cv1Var = (cv1) obj;
                cv1Var.m1.getClass();
                cv1Var.m1.getClass();
                cv1Var.w5();
                break;
            case 1:
                ((gp2) obj).b.invalidate();
                break;
            case 2:
                ix3 ix3Var = (ix3) obj;
                kr1 kr1Var2 = ix3Var.p1;
                hx3 hx3Var = ix3Var.q1;
                if (hx3Var != null) {
                    hx3Var.G = kr1Var2.getPositionAnimated();
                    hx3Var.invalidate();
                }
                ix3Var.b.invalidate();
                invalidate();
                ix3.C1 = kr1Var2.getCurrentPosition();
                break;
            case 3:
                ((dm7) obj).b.invalidate();
                break;
            case 4:
                zn7 zn7Var = (zn7) obj;
                pn7 pn7Var = zn7Var.x;
                if (pn7Var != null && (kr1Var = zn7Var.w) != null && !pn7Var.Q) {
                    int currentPosition = kr1Var.getCurrentPosition();
                    float positionAnimated = zn7Var.w.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    pn7 pn7Var2 = zn7Var.x;
                    if (abs < 0.001f) {
                        pn7Var2.j(1.0f, currentPosition);
                    } else {
                        pn7Var2.j(abs, positionAnimated > f ? currentPosition + 1 : currentPosition - 1);
                    }
                }
                zn7Var.T0();
                zn7Var.F0(getCurrentPosition());
                break;
            case 5:
                g68 g68Var = (g68) obj;
                float positionAnimated2 = g68Var.J.getPositionAnimated();
                g68Var.N.setSelected(positionAnimated2);
                g68Var.e.setProgressToGradient(1.0f - bwe.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                g68Var.J0();
                z58 E0 = g68Var.E0();
                d51 d51Var = g68Var.R;
                if (d51Var != null && E0 != null && E0 != g68Var.S) {
                    g68Var.S = E0;
                    vn4 vn4Var = E0.e;
                    d51Var.i((CharSequence) vn4Var.b, true, true);
                    g68Var.R.g((SpannableStringBuilder) vn4Var.c, true);
                    break;
                }
                break;
            case 6:
                ((lk8) obj).e();
                break;
            case 7:
                ((xd9) obj).b.invalidate();
                break;
            case 8:
                ((ocb) obj).b.invalidate();
                break;
            case 9:
                ((bwb) obj).e();
                break;
            default:
                otc otcVar = (otc) obj;
                otcVar.e1();
                tvc tvcVar = otcVar.k0;
                if (tvcVar != null && tvcVar.i1) {
                    tvcVar.h0();
                    break;
                }
                break;
        }
    }

    @Override // mlc
    public final void z(int i) {
        hwc hwcVar;
        switch (this.W) {
            case 10:
                otc otcVar = (otc) this.a0;
                otcVar.f0 = i;
                if (i != 1 && (hwcVar = otcVar.j0) != null) {
                    hwcVar.b(false);
                }
                if (i == 1) {
                    otcVar.s0.post(new wrc(otcVar, (byte) 3));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kr1(e eVar, Context context, kqb kqbVar, byte b) {
        super(context, kqbVar);
        this.W = b;
        this.a0 = eVar;
    }
}
