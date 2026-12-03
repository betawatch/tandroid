// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ck1 extends ed9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ck1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // ed9
    public final void a(RecyclerView recyclerView, int i) {
        a aVar;
        a aVar2;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 3:
                zh3 zh3Var = (zh3) obj2;
                yh3[] yh3VarArr = zh3Var.f;
                ((ed9) obj).a(recyclerView, i);
                if (i != 1) {
                    aVar = ((e) zh3Var).actionBar;
                    int i2 = (int) (-aVar.getTranslationY());
                    int currentActionBarHeight = a.getCurrentActionBarHeight();
                    if (i2 != 0 && i2 != currentActionBarHeight) {
                        if (i2 >= currentActionBarHeight / 2) {
                            int i3 = currentActionBarHeight - i2;
                            yh3VarArr[0].d.A0(0, i3, null);
                            r1a r1aVar = yh3VarArr[0].e;
                            if (r1aVar != null) {
                                r1aVar.A0(0, i3, null);
                                break;
                            }
                        } else {
                            int i4 = -i2;
                            yh3VarArr[0].d.A0(0, i4, null);
                            r1a r1aVar2 = yh3VarArr[0].e;
                            if (r1aVar2 != null) {
                                r1aVar2.A0(0, i4, null);
                                break;
                            }
                        }
                    }
                }
                break;
            case 5:
                ((ed9) obj).a(recyclerView, i);
                ((q47) obj2).D.getClass();
                break;
            case 6:
                re8 re8Var = (re8) obj2;
                ((ed9) obj).a(recyclerView, i);
                if (i != 1) {
                    aVar2 = ((e) re8Var).actionBar;
                    int i5 = (int) (-aVar2.getTranslationY());
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight();
                    if (i5 != 0 && i5 != currentActionBarHeight2) {
                        int i6 = currentActionBarHeight2 / 2;
                        qe8[] qe8VarArr = re8Var.n;
                        if (i5 >= i6) {
                            qe8VarArr[0].d.A0(0, currentActionBarHeight2 - i5, null);
                            break;
                        } else {
                            qe8VarArr[0].d.A0(0, -i5, null);
                            break;
                        }
                    }
                }
                break;
            case 11:
                if (i == 0) {
                    ((xn9) obj2).v3.U();
                    break;
                }
                break;
        }
    }

    @Override // ed9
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
                pfc pfcVar = ((dk1) obj2).a;
                if (pfcVar.canScrollVertically(1)) {
                    while (i5 < pfcVar.getChildCount()) {
                        if (!(pfcVar.getChildAt(i5) instanceof kn4)) {
                            i5++;
                        }
                    }
                    break;
                }
                ((ge) obj).run();
                break;
            case 1:
                bw1 bw1Var = (bw1) obj2;
                if (recyclerView.getScrollState() == 1) {
                    ol.u1(bw1Var.m1);
                }
                int M0 = ((u86) obj).M0();
                if ((M0 == -1 ? 0 : M0) > 0 && M0 > bw1Var.b4.h - 5) {
                    if (bw1Var.g4 != 7) {
                        bw1Var.getMediaDataController().R0();
                        break;
                    } else if (!bw1Var.Y6 && !bw1Var.U6[0]) {
                        bw1Var.Y6 = true;
                        bw1Var.z6.add(Integer.valueOf(bw1Var.n6));
                        i3 = ((e) bw1Var).currentAccount;
                        wi5 a = wi5.a(i3);
                        String str = bw1Var.J3;
                        i4 = ((e) bw1Var).classGuid;
                        int i6 = bw1Var.d4;
                        int i7 = bw1Var.n6;
                        bw1Var.n6 = i7 + 1;
                        a.e(i4, i6, i7, str);
                        break;
                    }
                }
                break;
            case 2:
                if (((yv2) obj2).X.J1) {
                    ol.u1((FrameLayout) obj);
                    break;
                }
                break;
            case 3:
                ((ed9) obj).b(recyclerView, i, i2);
                zh3 zh3Var = (zh3) obj2;
                yh3 yh3Var = zh3Var.f[0];
                if (recyclerView == yh3Var.d || recyclerView == yh3Var.e) {
                    aVar = ((e) zh3Var).actionBar;
                    float translationY = aVar.getTranslationY();
                    float f2 = translationY - i2;
                    if (f2 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f2 <= 0.0f) {
                        f = f2;
                    }
                    if (f != translationY) {
                        zh3Var.p0(f);
                        break;
                    }
                }
                break;
            case 4:
                bo6 bo6Var = (bo6) obj2;
                if (bo6Var.c0 && !bo6Var.X) {
                    if (bo6Var.Y - ((ls) obj).M0() < 10) {
                        bo6Var.i0(true);
                        break;
                    }
                }
                break;
            case 5:
                ((ed9) obj).b(recyclerView, i, i2);
                ((q47) obj2).D.b(recyclerView, i, i2);
                break;
            case 6:
                ((ed9) obj).b(recyclerView, i, i2);
                re8 re8Var = (re8) obj2;
                if (recyclerView == re8Var.n[0].d) {
                    aVar2 = ((e) re8Var).actionBar;
                    float translationY2 = aVar2.getTranslationY();
                    float f3 = translationY2 - i2;
                    if (f3 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f3 <= 0.0f) {
                        f = f3;
                    }
                    if (f != translationY2) {
                        re8Var.n0(f);
                        break;
                    }
                }
                break;
            case 7:
                e eVar = (e) obj;
                ro8 ro8Var = (ro8) obj2;
                pfc pfcVar2 = ro8Var.c;
                if (!(TextUtils.isEmpty(ro8Var.x) ? ro8Var.e : ro8Var.n).isEmpty()) {
                    if (pfcVar2.canScrollVertically(1)) {
                        for (int i8 = 0; i8 < pfcVar2.getChildCount(); i8++) {
                            if (!(pfcVar2.getChildAt(i8) instanceof kn4)) {
                            }
                        }
                    }
                    ro8Var.a(false);
                }
                if (pfcVar2.J1 && !ro8Var.R && eVar.getParentActivity() != null) {
                    ol.u1(eVar.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 8:
                jz8 jz8Var = (jz8) obj2;
                wa waVar = jz8Var.f;
                if (jz8Var.isAttachedToWindow()) {
                    if (waVar.canScrollVertically(1)) {
                        while (i5 < waVar.getChildCount()) {
                            if (!(waVar.getChildAt(i5) instanceof kn4)) {
                                i5++;
                            }
                        }
                    }
                    jz8Var.e.a();
                }
                ((qla) obj).p();
                break;
            case 9:
                k49 k49Var = (k49) obj;
                float translationY3 = k49Var.getTranslationY();
                float f4 = ((b59) obj2).e0;
                if (translationY3 != f4) {
                    k49Var.setTranslationY(f4);
                    k49Var.invalidate();
                    break;
                }
                break;
            case 10:
                ab9 ab9Var = (ab9) obj2;
                za9 za9Var = (za9) obj;
                if (!za9Var.h && !za9Var.i) {
                    if ((ab9Var.c.g3.E.size() - 1) - ab9Var.c.f3.L0() < 5) {
                        za9Var.a();
                        break;
                    }
                }
                break;
            default:
                xn9 xn9Var = (xn9) obj2;
                ((vn9) obj).u(i2);
                xn9Var.v3.F();
                ml9 ml9Var = xn9Var.T3;
                if (ml9Var != null && (G = xn9Var.G(ml9Var)) != null) {
                    if (G.getBottom() <= 0 || G.getTop() >= xn9Var.getHeight()) {
                        xn9Var.T3 = null;
                        ml9Var.clearFocus();
                        ol.u1(xn9Var);
                        break;
                    }
                }
                break;
        }
    }
}
