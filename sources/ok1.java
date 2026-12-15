// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ok1 extends xg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ok1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // xg9
    public final void a(RecyclerView recyclerView, int i) {
        a aVar;
        a aVar2;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 3:
                xi3 xi3Var = (xi3) obj2;
                wi3[] wi3VarArr = xi3Var.f;
                ((xg9) obj).a(recyclerView, i);
                if (i != 1) {
                    aVar = ((e) xi3Var).actionBar;
                    int i2 = (int) (-aVar.getTranslationY());
                    int currentActionBarHeight = a.getCurrentActionBarHeight();
                    if (i2 != 0 && i2 != currentActionBarHeight) {
                        if (i2 >= currentActionBarHeight / 2) {
                            int i3 = currentActionBarHeight - i2;
                            wi3VarArr[0].d.B0(0, i3, null);
                            zc9 zc9Var = wi3VarArr[0].e;
                            if (zc9Var != null) {
                                zc9Var.B0(0, i3, null);
                                break;
                            }
                        } else {
                            int i4 = -i2;
                            wi3VarArr[0].d.B0(0, i4, null);
                            zc9 zc9Var2 = wi3VarArr[0].e;
                            if (zc9Var2 != null) {
                                zc9Var2.B0(0, i4, null);
                                break;
                            }
                        }
                    }
                }
                break;
            case 5:
                ((xg9) obj).a(recyclerView, i);
                ((b77) obj2).D.getClass();
                break;
            case 6:
                ki8 ki8Var = (ki8) obj2;
                ((xg9) obj).a(recyclerView, i);
                if (i != 1) {
                    aVar2 = ((e) ki8Var).actionBar;
                    int i5 = (int) (-aVar2.getTranslationY());
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight();
                    if (i5 != 0 && i5 != currentActionBarHeight2) {
                        int i6 = currentActionBarHeight2 / 2;
                        ji8[] ji8VarArr = ki8Var.n;
                        if (i5 >= i6) {
                            ji8VarArr[0].d.B0(0, currentActionBarHeight2 - i5, null);
                            break;
                        } else {
                            ji8VarArr[0].d.B0(0, -i5, null);
                            break;
                        }
                    }
                }
                break;
            case 11:
                if (i == 0) {
                    ((mr9) obj2).w3.U();
                    break;
                }
                break;
        }
    }

    @Override // xg9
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
                akc akcVar = ((pk1) obj2).a;
                if (akcVar.canScrollVertically(1)) {
                    while (i5 < akcVar.getChildCount()) {
                        if (!(akcVar.getChildAt(i5) instanceof ro4)) {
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
                int M0 = ((qb6) obj).M0();
                if ((M0 == -1 ? 0 : M0) > 0 && M0 > gw1Var.b4.h - 5) {
                    if (gw1Var.g4 != 7) {
                        gw1Var.getMediaDataController().R0();
                        break;
                    } else if (!gw1Var.Y6 && !gw1Var.U6[0]) {
                        gw1Var.Y6 = true;
                        gw1Var.z6.add(Integer.valueOf(gw1Var.n6));
                        i3 = ((e) gw1Var).currentAccount;
                        pl5 a = pl5.a(i3);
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
                ((xg9) obj).b(recyclerView, i, i2);
                xi3 xi3Var = (xi3) obj2;
                wi3 wi3Var = xi3Var.f[0];
                if (recyclerView == wi3Var.d || recyclerView == wi3Var.e) {
                    aVar = ((e) xi3Var).actionBar;
                    float translationY = aVar.getTranslationY();
                    float f2 = translationY - i2;
                    if (f2 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f2 <= 0.0f) {
                        f = f2;
                    }
                    if (f != translationY) {
                        xi3Var.q0(f);
                        break;
                    }
                }
                break;
            case 4:
                yq6 yq6Var = (yq6) obj2;
                if (yq6Var.c0 && !yq6Var.X) {
                    if (yq6Var.Y - ((ys) obj).M0() < 10) {
                        yq6Var.j0(true);
                        break;
                    }
                }
                break;
            case 5:
                ((xg9) obj).b(recyclerView, i, i2);
                ((b77) obj2).D.b(recyclerView, i, i2);
                break;
            case 6:
                ((xg9) obj).b(recyclerView, i, i2);
                ki8 ki8Var = (ki8) obj2;
                if (recyclerView == ki8Var.n[0].d) {
                    aVar2 = ((e) ki8Var).actionBar;
                    float translationY2 = aVar2.getTranslationY();
                    float f3 = translationY2 - i2;
                    if (f3 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f3 <= 0.0f) {
                        f = f3;
                    }
                    if (f != translationY2) {
                        ki8Var.o0(f);
                        break;
                    }
                }
                break;
            case 7:
                e eVar = (e) obj;
                js8 js8Var = (js8) obj2;
                akc akcVar2 = js8Var.c;
                if (!(TextUtils.isEmpty(js8Var.x) ? js8Var.e : js8Var.n).isEmpty()) {
                    if (akcVar2.canScrollVertically(1)) {
                        for (int i8 = 0; i8 < akcVar2.getChildCount(); i8++) {
                            if (!(akcVar2.getChildAt(i8) instanceof ro4)) {
                            }
                        }
                    }
                    js8Var.a(false);
                }
                if (akcVar2.J1 && !js8Var.R && eVar.getParentActivity() != null) {
                    bm.w1(eVar.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 8:
                i39 i39Var = (i39) obj2;
                za zaVar = i39Var.f;
                if (i39Var.isAttachedToWindow()) {
                    if (zaVar.canScrollVertically(1)) {
                        while (i5 < zaVar.getChildCount()) {
                            if (!(zaVar.getChildAt(i5) instanceof ro4)) {
                                i5++;
                            }
                        }
                    }
                    i39Var.e.a();
                }
                ((opa) obj).s();
                break;
            case 9:
                i89 i89Var = (i89) obj;
                float translationY3 = i89Var.getTranslationY();
                float f4 = ((y89) obj2).e0;
                if (translationY3 != f4) {
                    i89Var.setTranslationY(f4);
                    i89Var.invalidate();
                    break;
                }
                break;
            case 10:
                ve9 ve9Var = (ve9) obj2;
                ue9 ue9Var = (ue9) obj;
                if (!ue9Var.h && !ue9Var.i) {
                    if ((ve9Var.c.h3.E.size() - 1) - ve9Var.c.g3.L0() < 5) {
                        ue9Var.a();
                        break;
                    }
                }
                break;
            default:
                mr9 mr9Var = (mr9) obj2;
                ((kr9) obj).y(i2);
                mr9Var.w3.F();
                bp9 bp9Var = mr9Var.U3;
                if (bp9Var != null && (H = mr9Var.H(bp9Var)) != null) {
                    if (H.getBottom() <= 0 || H.getTop() >= mr9Var.getHeight()) {
                        mr9Var.U3 = null;
                        bp9Var.clearFocus();
                        bm.w1(mr9Var);
                        break;
                    }
                }
                break;
        }
    }
}
