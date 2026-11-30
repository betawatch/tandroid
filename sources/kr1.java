// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class kr1 extends umc {
    public final /* synthetic */ byte W;
    public final /* synthetic */ Object a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kr1(byte b, Context context, Object obj) {
        super(context, null);
        this.W = b;
        this.a0 = obj;
    }

    @Override // umc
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

    @Override // umc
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
    @Override // umc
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
                udb udbVar = (udb) obj;
                View currentView = udbVar.l1.getCurrentView();
                if (currentView instanceof pdb) {
                    if (getCurrentPosition() > 0) {
                        udbVar.G0();
                    } else {
                        pdb pdbVar = (pdb) currentView;
                        ArrayList arrayList = pdbVar.M;
                        ra9 ra9Var = pdbVar.f;
                        if (pdbVar.a == 0 && motionEvent != null && (F = ra9Var.F(motionEvent.getX(), motionEvent.getY() - pdbVar.e.getPaddingTop())) != null && (S = RecyclerView.S(F)) >= 0 && S < arrayList.size()) {
                            fdb fdbVar = (fdb) arrayList.get(S);
                            if (fdbVar.a == 3 && !fdbVar.n) {
                                boolean z = xd6.a0;
                                float x = motionEvent.getX();
                                if (!z ? x > hl.M(100.0f) : x < pdbVar.getWidth() - hl.M(100.0f)) {
                                    b = fdbVar.i;
                                    if (b != -1) {
                                        udbVar.G1 = b;
                                        if (b == 3) {
                                            if (!udbVar.r1.isEmpty() && !udbVar.s1.isEmpty()) {
                                                udbVar.H1 = b;
                                            }
                                        } else if (b != 4) {
                                            udbVar.H1 = b;
                                        } else if (!udbVar.n1.isEmpty() && !udbVar.o1.isEmpty()) {
                                            udbVar.H1 = b;
                                        }
                                        pdbVar.g(true);
                                        pdbVar.f(true);
                                    }
                                    if (b != -1) {
                                        return false;
                                    }
                                    udbVar.G0();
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

    @Override // umc, android.view.View
    public final boolean canScrollHorizontally(int i) {
        switch (this.W) {
            case 4:
                return false;
            default:
                return super.canScrollHorizontally(i);
        }
    }

    @Override // umc
    public final boolean g(MotionEvent motionEvent) {
        switch (this.W) {
            case 1:
                return getCurrentPosition() != 2;
            case 4:
                return !((ep7) this.a0).B0(false);
            default:
                return super.g(motionEvent);
        }
    }

    @Override // umc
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

    @Override // umc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.W) {
            case 0:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // umc
    public final void t(View view, View view2, int i, int i2) {
        switch (this.W) {
            case 8:
                udb udbVar = (udb) this.a0;
                if (udbVar.d) {
                    udbVar.G0();
                    break;
                }
                break;
        }
    }

    @Override // umc
    public final void v() {
        switch (this.W) {
            case 1:
                if (getCurrentPosition() == 1) {
                    ((hp2) this.a0).u1.d.g3.O(false);
                    break;
                }
                break;
        }
    }

    @Override // umc
    public final void w() {
        cf9 cf9Var;
        switch (this.W) {
            case 4:
                ep7 ep7Var = (ep7) this.a0;
                if (ep7Var.M && TextUtils.isEmpty(ep7Var.Q)) {
                    ep7Var.k0();
                    break;
                }
                break;
            case 7:
                if ((getCurrentView() instanceof df9) && (cf9Var = ((df9) getCurrentView()).n) != null) {
                    hl.u1(cf9Var);
                    break;
                }
                break;
        }
    }

    @Override // umc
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
                ((hp2) obj).b.invalidate();
                break;
            case 2:
                lx3 lx3Var = (lx3) obj;
                kr1 kr1Var2 = lx3Var.p1;
                kx3 kx3Var = lx3Var.q1;
                if (kx3Var != null) {
                    kx3Var.G = kr1Var2.getPositionAnimated();
                    kx3Var.invalidate();
                }
                lx3Var.b.invalidate();
                invalidate();
                lx3.C1 = kr1Var2.getCurrentPosition();
                break;
            case 3:
                ((fn7) obj).b.invalidate();
                break;
            case 4:
                ep7 ep7Var = (ep7) obj;
                uo7 uo7Var = ep7Var.x;
                if (uo7Var != null && (kr1Var = ep7Var.w) != null && !uo7Var.Q) {
                    int currentPosition = kr1Var.getCurrentPosition();
                    float positionAnimated = ep7Var.w.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    uo7 uo7Var2 = ep7Var.x;
                    if (abs < 0.001f) {
                        uo7Var2.j(1.0f, currentPosition);
                    } else {
                        uo7Var2.j(abs, positionAnimated > f ? currentPosition + 1 : currentPosition - 1);
                    }
                }
                ep7Var.e1();
                ep7Var.O0(getCurrentPosition());
                break;
            case 5:
                n78 n78Var = (n78) obj;
                float positionAnimated2 = n78Var.J.getPositionAnimated();
                n78Var.N.setSelected(positionAnimated2);
                n78Var.e.setProgressToGradient(1.0f - xxe.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                n78Var.J0();
                g78 E0 = n78Var.E0();
                d51 d51Var = n78Var.R;
                if (d51Var != null && E0 != null && E0 != n78Var.S) {
                    n78Var.S = E0;
                    ao4 ao4Var = E0.e;
                    d51Var.i((CharSequence) ao4Var.b, true, true);
                    n78Var.R.g((SpannableStringBuilder) ao4Var.c, true);
                    break;
                }
                break;
            case 6:
                ((ul8) obj).e();
                break;
            case 7:
                ((ef9) obj).b.invalidate();
                break;
            case 8:
                ((udb) obj).b.invalidate();
                break;
            case 9:
                ((ixb) obj).e();
                break;
            default:
                zuc zucVar = (zuc) obj;
                zucVar.i1();
                dxc dxcVar = zucVar.p0;
                if (dxcVar != null && dxcVar.i1) {
                    dxcVar.h0();
                    break;
                }
                break;
        }
    }

    @Override // umc
    public final void z(int i) {
        sxc sxcVar;
        switch (this.W) {
            case 10:
                zuc zucVar = (zuc) this.a0;
                zucVar.k0 = i;
                if (i != 1 && (sxcVar = zucVar.o0) != null) {
                    sxcVar.b(false);
                }
                if (i == 1) {
                    zucVar.x0.post(new gtc(zucVar, (byte) 9));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kr1(e eVar, Context context, trb trbVar, byte b) {
        super(context, trbVar);
        this.W = b;
        this.a0 = eVar;
    }
}
