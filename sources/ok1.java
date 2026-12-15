// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ok1 extends vg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ok1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // vg9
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
                ((vg9) obj).a(recyclerView, i);
                if (i != 1) {
                    aVar = ((e) xi3Var).actionBar;
                    int i2 = (int) (-aVar.getTranslationY());
                    int currentActionBarHeight = a.getCurrentActionBarHeight();
                    if (i2 != 0 && i2 != currentActionBarHeight) {
                        if (i2 >= currentActionBarHeight / 2) {
                            int i3 = currentActionBarHeight - i2;
                            wi3VarArr[0].d.B0(0, i3, null);
                            xc9 xc9Var = wi3VarArr[0].e;
                            if (xc9Var != null) {
                                xc9Var.B0(0, i3, null);
                                break;
                            }
                        } else {
                            int i4 = -i2;
                            wi3VarArr[0].d.B0(0, i4, null);
                            xc9 xc9Var2 = wi3VarArr[0].e;
                            if (xc9Var2 != null) {
                                xc9Var2.B0(0, i4, null);
                                break;
                            }
                        }
                    }
                }
                break;
            case 5:
                ((vg9) obj).a(recyclerView, i);
                ((z67) obj2).D.getClass();
                break;
            case 6:
                ii8 ii8Var = (ii8) obj2;
                ((vg9) obj).a(recyclerView, i);
                if (i != 1) {
                    aVar2 = ((e) ii8Var).actionBar;
                    int i5 = (int) (-aVar2.getTranslationY());
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight();
                    if (i5 != 0 && i5 != currentActionBarHeight2) {
                        int i6 = currentActionBarHeight2 / 2;
                        hi8[] hi8VarArr = ii8Var.n;
                        if (i5 >= i6) {
                            hi8VarArr[0].d.B0(0, currentActionBarHeight2 - i5, null);
                            break;
                        } else {
                            hi8VarArr[0].d.B0(0, -i5, null);
                            break;
                        }
                    }
                }
                break;
            case 11:
                if (i == 0) {
                    ((kr9) obj2).w3.U();
                    break;
                }
                break;
        }
    }

    @Override // vg9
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
                yjc yjcVar = ((pk1) obj2).a;
                if (yjcVar.canScrollVertically(1)) {
                    while (i5 < yjcVar.getChildCount()) {
                        if (!(yjcVar.getChildAt(i5) instanceof ro4)) {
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
                int M0 = ((ob6) obj).M0();
                if ((M0 == -1 ? 0 : M0) > 0 && M0 > gw1Var.b4.h - 5) {
                    if (gw1Var.g4 != 7) {
                        gw1Var.getMediaDataController().R0();
                        break;
                    } else if (!gw1Var.Y6 && !gw1Var.U6[0]) {
                        gw1Var.Y6 = true;
                        gw1Var.z6.add(Integer.valueOf(gw1Var.n6));
                        i3 = ((e) gw1Var).currentAccount;
                        nl5 a = nl5.a(i3);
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
                ((vg9) obj).b(recyclerView, i, i2);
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
                wq6 wq6Var = (wq6) obj2;
                if (wq6Var.c0 && !wq6Var.X) {
                    if (wq6Var.Y - ((ys) obj).M0() < 10) {
                        wq6Var.j0(true);
                        break;
                    }
                }
                break;
            case 5:
                ((vg9) obj).b(recyclerView, i, i2);
                ((z67) obj2).D.b(recyclerView, i, i2);
                break;
            case 6:
                ((vg9) obj).b(recyclerView, i, i2);
                ii8 ii8Var = (ii8) obj2;
                if (recyclerView == ii8Var.n[0].d) {
                    aVar2 = ((e) ii8Var).actionBar;
                    float translationY2 = aVar2.getTranslationY();
                    float f3 = translationY2 - i2;
                    if (f3 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f3 <= 0.0f) {
                        f = f3;
                    }
                    if (f != translationY2) {
                        ii8Var.o0(f);
                        break;
                    }
                }
                break;
            case 7:
                e eVar = (e) obj;
                hs8 hs8Var = (hs8) obj2;
                yjc yjcVar2 = hs8Var.c;
                if (!(TextUtils.isEmpty(hs8Var.x) ? hs8Var.e : hs8Var.n).isEmpty()) {
                    if (yjcVar2.canScrollVertically(1)) {
                        for (int i8 = 0; i8 < yjcVar2.getChildCount(); i8++) {
                            if (!(yjcVar2.getChildAt(i8) instanceof ro4)) {
                            }
                        }
                    }
                    hs8Var.a(false);
                }
                if (yjcVar2.J1 && !hs8Var.R && eVar.getParentActivity() != null) {
                    bm.w1(eVar.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 8:
                g39 g39Var = (g39) obj2;
                za zaVar = g39Var.f;
                if (g39Var.isAttachedToWindow()) {
                    if (zaVar.canScrollVertically(1)) {
                        while (i5 < zaVar.getChildCount()) {
                            if (!(zaVar.getChildAt(i5) instanceof ro4)) {
                                i5++;
                            }
                        }
                    }
                    g39Var.e.a();
                }
                ((mpa) obj).s();
                break;
            case 9:
                g89 g89Var = (g89) obj;
                float translationY3 = g89Var.getTranslationY();
                float f4 = ((w89) obj2).e0;
                if (translationY3 != f4) {
                    g89Var.setTranslationY(f4);
                    g89Var.invalidate();
                    break;
                }
                break;
            case 10:
                te9 te9Var = (te9) obj2;
                se9 se9Var = (se9) obj;
                if (!se9Var.h && !se9Var.i) {
                    if ((te9Var.c.h3.E.size() - 1) - te9Var.c.g3.L0() < 5) {
                        se9Var.a();
                        break;
                    }
                }
                break;
            default:
                kr9 kr9Var = (kr9) obj2;
                ((ir9) obj).y(i2);
                kr9Var.w3.F();
                zo9 zo9Var = kr9Var.U3;
                if (zo9Var != null && (H = kr9Var.H(zo9Var)) != null) {
                    if (H.getBottom() <= 0 || H.getTop() >= kr9Var.getHeight()) {
                        kr9Var.U3 = null;
                        zo9Var.clearFocus();
                        bm.w1(kr9Var);
                        break;
                    }
                }
                break;
        }
    }
}
