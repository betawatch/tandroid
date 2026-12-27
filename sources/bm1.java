// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class bm1 extends go9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ bm1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // go9
    public final void a(RecyclerView recyclerView, int i) {
        a aVar;
        a aVar2;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 3:
                hm3 hm3Var = (hm3) obj2;
                gm3[] gm3VarArr = hm3Var.f;
                ((go9) obj).a(recyclerView, i);
                if (i != 1) {
                    aVar = ((e) hm3Var).actionBar;
                    int i2 = (int) (-aVar.getTranslationY());
                    int currentActionBarHeight = a.getCurrentActionBarHeight();
                    if (i2 != 0 && i2 != currentActionBarHeight) {
                        if (i2 >= currentActionBarHeight / 2) {
                            int i3 = currentActionBarHeight - i2;
                            gm3VarArr[0].d.C0(0, i3, null);
                            uca ucaVar = gm3VarArr[0].e;
                            if (ucaVar != null) {
                                ucaVar.C0(0, i3, null);
                                break;
                            }
                        } else {
                            int i4 = -i2;
                            gm3VarArr[0].d.C0(0, i4, null);
                            uca ucaVar2 = gm3VarArr[0].e;
                            if (ucaVar2 != null) {
                                ucaVar2.C0(0, i4, null);
                                break;
                            }
                        }
                    }
                }
                break;
            case 5:
                ((go9) obj).a(recyclerView, i);
                ((id7) obj2).D.getClass();
                break;
            case 6:
                jp8 jp8Var = (jp8) obj2;
                ((go9) obj).a(recyclerView, i);
                if (i != 1) {
                    aVar2 = ((e) jp8Var).actionBar;
                    int i5 = (int) (-aVar2.getTranslationY());
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight();
                    if (i5 != 0 && i5 != currentActionBarHeight2) {
                        int i6 = currentActionBarHeight2 / 2;
                        ip8[] ip8VarArr = jp8Var.n;
                        if (i5 >= i6) {
                            ip8VarArr[0].d.C0(0, currentActionBarHeight2 - i5, null);
                            break;
                        } else {
                            ip8VarArr[0].d.C0(0, -i5, null);
                            break;
                        }
                    }
                }
                break;
            case 11:
                if (i == 0) {
                    ((uy9) obj2).y3.U();
                    break;
                }
                break;
        }
    }

    @Override // go9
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
                qce qceVar = ((cm1) obj2).a;
                if (qceVar.canScrollVertically(1)) {
                    while (i5 < qceVar.getChildCount()) {
                        if (!(qceVar.getChildAt(i5) instanceof ht4)) {
                            i5++;
                        }
                    }
                    break;
                }
                ((bf) obj).run();
                break;
            case 1:
                qx1 qx1Var = (qx1) obj2;
                if (recyclerView.getScrollState() == 1) {
                    an.x1(qx1Var.q1);
                }
                int M0 = ((vh6) obj).M0();
                if ((M0 == -1 ? 0 : M0) > 0 && M0 > qx1Var.f4.h - 5) {
                    if (qx1Var.k4 != 7) {
                        qx1Var.getMediaDataController().S0();
                        break;
                    } else if (!qx1Var.d7 && !qx1Var.Z6[0]) {
                        qx1Var.d7 = true;
                        qx1Var.E6.add(Integer.valueOf(qx1Var.s6));
                        i3 = ((e) qx1Var).currentAccount;
                        dr5 a = dr5.a(i3);
                        String str = qx1Var.N3;
                        i4 = ((e) qx1Var).classGuid;
                        int i6 = qx1Var.h4;
                        int i7 = qx1Var.s6;
                        qx1Var.s6 = i7 + 1;
                        a.e(i4, i6, i7, str);
                        break;
                    }
                }
                break;
            case 2:
                if (((sy2) obj2).a0.M1) {
                    an.x1((FrameLayout) obj);
                    break;
                }
                break;
            case 3:
                ((go9) obj).b(recyclerView, i, i2);
                hm3 hm3Var = (hm3) obj2;
                gm3 gm3Var = hm3Var.f[0];
                if (recyclerView == gm3Var.d || recyclerView == gm3Var.e) {
                    aVar = ((e) hm3Var).actionBar;
                    float translationY = aVar.getTranslationY();
                    float f2 = translationY - i2;
                    if (f2 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f2 <= 0.0f) {
                        f = f2;
                    }
                    if (f != translationY) {
                        hm3Var.x0(f);
                        break;
                    }
                }
                break;
            case 4:
                hx6 hx6Var = (hx6) obj2;
                if (hx6Var.f0 && !hx6Var.a0) {
                    if (hx6Var.b0 - ((yt) obj).M0() < 10) {
                        hx6Var.q0(true);
                        break;
                    }
                }
                break;
            case 5:
                ((go9) obj).b(recyclerView, i, i2);
                ((id7) obj2).D.b(recyclerView, i, i2);
                break;
            case 6:
                ((go9) obj).b(recyclerView, i, i2);
                jp8 jp8Var = (jp8) obj2;
                if (recyclerView == jp8Var.n[0].d) {
                    aVar2 = ((e) jp8Var).actionBar;
                    float translationY2 = aVar2.getTranslationY();
                    float f3 = translationY2 - i2;
                    if (f3 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f3 <= 0.0f) {
                        f = f3;
                    }
                    if (f != translationY2) {
                        jp8Var.v0(f);
                        break;
                    }
                }
                break;
            case 7:
                e eVar = (e) obj;
                kz8 kz8Var = (kz8) obj2;
                qce qceVar2 = kz8Var.c;
                if (!(TextUtils.isEmpty(kz8Var.x) ? kz8Var.e : kz8Var.n).isEmpty()) {
                    if (qceVar2.canScrollVertically(1)) {
                        for (int i8 = 0; i8 < qceVar2.getChildCount(); i8++) {
                            if (!(qceVar2.getChildAt(i8) instanceof ht4)) {
                            }
                        }
                    }
                    kz8Var.a(false);
                }
                if (qceVar2.M1 && !kz8Var.U && eVar.getParentActivity() != null) {
                    an.x1(eVar.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 8:
                la9 la9Var = (la9) obj2;
                za zaVar = la9Var.f;
                if (la9Var.isAttachedToWindow()) {
                    if (zaVar.canScrollVertically(1)) {
                        while (i5 < zaVar.getChildCount()) {
                            if (!(zaVar.getChildAt(i5) instanceof ht4)) {
                                i5++;
                            }
                        }
                    }
                    la9Var.e.a();
                }
                ((vxa) obj).s();
                break;
            case 9:
                rf9 rf9Var = (rf9) obj;
                float translationY3 = rf9Var.getTranslationY();
                float f4 = ((ig9) obj2).h0;
                if (translationY3 != f4) {
                    rf9Var.setTranslationY(f4);
                    rf9Var.invalidate();
                    break;
                }
                break;
            case 10:
                fm9 fm9Var = (fm9) obj2;
                em9 em9Var = (em9) obj;
                if (!em9Var.h && !em9Var.i) {
                    if ((fm9Var.c.j3.H.size() - 1) - fm9Var.c.i3.L0() < 5) {
                        em9Var.a();
                        break;
                    }
                }
                break;
            default:
                uy9 uy9Var = (uy9) obj2;
                ((sy9) obj).h0(i2);
                uy9Var.y3.F();
                jw9 jw9Var = uy9Var.W3;
                if (jw9Var != null && (I = uy9Var.I(jw9Var)) != null) {
                    if (I.getBottom() <= 0 || I.getTop() >= uy9Var.getHeight()) {
                        uy9Var.W3 = null;
                        jw9Var.clearFocus();
                        an.x1(uy9Var);
                        break;
                    }
                }
                break;
        }
    }
}
