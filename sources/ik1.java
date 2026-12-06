// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ik1 extends ue9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ik1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // ue9
    public final void a(RecyclerView recyclerView, int i) {
        a aVar;
        a aVar2;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 3:
                fi3 fi3Var = (fi3) obj2;
                ei3[] ei3VarArr = fi3Var.f;
                ((ue9) obj).a(recyclerView, i);
                if (i != 1) {
                    aVar = ((e) fi3Var).actionBar;
                    int i2 = (int) (-aVar.getTranslationY());
                    int currentActionBarHeight = a.getCurrentActionBarHeight();
                    if (i2 != 0 && i2 != currentActionBarHeight) {
                        if (i2 >= currentActionBarHeight / 2) {
                            int i3 = currentActionBarHeight - i2;
                            ei3VarArr[0].d.A0(0, i3, null);
                            j3a j3aVar = ei3VarArr[0].e;
                            if (j3aVar != null) {
                                j3aVar.A0(0, i3, null);
                                break;
                            }
                        } else {
                            int i4 = -i2;
                            ei3VarArr[0].d.A0(0, i4, null);
                            j3a j3aVar2 = ei3VarArr[0].e;
                            if (j3aVar2 != null) {
                                j3aVar2.A0(0, i4, null);
                                break;
                            }
                        }
                    }
                }
                break;
            case 5:
                ((ue9) obj).a(recyclerView, i);
                ((i57) obj2).D.getClass();
                break;
            case 6:
                hg8 hg8Var = (hg8) obj2;
                ((ue9) obj).a(recyclerView, i);
                if (i != 1) {
                    aVar2 = ((e) hg8Var).actionBar;
                    int i5 = (int) (-aVar2.getTranslationY());
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight();
                    if (i5 != 0 && i5 != currentActionBarHeight2) {
                        int i6 = currentActionBarHeight2 / 2;
                        gg8[] gg8VarArr = hg8Var.n;
                        if (i5 >= i6) {
                            gg8VarArr[0].d.A0(0, currentActionBarHeight2 - i5, null);
                            break;
                        } else {
                            gg8VarArr[0].d.A0(0, -i5, null);
                            break;
                        }
                    }
                }
                break;
            case 11:
                if (i == 0) {
                    ((op9) obj2).w3.U();
                    break;
                }
                break;
        }
    }

    @Override // ue9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        int i4;
        a aVar;
        a aVar2;
        View G;
        byte b = this.a;
        float f = 0.0f;
        int i5 = 0;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                mhc mhcVar = ((jk1) obj2).a;
                if (mhcVar.canScrollVertically(1)) {
                    while (i5 < mhcVar.getChildCount()) {
                        if (!(mhcVar.getChildAt(i5) instanceof wn4)) {
                            i5++;
                        }
                    }
                    break;
                }
                ((ne) obj).run();
                break;
            case 1:
                gw1 gw1Var = (gw1) obj2;
                if (recyclerView.getScrollState() == 1) {
                    ul.v1(gw1Var.m1);
                }
                int M0 = ((l96) obj).M0();
                if ((M0 == -1 ? 0 : M0) > 0 && M0 > gw1Var.b4.h - 5) {
                    if (gw1Var.g4 != 7) {
                        gw1Var.getMediaDataController().R0();
                        break;
                    } else if (!gw1Var.Y6 && !gw1Var.U6[0]) {
                        gw1Var.Y6 = true;
                        gw1Var.z6.add(Integer.valueOf(gw1Var.n6));
                        i3 = ((e) gw1Var).currentAccount;
                        mj5 a = mj5.a(i3);
                        String str = gw1Var.J3;
                        i4 = ((e) gw1Var).classGuid;
                        int i6 = gw1Var.d4;
                        int i7 = gw1Var.n6;
                        gw1Var.n6 = i7 + 1;
                        a.e(i4, i6, i7, str);
                        break;
                    }
                }
                break;
            case 2:
                if (((dw2) obj2).X.J1) {
                    ul.v1((FrameLayout) obj);
                    break;
                }
                break;
            case 3:
                ((ue9) obj).b(recyclerView, i, i2);
                fi3 fi3Var = (fi3) obj2;
                ei3 ei3Var = fi3Var.f[0];
                if (recyclerView == ei3Var.d || recyclerView == ei3Var.e) {
                    aVar = ((e) fi3Var).actionBar;
                    float translationY = aVar.getTranslationY();
                    float f2 = translationY - i2;
                    if (f2 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f2 <= 0.0f) {
                        f = f2;
                    }
                    if (f != translationY) {
                        fi3Var.p0(f);
                        break;
                    }
                }
                break;
            case 4:
                to6 to6Var = (to6) obj2;
                if (to6Var.c0 && !to6Var.X) {
                    if (to6Var.Y - ((rs) obj).M0() < 10) {
                        to6Var.i0(true);
                        break;
                    }
                }
                break;
            case 5:
                ((ue9) obj).b(recyclerView, i, i2);
                ((i57) obj2).D.b(recyclerView, i, i2);
                break;
            case 6:
                ((ue9) obj).b(recyclerView, i, i2);
                hg8 hg8Var = (hg8) obj2;
                if (recyclerView == hg8Var.n[0].d) {
                    aVar2 = ((e) hg8Var).actionBar;
                    float translationY2 = aVar2.getTranslationY();
                    float f3 = translationY2 - i2;
                    if (f3 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f3 <= 0.0f) {
                        f = f3;
                    }
                    if (f != translationY2) {
                        hg8Var.n0(f);
                        break;
                    }
                }
                break;
            case 7:
                e eVar = (e) obj;
                iq8 iq8Var = (iq8) obj2;
                mhc mhcVar2 = iq8Var.c;
                if (!(TextUtils.isEmpty(iq8Var.x) ? iq8Var.e : iq8Var.n).isEmpty()) {
                    if (mhcVar2.canScrollVertically(1)) {
                        for (int i8 = 0; i8 < mhcVar2.getChildCount(); i8++) {
                            if (!(mhcVar2.getChildAt(i8) instanceof wn4)) {
                            }
                        }
                    }
                    iq8Var.a(false);
                }
                if (mhcVar2.J1 && !iq8Var.R && eVar.getParentActivity() != null) {
                    ul.v1(eVar.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 8:
                b19 b19Var = (b19) obj2;
                ya yaVar = b19Var.f;
                if (b19Var.isAttachedToWindow()) {
                    if (yaVar.canScrollVertically(1)) {
                        while (i5 < yaVar.getChildCount()) {
                            if (!(yaVar.getChildAt(i5) instanceof wn4)) {
                                i5++;
                            }
                        }
                    }
                    b19Var.e.a();
                }
                ((mna) obj).s();
                break;
            case 9:
                e69 e69Var = (e69) obj;
                float translationY3 = e69Var.getTranslationY();
                float f4 = ((u69) obj2).e0;
                if (translationY3 != f4) {
                    e69Var.setTranslationY(f4);
                    e69Var.invalidate();
                    break;
                }
                break;
            case 10:
                rc9 rc9Var = (rc9) obj2;
                qc9 qc9Var = (qc9) obj;
                if (!qc9Var.h && !qc9Var.i) {
                    if ((rc9Var.c.h3.E.size() - 1) - rc9Var.c.g3.L0() < 5) {
                        qc9Var.a();
                        break;
                    }
                }
                break;
            default:
                op9 op9Var = (op9) obj2;
                ((mp9) obj).v(i2);
                op9Var.w3.F();
                en9 en9Var = op9Var.U3;
                if (en9Var != null && (G = op9Var.G(en9Var)) != null) {
                    if (G.getBottom() <= 0 || G.getTop() >= op9Var.getHeight()) {
                        op9Var.U3 = null;
                        en9Var.clearFocus();
                        ul.v1(op9Var);
                        break;
                    }
                }
                break;
        }
    }
}
