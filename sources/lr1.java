// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class lr1 extends srf {
    public final /* synthetic */ byte c0;
    public final /* synthetic */ Object d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lr1(byte b, Context context, Object obj) {
        super(context, null);
        this.c0 = b;
        this.d0 = obj;
    }

    @Override // srf
    public final void A(int i) {
        switch (this.c0) {
            case 0:
                if (i == 0) {
                    ku1 ku1Var = (ku1) this.d0;
                    if (ku1Var.L1) {
                        ku1Var.L1 = false;
                        ku1Var.J1.h.clear();
                        break;
                    }
                }
                break;
        }
    }

    @Override // srf
    public final void F(View view, float f) {
        View view2;
        vz4 vz4Var;
        vz4 vz4Var2;
        ora oraVar;
        ora oraVar2;
        ora oraVar3;
        switch (this.c0) {
            case 9:
                bta btaVar = (bta) this.d0;
                if (getMeasuredWidth() <= 0) {
                    view.setTranslationX(f);
                    break;
                } else {
                    float i = Utilities.i(f / getMeasuredWidth(), 1.0f, -1.0f);
                    view.setTranslationX(((-i) * 2.0f * btaVar.v0) + f);
                    view.setPivotX(i <= 0.0f ? view.getMeasuredWidth() : 0.0f);
                    view.setCameraDistance(view.getMeasuredHeight() * 3.4f);
                    view.setScaleX(1.0f - Math.abs(0.25f * i));
                    view.setRotationY(i * 10.0f);
                    if (view instanceof FrameLayout) {
                        FrameLayout frameLayout = (FrameLayout) view;
                        if (frameLayout.getChildCount() > 0) {
                            view2 = frameLayout.getChildAt(0);
                            vz4Var = btaVar.W1;
                            if (vz4Var != null && view2 == vz4Var.S1 && (oraVar3 = vz4Var.Y1) != null) {
                                oraVar3.invalidate();
                            }
                            if (view2 == btaVar.S1 && (oraVar2 = btaVar.Y1) != null) {
                                oraVar2.invalidate();
                            }
                            vz4Var2 = btaVar.X1;
                            if (vz4Var2 == null && view2 == vz4Var2.S1 && (oraVar = vz4Var2.Y1) != null) {
                                oraVar.invalidate();
                                break;
                            }
                        }
                    }
                    view2 = null;
                    vz4Var = btaVar.W1;
                    if (vz4Var != null) {
                        oraVar3.invalidate();
                    }
                    if (view2 == btaVar.S1) {
                        oraVar2.invalidate();
                    }
                    vz4Var2 = btaVar.X1;
                    if (vz4Var2 == null) {
                    }
                }
                break;
            default:
                super.F(view, f);
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [boolean] */
    @Override // srf
    public final void G() {
        switch (this.c0) {
            case 9:
                super.G();
                int i = this.b;
                bta btaVar = (bta) this.d0;
                if (i != btaVar.C1(false)) {
                    pm.h3(new hu7((Object) this, this.b > btaVar.C1(false), (byte) 17));
                    break;
                }
                break;
            default:
                super.G();
                break;
        }
    }

    @Override // srf
    public final int H() {
        switch (this.c0) {
            case 12:
                return 12;
            default:
                return super.H();
        }
    }

    @Override // srf, android.view.View
    public final boolean canScrollHorizontally(int i) {
        switch (this.c0) {
            case 5:
                return false;
            default:
                return super.canScrollHorizontally(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    @Override // srf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(MotionEvent motionEvent) {
        byte b;
        View H;
        int U;
        byte b2 = this.c0;
        Object obj = this.d0;
        switch (b2) {
            case 0:
                nr1 nr1Var = ((ku1) obj).I1;
                return nr1Var != null && nr1Var.b > 0.5f;
            case 9:
                fsa fsaVar = ((bta) obj).c3;
                return fsaVar == null || fsaVar.c(0);
            case 10:
                j7b j7bVar = (j7b) obj;
                View currentView = j7bVar.k1.getCurrentView();
                if (currentView instanceof e7b) {
                    if (getCurrentPosition() > 0) {
                        j7bVar.B0();
                    } else {
                        e7b e7bVar = (e7b) currentView;
                        ArrayList arrayList = e7bVar.P;
                        a89 a89Var = e7bVar.f;
                        if (e7bVar.a == 0 && motionEvent != null && (H = a89Var.H(motionEvent.getX(), motionEvent.getY() - e7bVar.e.getPaddingTop())) != null && (U = RecyclerView.U(H)) >= 0 && U < arrayList.size()) {
                            u6b u6bVar = (u6b) arrayList.get(U);
                            if (u6bVar.a == 3 && !u6bVar.n) {
                                boolean z = md6.a0;
                                float x = motionEvent.getX();
                                if (!z ? x > pm.M(100.0f) : x < e7bVar.getWidth() - pm.M(100.0f)) {
                                    b = u6bVar.i;
                                    if (b != -1) {
                                        j7bVar.F1 = b;
                                        if (b == 3) {
                                            if (!j7bVar.q1.isEmpty() && !j7bVar.r1.isEmpty()) {
                                                j7bVar.G1 = b;
                                            }
                                        } else if (b != 4) {
                                            j7bVar.G1 = b;
                                        } else if (!j7bVar.m1.isEmpty() && !j7bVar.n1.isEmpty()) {
                                            j7bVar.G1 = b;
                                        }
                                        e7bVar.g(true);
                                        e7bVar.f(true);
                                    }
                                    if (b != -1) {
                                        return false;
                                    }
                                    j7bVar.B0();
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

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.c0) {
            case 9:
                canvas.save();
                bta btaVar = (bta) this.d0;
                canvas.clipRect(btaVar.v0, -getHeight(), getWidth() - btaVar.v0, getHeight() << 1);
                super.dispatchDraw(canvas);
                canvas.restore();
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // srf
    public final boolean g(MotionEvent motionEvent) {
        switch (this.c0) {
            case 1:
                return getCurrentPosition() != 2;
            case 5:
                eo7 eo7Var = (eo7) this.d0;
                ao7[] ao7VarArr = eo7Var.b;
                int length = ao7VarArr.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        zn7 zn7Var = ao7VarArr[i].h;
                        if (!qm8.B(zn7Var) || !zn7Var.x3) {
                            i++;
                        }
                    } else if (!eo7Var.f1(false)) {
                        return true;
                    }
                }
                return false;
            default:
                return super.g(motionEvent);
        }
    }

    @Override // srf
    public final float getAvailableTranslationX() {
        switch (this.c0) {
            case 9:
                return Math.max(1, getMeasuredWidth() - (((bta) this.d0).v0 << 1));
            default:
                return super.getAvailableTranslationX();
        }
    }

    @Override // srf
    public final boolean i(MotionEvent motionEvent) {
        switch (this.c0) {
            case 1:
            case 5:
            case 8:
                return false;
            default:
                return super.i(motionEvent);
        }
    }

    @Override // srf, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        switch (this.c0) {
            case 0:
                return false;
            case 3:
                k67 k67Var = (k67) this.d0;
                int i = 0;
                while (true) {
                    View[] viewArr = k67Var.f.e;
                    if (i < viewArr.length) {
                        View view = viewArr[i];
                        if (view != null) {
                            f67 f67Var = (f67) view;
                            if (f67Var.a == 0) {
                                z = f67Var.e.i;
                            }
                        }
                        i++;
                    } else {
                        z = false;
                    }
                }
                if (z) {
                    return false;
                }
                return B(motionEvent);
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override // srf
    public final void t(View view, View view2, int i, int i2) {
        switch (this.c0) {
            case 10:
                j7b j7bVar = (j7b) this.d0;
                if (j7bVar.d) {
                    j7bVar.B0();
                    break;
                }
                break;
        }
    }

    @Override // srf
    public final void u() {
        switch (this.c0) {
            case 1:
                if (getCurrentPosition() == 1) {
                    ((jo2) this.d0).t1.d.j3.O(false);
                    break;
                }
                break;
            case 3:
                View view = this.e[0];
                if (view instanceof f67) {
                    ((f67) view).e.U();
                    break;
                }
                break;
        }
    }

    @Override // srf
    public final void v() {
        ef1 ef1Var;
        switch (this.c0) {
            case 5:
                eo7 eo7Var = (eo7) this.d0;
                if (eo7Var.Q && TextUtils.isEmpty(eo7Var.U)) {
                    eo7Var.E0();
                    break;
                }
                break;
            case 8:
                if ((getCurrentView() instanceof hc9) && (ef1Var = ((hc9) getCurrentView()).n) != null) {
                    pm.x1(ef1Var);
                    break;
                }
                break;
        }
    }

    @Override // srf
    public final void w(boolean z) {
        int i;
        lr1 lr1Var;
        byte b = this.c0;
        Object obj = this.d0;
        switch (b) {
            case 0:
                ((ku1) obj).E5();
                break;
            case 1:
                ((jo2) obj).b.invalidate();
                break;
            case 2:
                sx3 sx3Var = (sx3) obj;
                lr1 lr1Var2 = sx3Var.o1;
                rx3 rx3Var = sx3Var.p1;
                if (rx3Var != null) {
                    rx3Var.J = lr1Var2.getPositionAnimated();
                    rx3Var.invalidate();
                }
                sx3Var.b.invalidate();
                invalidate();
                sx3.B1 = lr1Var2.getCurrentPosition();
                break;
            case 3:
                k67 k67Var = (k67) obj;
                k67Var.e.setSelectedTab(k67Var.f.getPositionAnimated());
                View[] viewArr = this.e;
                View view = viewArr[0];
                if (view instanceof f67) {
                    ((f67) view).e.F();
                }
                View view2 = viewArr[1];
                if (view2 instanceof f67) {
                    ((f67) view2).e.F();
                    break;
                }
                break;
            case 4:
                ((zl7) obj).b.invalidate();
                break;
            case 5:
                eo7 eo7Var = (eo7) obj;
                sn7 sn7Var = eo7Var.y;
                if (sn7Var != null && (lr1Var = eo7Var.x) != null && !sn7Var.T) {
                    int currentPosition = lr1Var.getCurrentPosition();
                    float positionAnimated = eo7Var.x.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    sn7 sn7Var2 = eo7Var.y;
                    if (abs < 0.001f) {
                        sn7Var2.j(1.0f, currentPosition);
                    } else {
                        sn7Var2.j(abs, positionAnimated > f ? currentPosition + 1 : currentPosition - 1);
                    }
                }
                eo7Var.m2();
                int currentPosition2 = getCurrentPosition();
                eo7Var.J1(currentPosition2);
                if (currentPosition2 != eo7Var.k0 && (currentPosition2 == 0 || currentPosition2 == 1)) {
                    eo7Var.k0 = currentPosition2;
                    if (!eo7Var.l0) {
                        eo7Var.m0 = true;
                        i = ((e) eo7Var).currentAccount;
                        boolean z2 = currentPosition2 == 1;
                        vo7 e = vo7.e(i);
                        if (e.c != z2) {
                            e.c = z2;
                            e.q(i);
                            p6e p6eVar = new p6e();
                            p6eVar.open_added = z2;
                            ConnectionsManager.getInstance(i).sendRequest(p6eVar, new gx0(i, (byte) 4));
                        }
                    }
                }
                if (currentPosition2 != eo7Var.h0) {
                    eo7Var.h0 = currentPosition2;
                    eo7Var.A1(currentPosition2);
                    eo7Var.d2(currentPosition2);
                    eo7Var.j2(currentPosition2, true);
                    eo7Var.h2(true);
                    break;
                }
                break;
            case 6:
                d78 d78Var = (d78) obj;
                float positionAnimated2 = d78Var.M.getPositionAnimated();
                d78Var.Q.setSelected(positionAnimated2);
                d78Var.e.setProgressToGradient(1.0f - s3i.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                d78Var.S0();
                v68 N0 = d78Var.N0();
                e61 e61Var = d78Var.U;
                if (e61Var != null && N0 != null && N0 != d78Var.V) {
                    d78Var.V = N0;
                    u38 u38Var = N0.e;
                    e61Var.i((CharSequence) u38Var.b, true, true);
                    d78Var.U.g((SpannableStringBuilder) u38Var.c, true);
                    break;
                }
                break;
            case 7:
                ((tk8) obj).e();
                break;
            case 8:
                ((ic9) obj).b.invalidate();
                break;
            case 10:
                ((j7b) obj).b.invalidate();
                break;
            case 11:
                ((p0f) obj).e();
                break;
            case 12:
                szf szfVar = (szf) obj;
                szfVar.u1();
                u1g u1gVar = szfVar.s0;
                if (u1gVar != null && u1gVar.l1) {
                    u1gVar.h0();
                    break;
                }
                break;
        }
    }

    @Override // srf
    public final void y(int i) {
        l2g l2gVar;
        switch (this.c0) {
            case 12:
                szf szfVar = (szf) this.d0;
                szfVar.n0 = i;
                if (i != 1 && (l2gVar = szfVar.r0) != null) {
                    l2gVar.b(false);
                }
                if (i == 1) {
                    szfVar.A0.post(new eyf(szfVar, (byte) 9));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lr1(Object obj, Context context, ave aveVar, byte b) {
        super(context, aveVar);
        this.c0 = b;
        this.d0 = obj;
    }
}
