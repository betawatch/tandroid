// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class dk1 extends fd9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ dk1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // fd9
    public final void a(RecyclerView recyclerView, int i) {
        a aVar;
        a aVar2;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 3:
                ai3 ai3Var = (ai3) obj2;
                zh3[] zh3VarArr = ai3Var.f;
                ((fd9) obj).a(recyclerView, i);
                if (i != 1) {
                    aVar = ((e) ai3Var).actionBar;
                    int i2 = (int) (-aVar.getTranslationY());
                    int currentActionBarHeight = a.getCurrentActionBarHeight();
                    if (i2 != 0 && i2 != currentActionBarHeight) {
                        if (i2 >= currentActionBarHeight / 2) {
                            int i3 = currentActionBarHeight - i2;
                            zh3VarArr[0].d.A0(0, i3, null);
                            s1a s1aVar = zh3VarArr[0].e;
                            if (s1aVar != null) {
                                s1aVar.A0(0, i3, null);
                                break;
                            }
                        } else {
                            int i4 = -i2;
                            zh3VarArr[0].d.A0(0, i4, null);
                            s1a s1aVar2 = zh3VarArr[0].e;
                            if (s1aVar2 != null) {
                                s1aVar2.A0(0, i4, null);
                                break;
                            }
                        }
                    }
                }
                break;
            case 5:
                ((fd9) obj).a(recyclerView, i);
                ((s47) obj2).D.getClass();
                break;
            case 6:
                se8 se8Var = (se8) obj2;
                ((fd9) obj).a(recyclerView, i);
                if (i != 1) {
                    aVar2 = ((e) se8Var).actionBar;
                    int i5 = (int) (-aVar2.getTranslationY());
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight();
                    if (i5 != 0 && i5 != currentActionBarHeight2) {
                        int i6 = currentActionBarHeight2 / 2;
                        re8[] re8VarArr = se8Var.n;
                        if (i5 >= i6) {
                            re8VarArr[0].d.A0(0, currentActionBarHeight2 - i5, null);
                            break;
                        } else {
                            re8VarArr[0].d.A0(0, -i5, null);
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

    @Override // fd9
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
                qfc qfcVar = ((ek1) obj2).a;
                if (qfcVar.canScrollVertically(1)) {
                    while (i5 < qfcVar.getChildCount()) {
                        if (!(qfcVar.getChildAt(i5) instanceof mn4)) {
                            i5++;
                        }
                    }
                    break;
                }
                ((he) obj).run();
                break;
            case 1:
                cw1 cw1Var = (cw1) obj2;
                if (recyclerView.getScrollState() == 1) {
                    pl.v1(cw1Var.m1);
                }
                int M0 = ((w86) obj).M0();
                if ((M0 == -1 ? 0 : M0) > 0 && M0 > cw1Var.b4.h - 5) {
                    if (cw1Var.g4 != 7) {
                        cw1Var.getMediaDataController().R0();
                        break;
                    } else if (!cw1Var.Y6 && !cw1Var.U6[0]) {
                        cw1Var.Y6 = true;
                        cw1Var.z6.add(Integer.valueOf(cw1Var.n6));
                        i3 = ((e) cw1Var).currentAccount;
                        yi5 a = yi5.a(i3);
                        String str = cw1Var.J3;
                        i4 = ((e) cw1Var).classGuid;
                        int i6 = cw1Var.d4;
                        int i7 = cw1Var.n6;
                        cw1Var.n6 = i7 + 1;
                        a.e(i4, i6, i7, str);
                        break;
                    }
                }
                break;
            case 2:
                if (((zv2) obj2).X.J1) {
                    pl.v1((FrameLayout) obj);
                    break;
                }
                break;
            case 3:
                ((fd9) obj).b(recyclerView, i, i2);
                ai3 ai3Var = (ai3) obj2;
                zh3 zh3Var = ai3Var.f[0];
                if (recyclerView == zh3Var.d || recyclerView == zh3Var.e) {
                    aVar = ((e) ai3Var).actionBar;
                    float translationY = aVar.getTranslationY();
                    float f2 = translationY - i2;
                    if (f2 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f2 <= 0.0f) {
                        f = f2;
                    }
                    if (f != translationY) {
                        ai3Var.p0(f);
                        break;
                    }
                }
                break;
            case 4:
                do6 do6Var = (do6) obj2;
                if (do6Var.c0 && !do6Var.X) {
                    if (do6Var.Y - ((ms) obj).M0() < 10) {
                        do6Var.i0(true);
                        break;
                    }
                }
                break;
            case 5:
                ((fd9) obj).b(recyclerView, i, i2);
                ((s47) obj2).D.b(recyclerView, i, i2);
                break;
            case 6:
                ((fd9) obj).b(recyclerView, i, i2);
                se8 se8Var = (se8) obj2;
                if (recyclerView == se8Var.n[0].d) {
                    aVar2 = ((e) se8Var).actionBar;
                    float translationY2 = aVar2.getTranslationY();
                    float f3 = translationY2 - i2;
                    if (f3 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f3 <= 0.0f) {
                        f = f3;
                    }
                    if (f != translationY2) {
                        se8Var.n0(f);
                        break;
                    }
                }
                break;
            case 7:
                e eVar = (e) obj;
                so8 so8Var = (so8) obj2;
                qfc qfcVar2 = so8Var.c;
                if (!(TextUtils.isEmpty(so8Var.x) ? so8Var.e : so8Var.n).isEmpty()) {
                    if (qfcVar2.canScrollVertically(1)) {
                        for (int i8 = 0; i8 < qfcVar2.getChildCount(); i8++) {
                            if (!(qfcVar2.getChildAt(i8) instanceof mn4)) {
                            }
                        }
                    }
                    so8Var.a(false);
                }
                if (qfcVar2.J1 && !so8Var.R && eVar.getParentActivity() != null) {
                    pl.v1(eVar.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 8:
                lz8 lz8Var = (lz8) obj2;
                wa waVar = lz8Var.f;
                if (lz8Var.isAttachedToWindow()) {
                    if (waVar.canScrollVertically(1)) {
                        while (i5 < waVar.getChildCount()) {
                            if (!(waVar.getChildAt(i5) instanceof mn4)) {
                                i5++;
                            }
                        }
                    }
                    lz8Var.e.a();
                }
                ((sla) obj).r();
                break;
            case 9:
                l49 l49Var = (l49) obj;
                float translationY3 = l49Var.getTranslationY();
                float f4 = ((c59) obj2).e0;
                if (translationY3 != f4) {
                    l49Var.setTranslationY(f4);
                    l49Var.invalidate();
                    break;
                }
                break;
            case 10:
                bb9 bb9Var = (bb9) obj2;
                ab9 ab9Var = (ab9) obj;
                if (!ab9Var.h && !ab9Var.i) {
                    if ((bb9Var.c.g3.E.size() - 1) - bb9Var.c.f3.L0() < 5) {
                        ab9Var.a();
                        break;
                    }
                }
                break;
            default:
                xn9 xn9Var = (xn9) obj2;
                ((vn9) obj).u(i2);
                xn9Var.v3.F();
                nl9 nl9Var = xn9Var.T3;
                if (nl9Var != null && (G = xn9Var.G(nl9Var)) != null) {
                    if (G.getBottom() <= 0 || G.getTop() >= xn9Var.getHeight()) {
                        xn9Var.T3 = null;
                        nl9Var.clearFocus();
                        pl.v1(xn9Var);
                        break;
                    }
                }
                break;
        }
    }
}
