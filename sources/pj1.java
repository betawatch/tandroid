// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class pj1 extends oc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pj1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // oc9
    public final void a(RecyclerView recyclerView, int i) {
        a aVar;
        a aVar2;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 3:
                gh3 gh3Var = (gh3) obj2;
                fh3[] fh3VarArr = gh3Var.f;
                ((oc9) obj).a(recyclerView, i);
                if (i != 1) {
                    aVar = ((e) gh3Var).actionBar;
                    int i2 = (int) (-aVar.getTranslationY());
                    int currentActionBarHeight = a.getCurrentActionBarHeight();
                    if (i2 != 0 && i2 != currentActionBarHeight) {
                        if (i2 >= currentActionBarHeight / 2) {
                            int i3 = currentActionBarHeight - i2;
                            fh3VarArr[0].d.A0(0, i3, null);
                            b1a b1aVar = fh3VarArr[0].e;
                            if (b1aVar != null) {
                                b1aVar.A0(0, i3, null);
                                break;
                            }
                        } else {
                            int i4 = -i2;
                            fh3VarArr[0].d.A0(0, i4, null);
                            b1a b1aVar2 = fh3VarArr[0].e;
                            if (b1aVar2 != null) {
                                b1aVar2.A0(0, i4, null);
                                break;
                            }
                        }
                    }
                }
                break;
            case 5:
                ((oc9) obj).a(recyclerView, i);
                ((y37) obj2).D.getClass();
                break;
            case 6:
                be8 be8Var = (be8) obj2;
                ((oc9) obj).a(recyclerView, i);
                if (i != 1) {
                    aVar2 = ((e) be8Var).actionBar;
                    int i5 = (int) (-aVar2.getTranslationY());
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight();
                    if (i5 != 0 && i5 != currentActionBarHeight2) {
                        int i6 = currentActionBarHeight2 / 2;
                        ae8[] ae8VarArr = be8Var.n;
                        if (i5 >= i6) {
                            ae8VarArr[0].d.A0(0, currentActionBarHeight2 - i5, null);
                            break;
                        } else {
                            ae8VarArr[0].d.A0(0, -i5, null);
                            break;
                        }
                    }
                }
                break;
            case 11:
                if (i == 0) {
                    ((hn9) obj2).v3.U();
                    break;
                }
                break;
        }
    }

    @Override // oc9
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
                tec tecVar = ((qj1) obj2).a;
                if (tecVar.canScrollVertically(1)) {
                    while (i5 < tecVar.getChildCount()) {
                        if (!(tecVar.getChildAt(i5) instanceof sm4)) {
                            i5++;
                        }
                    }
                    break;
                }
                ((yd) obj).run();
                break;
            case 1:
                ov1 ov1Var = (ov1) obj2;
                if (recyclerView.getScrollState() == 1) {
                    gl.u1(ov1Var.m1);
                }
                int M0 = ((b86) obj).M0();
                if ((M0 == -1 ? 0 : M0) > 0 && M0 > ov1Var.b4.h - 5) {
                    if (ov1Var.g4 != 7) {
                        ov1Var.getMediaDataController().R0();
                        break;
                    } else if (!ov1Var.Y6 && !ov1Var.U6[0]) {
                        ov1Var.Y6 = true;
                        ov1Var.z6.add(Integer.valueOf(ov1Var.n6));
                        i3 = ((e) ov1Var).currentAccount;
                        di5 a = di5.a(i3);
                        String str = ov1Var.J3;
                        i4 = ((e) ov1Var).classGuid;
                        int i6 = ov1Var.d4;
                        int i7 = ov1Var.n6;
                        ov1Var.n6 = i7 + 1;
                        a.e(i4, i6, i7, str);
                        break;
                    }
                }
                break;
            case 2:
                if (((fv2) obj2).X.J1) {
                    gl.u1((FrameLayout) obj);
                    break;
                }
                break;
            case 3:
                ((oc9) obj).b(recyclerView, i, i2);
                gh3 gh3Var = (gh3) obj2;
                fh3 fh3Var = gh3Var.f[0];
                if (recyclerView == fh3Var.d || recyclerView == fh3Var.e) {
                    aVar = ((e) gh3Var).actionBar;
                    float translationY = aVar.getTranslationY();
                    float f2 = translationY - i2;
                    if (f2 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f2 <= 0.0f) {
                        f = f2;
                    }
                    if (f != translationY) {
                        gh3Var.o0(f);
                        break;
                    }
                }
                break;
            case 4:
                jn6 jn6Var = (jn6) obj2;
                if (jn6Var.c0 && !jn6Var.X) {
                    if (jn6Var.Y - ((yr) obj).M0() < 10) {
                        jn6Var.h0(true);
                        break;
                    }
                }
                break;
            case 5:
                ((oc9) obj).b(recyclerView, i, i2);
                ((y37) obj2).D.b(recyclerView, i, i2);
                break;
            case 6:
                ((oc9) obj).b(recyclerView, i, i2);
                be8 be8Var = (be8) obj2;
                if (recyclerView == be8Var.n[0].d) {
                    aVar2 = ((e) be8Var).actionBar;
                    float translationY2 = aVar2.getTranslationY();
                    float f3 = translationY2 - i2;
                    if (f3 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f3 <= 0.0f) {
                        f = f3;
                    }
                    if (f != translationY2) {
                        be8Var.m0(f);
                        break;
                    }
                }
                break;
            case 7:
                e eVar = (e) obj;
                co8 co8Var = (co8) obj2;
                tec tecVar2 = co8Var.c;
                if (!(TextUtils.isEmpty(co8Var.x) ? co8Var.e : co8Var.n).isEmpty()) {
                    if (tecVar2.canScrollVertically(1)) {
                        for (int i8 = 0; i8 < tecVar2.getChildCount(); i8++) {
                            if (!(tecVar2.getChildAt(i8) instanceof sm4)) {
                            }
                        }
                    }
                    co8Var.a(false);
                }
                if (tecVar2.J1 && !co8Var.R && eVar.getParentActivity() != null) {
                    gl.u1(eVar.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 8:
                sy8 sy8Var = (sy8) obj2;
                va vaVar = sy8Var.f;
                if (sy8Var.isAttachedToWindow()) {
                    if (vaVar.canScrollVertically(1)) {
                        while (i5 < vaVar.getChildCount()) {
                            if (!(vaVar.getChildAt(i5) instanceof sm4)) {
                                i5++;
                            }
                        }
                    }
                    sy8Var.e.a();
                }
                ((bla) obj).p();
                break;
            case 9:
                t39 t39Var = (t39) obj;
                float translationY3 = t39Var.getTranslationY();
                float f4 = ((j49) obj2).e0;
                if (translationY3 != f4) {
                    t39Var.setTranslationY(f4);
                    t39Var.invalidate();
                    break;
                }
                break;
            case 10:
                ia9 ia9Var = (ia9) obj2;
                ha9 ha9Var = (ha9) obj;
                if (!ha9Var.h && !ha9Var.i) {
                    if ((ia9Var.c.g3.E.size() - 1) - ia9Var.c.f3.L0() < 5) {
                        ha9Var.a();
                        break;
                    }
                }
                break;
            default:
                hn9 hn9Var = (hn9) obj2;
                ((fn9) obj).q(i2);
                hn9Var.v3.F();
                wk9 wk9Var = hn9Var.T3;
                if (wk9Var != null && (G = hn9Var.G(wk9Var)) != null) {
                    if (G.getBottom() <= 0 || G.getTop() >= hn9Var.getHeight()) {
                        hn9Var.T3 = null;
                        wk9Var.clearFocus();
                        gl.u1(hn9Var);
                        break;
                    }
                }
                break;
        }
    }
}
