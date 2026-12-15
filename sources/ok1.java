// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ok1 extends rg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ok1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // rg9
    public final void a(RecyclerView recyclerView, int i) {
        a aVar;
        a aVar2;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 3:
                wi3 wi3Var = (wi3) obj2;
                vi3[] vi3VarArr = wi3Var.f;
                ((rg9) obj).a(recyclerView, i);
                if (i != 1) {
                    aVar = ((e) wi3Var).actionBar;
                    int i2 = (int) (-aVar.getTranslationY());
                    int currentActionBarHeight = a.getCurrentActionBarHeight();
                    if (i2 != 0 && i2 != currentActionBarHeight) {
                        if (i2 >= currentActionBarHeight / 2) {
                            int i3 = currentActionBarHeight - i2;
                            vi3VarArr[0].d.B0(0, i3, null);
                            tc9 tc9Var = vi3VarArr[0].e;
                            if (tc9Var != null) {
                                tc9Var.B0(0, i3, null);
                                break;
                            }
                        } else {
                            int i4 = -i2;
                            vi3VarArr[0].d.B0(0, i4, null);
                            tc9 tc9Var2 = vi3VarArr[0].e;
                            if (tc9Var2 != null) {
                                tc9Var2.B0(0, i4, null);
                                break;
                            }
                        }
                    }
                }
                break;
            case 5:
                ((rg9) obj).a(recyclerView, i);
                ((v67) obj2).D.getClass();
                break;
            case 6:
                ei8 ei8Var = (ei8) obj2;
                ((rg9) obj).a(recyclerView, i);
                if (i != 1) {
                    aVar2 = ((e) ei8Var).actionBar;
                    int i5 = (int) (-aVar2.getTranslationY());
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight();
                    if (i5 != 0 && i5 != currentActionBarHeight2) {
                        int i6 = currentActionBarHeight2 / 2;
                        di8[] di8VarArr = ei8Var.n;
                        if (i5 >= i6) {
                            di8VarArr[0].d.B0(0, currentActionBarHeight2 - i5, null);
                            break;
                        } else {
                            di8VarArr[0].d.B0(0, -i5, null);
                            break;
                        }
                    }
                }
                break;
            case 11:
                if (i == 0) {
                    ((gr9) obj2).w3.U();
                    break;
                }
                break;
        }
    }

    @Override // rg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        int i4;
        a aVar;
        a aVar2;
        View H;
        byte b = this.a;
        float f = 0.0f;
        int i5 = 0;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                pjc pjcVar = ((pk1) obj2).a;
                if (pjcVar.canScrollVertically(1)) {
                    while (i5 < pjcVar.getChildCount()) {
                        if (!(pjcVar.getChildAt(i5) instanceof oo4)) {
                            i5++;
                        }
                    }
                    break;
                }
                ((be) obj).run();
                break;
            case 1:
                gw1 gw1Var = (gw1) obj2;
                if (recyclerView.getScrollState() == 1) {
                    bm.w1(gw1Var.m1);
                }
                int M0 = ((lb6) obj).M0();
                if ((M0 == -1 ? 0 : M0) > 0 && M0 > gw1Var.b4.h - 5) {
                    if (gw1Var.g4 != 7) {
                        gw1Var.getMediaDataController().R0();
                        break;
                    } else if (!gw1Var.Y6 && !gw1Var.U6[0]) {
                        gw1Var.Y6 = true;
                        gw1Var.z6.add(Integer.valueOf(gw1Var.n6));
                        i3 = ((e) gw1Var).currentAccount;
                        kl5 a = kl5.a(i3);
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
                if (((tw2) obj2).X.J1) {
                    bm.w1((FrameLayout) obj);
                    break;
                }
                break;
            case 3:
                ((rg9) obj).b(recyclerView, i, i2);
                wi3 wi3Var = (wi3) obj2;
                vi3 vi3Var = wi3Var.f[0];
                if (recyclerView == vi3Var.d || recyclerView == vi3Var.e) {
                    aVar = ((e) wi3Var).actionBar;
                    float translationY = aVar.getTranslationY();
                    float f2 = translationY - i2;
                    if (f2 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f2 <= 0.0f) {
                        f = f2;
                    }
                    if (f != translationY) {
                        wi3Var.q0(f);
                        break;
                    }
                }
                break;
            case 4:
                tq6 tq6Var = (tq6) obj2;
                if (tq6Var.c0 && !tq6Var.X) {
                    if (tq6Var.Y - ((ys) obj).M0() < 10) {
                        tq6Var.j0(true);
                        break;
                    }
                }
                break;
            case 5:
                ((rg9) obj).b(recyclerView, i, i2);
                ((v67) obj2).D.b(recyclerView, i, i2);
                break;
            case 6:
                ((rg9) obj).b(recyclerView, i, i2);
                ei8 ei8Var = (ei8) obj2;
                if (recyclerView == ei8Var.n[0].d) {
                    aVar2 = ((e) ei8Var).actionBar;
                    float translationY2 = aVar2.getTranslationY();
                    float f3 = translationY2 - i2;
                    if (f3 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f3 <= 0.0f) {
                        f = f3;
                    }
                    if (f != translationY2) {
                        ei8Var.o0(f);
                        break;
                    }
                }
                break;
            case 7:
                e eVar = (e) obj;
                ds8 ds8Var = (ds8) obj2;
                pjc pjcVar2 = ds8Var.c;
                if (!(TextUtils.isEmpty(ds8Var.x) ? ds8Var.e : ds8Var.n).isEmpty()) {
                    if (pjcVar2.canScrollVertically(1)) {
                        for (int i8 = 0; i8 < pjcVar2.getChildCount(); i8++) {
                            if (!(pjcVar2.getChildAt(i8) instanceof oo4)) {
                            }
                        }
                    }
                    ds8Var.a(false);
                }
                if (pjcVar2.J1 && !ds8Var.R && eVar.getParentActivity() != null) {
                    bm.w1(eVar.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 8:
                c39 c39Var = (c39) obj2;
                za zaVar = c39Var.f;
                if (c39Var.isAttachedToWindow()) {
                    if (zaVar.canScrollVertically(1)) {
                        while (i5 < zaVar.getChildCount()) {
                            if (!(zaVar.getChildAt(i5) instanceof oo4)) {
                                i5++;
                            }
                        }
                    }
                    c39Var.e.a();
                }
                ((ipa) obj).s();
                break;
            case 9:
                c89 c89Var = (c89) obj;
                float translationY3 = c89Var.getTranslationY();
                float f4 = ((s89) obj2).e0;
                if (translationY3 != f4) {
                    c89Var.setTranslationY(f4);
                    c89Var.invalidate();
                    break;
                }
                break;
            case 10:
                pe9 pe9Var = (pe9) obj2;
                oe9 oe9Var = (oe9) obj;
                if (!oe9Var.h && !oe9Var.i) {
                    if ((pe9Var.c.h3.E.size() - 1) - pe9Var.c.g3.L0() < 5) {
                        oe9Var.a();
                        break;
                    }
                }
                break;
            default:
                gr9 gr9Var = (gr9) obj2;
                ((er9) obj).x(i2);
                gr9Var.w3.F();
                vo9 vo9Var = gr9Var.U3;
                if (vo9Var != null && (H = gr9Var.H(vo9Var)) != null) {
                    if (H.getBottom() <= 0 || H.getTop() >= gr9Var.getHeight()) {
                        gr9Var.U3 = null;
                        vo9Var.clearFocus();
                        bm.w1(gr9Var);
                        break;
                    }
                }
                break;
        }
    }
}
