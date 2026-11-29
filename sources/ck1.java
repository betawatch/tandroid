// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ck1 extends na9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ck1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // na9
    public final void a(RecyclerView recyclerView, int i) {
        a aVar;
        a aVar2;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 3:
                kh3 kh3Var = (kh3) obj2;
                jh3[] jh3VarArr = kh3Var.f;
                ((na9) obj).a(recyclerView, i);
                if (i != 1) {
                    aVar = ((e) kh3Var).actionBar;
                    int i2 = (int) (-aVar.getTranslationY());
                    int currentActionBarHeight = a.getCurrentActionBarHeight();
                    if (i2 != 0 && i2 != currentActionBarHeight) {
                        if (i2 >= currentActionBarHeight / 2) {
                            int i3 = currentActionBarHeight - i2;
                            jh3VarArr[0].d.y0(0, i3, null);
                            az9 az9Var = jh3VarArr[0].e;
                            if (az9Var != null) {
                                az9Var.y0(0, i3, null);
                                break;
                            }
                        } else {
                            int i4 = -i2;
                            jh3VarArr[0].d.y0(0, i4, null);
                            az9 az9Var2 = jh3VarArr[0].e;
                            if (az9Var2 != null) {
                                az9Var2.y0(0, i4, null);
                                break;
                            }
                        }
                    }
                }
                break;
            case 5:
                ((na9) obj).a(recyclerView, i);
                ((r27) obj2).D.getClass();
                break;
            case 6:
                ac8 ac8Var = (ac8) obj2;
                ((na9) obj).a(recyclerView, i);
                if (i != 1) {
                    aVar2 = ((e) ac8Var).actionBar;
                    int i5 = (int) (-aVar2.getTranslationY());
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight();
                    if (i5 != 0 && i5 != currentActionBarHeight2) {
                        int i6 = currentActionBarHeight2 / 2;
                        zb8[] zb8VarArr = ac8Var.n;
                        if (i5 >= i6) {
                            ((u99) zb8VarArr[0].f).y0(0, currentActionBarHeight2 - i5, null);
                            break;
                        } else {
                            ((u99) zb8VarArr[0].f).y0(0, -i5, null);
                            break;
                        }
                    }
                }
                break;
            case 11:
                if (i == 0) {
                    ((hl9) obj2).v3.U();
                    break;
                }
                break;
        }
    }

    @Override // na9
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
                scc sccVar = ((dk1) obj2).a;
                if (sccVar.canScrollVertically(1)) {
                    while (i5 < sccVar.getChildCount()) {
                        if (!(sccVar.getChildAt(i5) instanceof xl4)) {
                            i5++;
                        }
                    }
                    break;
                }
                ((ze) obj).run();
                break;
            case 1:
                zv1 zv1Var = (zv1) obj2;
                if (recyclerView.getScrollState() == 1) {
                    hm.t1(zv1Var.m1);
                }
                int M0 = ((v66) obj).M0();
                if ((M0 == -1 ? 0 : M0) > 0 && M0 > zv1Var.b4.h - 5) {
                    if (zv1Var.g4 != 7) {
                        zv1Var.getMediaDataController().R0();
                        break;
                    } else if (!zv1Var.Y6 && !zv1Var.U6[0]) {
                        zv1Var.Y6 = true;
                        zv1Var.z6.add(Integer.valueOf(zv1Var.n6));
                        i3 = ((e) zv1Var).currentAccount;
                        wg5 a = wg5.a(i3);
                        String str = zv1Var.J3;
                        i4 = ((e) zv1Var).classGuid;
                        int i6 = zv1Var.d4;
                        int i7 = zv1Var.n6;
                        zv1Var.n6 = i7 + 1;
                        a.e(i4, i6, i7, str);
                        break;
                    }
                }
                break;
            case 2:
                if (((hv2) obj2).X.J1) {
                    hm.t1((FrameLayout) obj);
                    break;
                }
                break;
            case 3:
                ((na9) obj).b(recyclerView, i, i2);
                kh3 kh3Var = (kh3) obj2;
                jh3 jh3Var = kh3Var.f[0];
                if (recyclerView == jh3Var.d || recyclerView == jh3Var.e) {
                    aVar = ((e) kh3Var).actionBar;
                    float translationY = aVar.getTranslationY();
                    float f2 = translationY - i2;
                    if (f2 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f2 <= 0.0f) {
                        f = f2;
                    }
                    if (f != translationY) {
                        kh3Var.p0(f);
                        break;
                    }
                }
                break;
            case 4:
                cm6 cm6Var = (cm6) obj2;
                if (cm6Var.c0 && !cm6Var.X) {
                    if (cm6Var.Y - ((zs) obj).M0() < 10) {
                        cm6Var.i0(true);
                        break;
                    }
                }
                break;
            case 5:
                ((na9) obj).b(recyclerView, i, i2);
                ((r27) obj2).D.b(recyclerView, i, i2);
                break;
            case 6:
                ((na9) obj).b(recyclerView, i, i2);
                ac8 ac8Var = (ac8) obj2;
                if (recyclerView == ((u99) ac8Var.n[0].f)) {
                    aVar2 = ((e) ac8Var).actionBar;
                    float translationY2 = aVar2.getTranslationY();
                    float f3 = translationY2 - i2;
                    if (f3 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f3 <= 0.0f) {
                        f = f3;
                    }
                    if (f != translationY2) {
                        ac8Var.n0(f);
                        break;
                    }
                }
                break;
            case 7:
                e eVar = (e) obj;
                yl8 yl8Var = (yl8) obj2;
                scc sccVar2 = yl8Var.c;
                if (!(TextUtils.isEmpty(yl8Var.x) ? yl8Var.e : yl8Var.n).isEmpty()) {
                    if (sccVar2.canScrollVertically(1)) {
                        for (int i8 = 0; i8 < sccVar2.getChildCount(); i8++) {
                            if (!(sccVar2.getChildAt(i8) instanceof xl4)) {
                            }
                        }
                    }
                    yl8Var.a(false);
                }
                if (sccVar2.J1 && !yl8Var.R && eVar.getParentActivity() != null) {
                    hm.t1(eVar.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 8:
                qw8 qw8Var = (qw8) obj2;
                wa waVar = qw8Var.f;
                if (qw8Var.isAttachedToWindow()) {
                    if (waVar.canScrollVertically(1)) {
                        while (i5 < waVar.getChildCount()) {
                            if (!(waVar.getChildAt(i5) instanceof xl4)) {
                                i5++;
                            }
                        }
                    }
                    qw8Var.e.a();
                }
                ((xia) obj).p();
                break;
            case 9:
                r19 r19Var = (r19) obj;
                float translationY3 = r19Var.getTranslationY();
                float f4 = ((i29) obj2).e0;
                if (translationY3 != f4) {
                    r19Var.setTranslationY(f4);
                    r19Var.invalidate();
                    break;
                }
                break;
            case 10:
                g89 g89Var = (g89) obj2;
                f89 f89Var = (f89) obj;
                if (!f89Var.h && !f89Var.i) {
                    if ((g89Var.c.g3.E.size() - 1) - g89Var.c.f3.L0() < 5) {
                        f89Var.a();
                        break;
                    }
                }
                break;
            default:
                hl9 hl9Var = (hl9) obj2;
                ((fl9) obj).z(i2);
                hl9Var.v3.F();
                vi9 vi9Var = hl9Var.T3;
                if (vi9Var != null && (G = hl9Var.G(vi9Var)) != null) {
                    if (G.getBottom() <= 0 || G.getTop() >= hl9Var.getHeight()) {
                        hl9Var.T3 = null;
                        vi9Var.clearFocus();
                        hm.t1(hl9Var);
                        break;
                    }
                }
                break;
        }
    }
}
