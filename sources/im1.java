// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class im1 extends lp9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ im1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // lp9
    public final void a(RecyclerView recyclerView, int i) {
        a aVar;
        a aVar2;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 3:
                pm3 pm3Var = (pm3) obj2;
                om3[] om3VarArr = pm3Var.f;
                ((lp9) obj).a(recyclerView, i);
                if (i != 1) {
                    aVar = ((e) pm3Var).actionBar;
                    int i2 = (int) (-aVar.getTranslationY());
                    int currentActionBarHeight = a.getCurrentActionBarHeight();
                    if (i2 != 0 && i2 != currentActionBarHeight) {
                        if (i2 >= currentActionBarHeight / 2) {
                            int i3 = currentActionBarHeight - i2;
                            om3VarArr[0].d.C0(0, i3, null);
                            bea beaVar = om3VarArr[0].e;
                            if (beaVar != null) {
                                beaVar.C0(0, i3, null);
                                break;
                            }
                        } else {
                            int i4 = -i2;
                            om3VarArr[0].d.C0(0, i4, null);
                            bea beaVar2 = om3VarArr[0].e;
                            if (beaVar2 != null) {
                                beaVar2.C0(0, i4, null);
                                break;
                            }
                        }
                    }
                }
                break;
            case 5:
                ((lp9) obj).a(recyclerView, i);
                ((ee7) obj2).D.getClass();
                break;
            case 6:
                oq8 oq8Var = (oq8) obj2;
                ((lp9) obj).a(recyclerView, i);
                if (i != 1) {
                    aVar2 = ((e) oq8Var).actionBar;
                    int i5 = (int) (-aVar2.getTranslationY());
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight();
                    if (i5 != 0 && i5 != currentActionBarHeight2) {
                        int i6 = currentActionBarHeight2 / 2;
                        nq8[] nq8VarArr = oq8Var.n;
                        if (i5 >= i6) {
                            nq8VarArr[0].d.C0(0, currentActionBarHeight2 - i5, null);
                            break;
                        } else {
                            nq8VarArr[0].d.C0(0, -i5, null);
                            break;
                        }
                    }
                }
                break;
            case 11:
                if (i == 0) {
                    ((b0a) obj2).y3.U();
                    break;
                }
                break;
        }
    }

    @Override // lp9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        int i4;
        a aVar;
        a aVar2;
        View I;
        byte b = this.a;
        float f = 0.0f;
        int i5 = 0;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                yuc yucVar = ((jm1) obj2).a;
                if (yucVar.canScrollVertically(1)) {
                    while (i5 < yucVar.getChildCount()) {
                        if (!(yucVar.getChildAt(i5) instanceof pt4)) {
                            i5++;
                        }
                    }
                    break;
                }
                ((cf) obj).run();
                break;
            case 1:
                yx1 yx1Var = (yx1) obj2;
                if (recyclerView.getScrollState() == 1) {
                    cn.x1(yx1Var.q1);
                }
                int M0 = ((di6) obj).M0();
                if ((M0 == -1 ? 0 : M0) > 0 && M0 > yx1Var.f4.h - 5) {
                    if (yx1Var.k4 != 7) {
                        yx1Var.getMediaDataController().S0();
                        break;
                    } else if (!yx1Var.c7 && !yx1Var.Y6[0]) {
                        yx1Var.c7 = true;
                        yx1Var.D6.add(Integer.valueOf(yx1Var.r6));
                        i3 = ((e) yx1Var).currentAccount;
                        or5 a = or5.a(i3);
                        String str = yx1Var.N3;
                        i4 = ((e) yx1Var).classGuid;
                        int i6 = yx1Var.h4;
                        int i7 = yx1Var.r6;
                        yx1Var.r6 = i7 + 1;
                        a.e(i4, i6, i7, str);
                        break;
                    }
                }
                break;
            case 2:
                if (((bz2) obj2).a0.M1) {
                    cn.x1((FrameLayout) obj);
                    break;
                }
                break;
            case 3:
                ((lp9) obj).b(recyclerView, i, i2);
                pm3 pm3Var = (pm3) obj2;
                om3 om3Var = pm3Var.f[0];
                if (recyclerView == om3Var.d || recyclerView == om3Var.e) {
                    aVar = ((e) pm3Var).actionBar;
                    float translationY = aVar.getTranslationY();
                    float f2 = translationY - i2;
                    if (f2 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f2 <= 0.0f) {
                        f = f2;
                    }
                    if (f != translationY) {
                        pm3Var.x0(f);
                        break;
                    }
                }
                break;
            case 4:
                qx6 qx6Var = (qx6) obj2;
                if (qx6Var.f0 && !qx6Var.a0) {
                    if (qx6Var.b0 - ((au) obj).M0() < 10) {
                        qx6Var.p0(true);
                        break;
                    }
                }
                break;
            case 5:
                ((lp9) obj).b(recyclerView, i, i2);
                ((ee7) obj2).D.b(recyclerView, i, i2);
                break;
            case 6:
                ((lp9) obj).b(recyclerView, i, i2);
                oq8 oq8Var = (oq8) obj2;
                if (recyclerView == oq8Var.n[0].d) {
                    aVar2 = ((e) oq8Var).actionBar;
                    float translationY2 = aVar2.getTranslationY();
                    float f3 = translationY2 - i2;
                    if (f3 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f3 <= 0.0f) {
                        f = f3;
                    }
                    if (f != translationY2) {
                        oq8Var.u0(f);
                        break;
                    }
                }
                break;
            case 7:
                e eVar = (e) obj;
                n09 n09Var = (n09) obj2;
                yuc yucVar2 = n09Var.c;
                if (!(TextUtils.isEmpty(n09Var.x) ? n09Var.e : n09Var.n).isEmpty()) {
                    if (yucVar2.canScrollVertically(1)) {
                        for (int i8 = 0; i8 < yucVar2.getChildCount(); i8++) {
                            if (!(yucVar2.getChildAt(i8) instanceof pt4)) {
                            }
                        }
                    }
                    n09Var.a(false);
                }
                if (yucVar2.M1 && !n09Var.U && eVar.getParentActivity() != null) {
                    cn.x1(eVar.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 8:
                ob9 ob9Var = (ob9) obj2;
                za zaVar = ob9Var.f;
                if (ob9Var.isAttachedToWindow()) {
                    if (zaVar.canScrollVertically(1)) {
                        while (i5 < zaVar.getChildCount()) {
                            if (!(zaVar.getChildAt(i5) instanceof pt4)) {
                                i5++;
                            }
                        }
                    }
                    ob9Var.e.a();
                }
                ((dza) obj).s();
                break;
            case 9:
                wg9 wg9Var = (wg9) obj;
                float translationY3 = wg9Var.getTranslationY();
                float f4 = ((mh9) obj2).h0;
                if (translationY3 != f4) {
                    wg9Var.setTranslationY(f4);
                    wg9Var.invalidate();
                    break;
                }
                break;
            case 10:
                kn9 kn9Var = (kn9) obj2;
                jn9 jn9Var = (jn9) obj;
                if (!jn9Var.h && !jn9Var.i) {
                    if ((kn9Var.c.j3.H.size() - 1) - kn9Var.c.i3.L0() < 5) {
                        jn9Var.a();
                        break;
                    }
                }
                break;
            default:
                b0a b0aVar = (b0a) obj2;
                ((zz9) obj).H(i2);
                b0aVar.y3.F();
                px9 px9Var = b0aVar.W3;
                if (px9Var != null && (I = b0aVar.I(px9Var)) != null) {
                    if (I.getBottom() <= 0 || I.getTop() >= b0aVar.getHeight()) {
                        b0aVar.W3 = null;
                        px9Var.clearFocus();
                        cn.x1(b0aVar);
                        break;
                    }
                }
                break;
        }
    }
}
