// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class is1 extends xlc {
    public final /* synthetic */ byte W;
    public final /* synthetic */ Object a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ is1(byte b, Context context, Object obj) {
        super(context, null);
        this.W = b;
        this.a0 = obj;
    }

    @Override // xlc
    public final void B(int i) {
        switch (this.W) {
            case 0:
                if (i == 0) {
                    zv1 zv1Var = (zv1) this.a0;
                    if (zv1Var.H1) {
                        zv1Var.H1 = false;
                        zv1Var.F1.h.clear();
                        break;
                    }
                }
                break;
        }
    }

    @Override // xlc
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
    @Override // xlc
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
                ks1 ks1Var = ((zv1) obj).E1;
                return ks1Var != null && ks1Var.b > 0.5f;
            case 8:
                wcb wcbVar = (wcb) obj;
                View currentView = wcbVar.l1.getCurrentView();
                if (currentView instanceof rcb) {
                    if (getCurrentPosition() > 0) {
                        wcbVar.G0();
                    } else {
                        rcb rcbVar = (rcb) currentView;
                        ArrayList arrayList = rcbVar.M;
                        u99 u99Var = rcbVar.f;
                        if (rcbVar.a == 0 && motionEvent != null && (F = u99Var.F(motionEvent.getX(), motionEvent.getY() - rcbVar.e.getPaddingTop())) != null && (S = RecyclerView.S(F)) >= 0 && S < arrayList.size()) {
                            gcb gcbVar = (gcb) arrayList.get(S);
                            if (gcbVar.a == 3 && !gcbVar.n) {
                                boolean z = nd6.a0;
                                float x = motionEvent.getX();
                                if (!z ? x > hm.L(100.0f) : x < rcbVar.getWidth() - hm.L(100.0f)) {
                                    b = gcbVar.i;
                                    if (b != -1) {
                                        wcbVar.G1 = b;
                                        if (b == 3) {
                                            if (!wcbVar.r1.isEmpty() && !wcbVar.s1.isEmpty()) {
                                                wcbVar.H1 = b;
                                            }
                                        } else if (b != 4) {
                                            wcbVar.H1 = b;
                                        } else if (!wcbVar.n1.isEmpty() && !wcbVar.o1.isEmpty()) {
                                            wcbVar.H1 = b;
                                        }
                                        rcbVar.g(true);
                                        rcbVar.f(true);
                                    }
                                    if (b != -1) {
                                        return false;
                                    }
                                    wcbVar.G0();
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

    @Override // xlc
    public final boolean f(MotionEvent motionEvent) {
        switch (this.W) {
            case 1:
                return getCurrentPosition() != 2;
            case 4:
                return !((qo7) this.a0).u0(false);
            default:
                return super.f(motionEvent);
        }
    }

    @Override // xlc
    public final boolean i(MotionEvent motionEvent) {
        switch (this.W) {
            case 1:
                return false;
            case 4:
                return !((qo7) this.a0).u0(true);
            case 7:
                return false;
            default:
                return super.i(motionEvent);
        }
    }

    @Override // xlc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.W) {
            case 0:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // xlc
    public final void t(View view, View view2, int i, int i2) {
        switch (this.W) {
            case 8:
                wcb wcbVar = (wcb) this.a0;
                if (wcbVar.d) {
                    wcbVar.G0();
                    break;
                }
                break;
        }
    }

    @Override // xlc
    public final void v() {
        switch (this.W) {
            case 1:
                if (getCurrentPosition() == 1) {
                    ((dq2) this.a0).u1.d.g3.O(false);
                    break;
                }
                break;
        }
    }

    @Override // xlc
    public final void w() {
        fe9 fe9Var;
        switch (this.W) {
            case 4:
                qo7 qo7Var = (qo7) this.a0;
                if (qo7Var.M && TextUtils.isEmpty(qo7Var.Q)) {
                    qo7Var.j0();
                    break;
                }
                break;
            case 7:
                if ((getCurrentView() instanceof ge9) && (fe9Var = ((ge9) getCurrentView()).n) != null) {
                    hm.t1(fe9Var);
                    break;
                }
                break;
        }
    }

    @Override // xlc
    public final void x(boolean z) {
        is1 is1Var;
        byte b = this.W;
        Object obj = this.a0;
        switch (b) {
            case 0:
                zv1 zv1Var = (zv1) obj;
                zv1Var.m1.getClass();
                zv1Var.m1.getClass();
                zv1Var.x5();
                break;
            case 1:
                ((dq2) obj).b.invalidate();
                break;
            case 2:
                fy3 fy3Var = (fy3) obj;
                is1 is1Var2 = fy3Var.p1;
                ey3 ey3Var = fy3Var.q1;
                if (ey3Var != null) {
                    ey3Var.G = is1Var2.getPositionAnimated();
                    ey3Var.invalidate();
                }
                fy3Var.b.invalidate();
                invalidate();
                fy3.C1 = is1Var2.getCurrentPosition();
                break;
            case 3:
                ((ym7) obj).b.invalidate();
                break;
            case 4:
                qo7 qo7Var = (qo7) obj;
                go7 go7Var = qo7Var.x;
                if (go7Var != null && (is1Var = qo7Var.w) != null && !go7Var.Q) {
                    int currentPosition = is1Var.getCurrentPosition();
                    float positionAnimated = qo7Var.w.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    go7 go7Var2 = qo7Var.x;
                    if (abs < 0.001f) {
                        go7Var2.j(1.0f, currentPosition);
                    } else {
                        go7Var2.j(abs, positionAnimated > f ? currentPosition + 1 : currentPosition - 1);
                    }
                }
                qo7Var.N0();
                break;
            case 5:
                p68 p68Var = (p68) obj;
                float positionAnimated2 = p68Var.J.getPositionAnimated();
                p68Var.N.setSelected(positionAnimated2);
                p68Var.e.setProgressToGradient(1.0f - owe.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                p68Var.K0();
                i68 F0 = p68Var.F0();
                c61 c61Var = p68Var.R;
                if (c61Var != null && F0 != null && F0 != p68Var.S) {
                    p68Var.S = F0;
                    pk4 pk4Var = F0.e;
                    c61Var.i((CharSequence) pk4Var.b, true, true);
                    p68Var.R.g((SpannableStringBuilder) pk4Var.c, true);
                    break;
                }
                break;
            case 6:
                ((vk8) obj).e();
                break;
            case 7:
                ((he9) obj).b.invalidate();
                break;
            case 8:
                ((wcb) obj).b.invalidate();
                break;
            case 9:
                ((lwb) obj).e();
                break;
            default:
                ytc ytcVar = (ytc) obj;
                ytcVar.f1();
                cwc cwcVar = ytcVar.k0;
                if (cwcVar != null && cwcVar.i1) {
                    cwcVar.h0();
                    break;
                }
                break;
        }
    }

    @Override // xlc
    public final void z(int i) {
        twc twcVar;
        switch (this.W) {
            case 10:
                ytc ytcVar = (ytc) this.a0;
                ytcVar.f0 = i;
                if (i != 1 && (twcVar = ytcVar.j0) != null) {
                    twcVar.b(false);
                }
                if (i == 1) {
                    ytcVar.s0.post(new gsc(ytcVar, (byte) 3));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ is1(e eVar, Context context, wqb wqbVar, byte b) {
        super(context, wqbVar);
        this.W = b;
        this.a0 = eVar;
    }
}
