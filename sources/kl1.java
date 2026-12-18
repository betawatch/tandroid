// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class kl1 extends sn9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kl1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // sn9
    public final void a(RecyclerView recyclerView, int i) {
        a aVar;
        a aVar2;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 3:
                ll3 ll3Var = (ll3) obj2;
                kl3[] kl3VarArr = ll3Var.f;
                ((sn9) obj).a(recyclerView, i);
                if (i != 1) {
                    aVar = ((e) ll3Var).actionBar;
                    int i2 = (int) (-aVar.getTranslationY());
                    int currentActionBarHeight = a.getCurrentActionBarHeight();
                    if (i2 != 0 && i2 != currentActionBarHeight) {
                        if (i2 >= currentActionBarHeight / 2) {
                            int i3 = currentActionBarHeight - i2;
                            kl3VarArr[0].d.C0(0, i3, null);
                            mca mcaVar = kl3VarArr[0].e;
                            if (mcaVar != null) {
                                mcaVar.C0(0, i3, null);
                                break;
                            }
                        } else {
                            int i4 = -i2;
                            kl3VarArr[0].d.C0(0, i4, null);
                            mca mcaVar2 = kl3VarArr[0].e;
                            if (mcaVar2 != null) {
                                mcaVar2.C0(0, i4, null);
                                break;
                            }
                        }
                    }
                }
                break;
            case 5:
                ((sn9) obj).a(recyclerView, i);
                ((rc7) obj2).D.getClass();
                break;
            case 6:
                ap8 ap8Var = (ap8) obj2;
                ((sn9) obj).a(recyclerView, i);
                if (i != 1) {
                    aVar2 = ((e) ap8Var).actionBar;
                    int i5 = (int) (-aVar2.getTranslationY());
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight();
                    if (i5 != 0 && i5 != currentActionBarHeight2) {
                        int i6 = currentActionBarHeight2 / 2;
                        zo8[] zo8VarArr = ap8Var.n;
                        if (i5 >= i6) {
                            zo8VarArr[0].d.C0(0, currentActionBarHeight2 - i5, null);
                            break;
                        } else {
                            zo8VarArr[0].d.C0(0, -i5, null);
                            break;
                        }
                    }
                }
                break;
            case 11:
                if (i == 0) {
                    ((ky9) obj2).z3.U();
                    break;
                }
                break;
        }
    }

    @Override // sn9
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
                qsc qscVar = ((ll1) obj2).a;
                if (qscVar.canScrollVertically(1)) {
                    while (i5 < qscVar.getChildCount()) {
                        if (!(qscVar.getChildAt(i5) instanceof js4)) {
                            i5++;
                        }
                    }
                    break;
                }
                ((ce) obj).run();
                break;
            case 1:
                zw1 zw1Var = (zw1) obj2;
                if (recyclerView.getScrollState() == 1) {
                    cm.w1(zw1Var.p1);
                }
                int M0 = ((ug6) obj).M0();
                if ((M0 == -1 ? 0 : M0) > 0 && M0 > zw1Var.e4.h - 5) {
                    if (zw1Var.j4 != 7) {
                        zw1Var.getMediaDataController().R0();
                        break;
                    } else if (!zw1Var.b7 && !zw1Var.X6[0]) {
                        zw1Var.b7 = true;
                        zw1Var.C6.add(Integer.valueOf(zw1Var.q6));
                        i3 = ((e) zw1Var).currentAccount;
                        hq5 a = hq5.a(i3);
                        String str = zw1Var.M3;
                        i4 = ((e) zw1Var).classGuid;
                        int i6 = zw1Var.g4;
                        int i7 = zw1Var.q6;
                        zw1Var.q6 = i7 + 1;
                        a.e(i4, i6, i7, str);
                        break;
                    }
                }
                break;
            case 2:
                if (((yx2) obj2).a0.M1) {
                    cm.w1((FrameLayout) obj);
                    break;
                }
                break;
            case 3:
                ((sn9) obj).b(recyclerView, i, i2);
                ll3 ll3Var = (ll3) obj2;
                kl3 kl3Var = ll3Var.f[0];
                if (recyclerView == kl3Var.d || recyclerView == kl3Var.e) {
                    aVar = ((e) ll3Var).actionBar;
                    float translationY = aVar.getTranslationY();
                    float f2 = translationY - i2;
                    if (f2 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f2 <= 0.0f) {
                        f = f2;
                    }
                    if (f != translationY) {
                        ll3Var.w0(f);
                        break;
                    }
                }
                break;
            case 4:
                fw6 fw6Var = (fw6) obj2;
                if (fw6Var.f0 && !fw6Var.a0) {
                    if (fw6Var.b0 - ((zs) obj).M0() < 10) {
                        fw6Var.p0(true);
                        break;
                    }
                }
                break;
            case 5:
                ((sn9) obj).b(recyclerView, i, i2);
                ((rc7) obj2).D.b(recyclerView, i, i2);
                break;
            case 6:
                ((sn9) obj).b(recyclerView, i, i2);
                ap8 ap8Var = (ap8) obj2;
                if (recyclerView == ap8Var.n[0].d) {
                    aVar2 = ((e) ap8Var).actionBar;
                    float translationY2 = aVar2.getTranslationY();
                    float f3 = translationY2 - i2;
                    if (f3 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f3 <= 0.0f) {
                        f = f3;
                    }
                    if (f != translationY2) {
                        ap8Var.u0(f);
                        break;
                    }
                }
                break;
            case 7:
                e eVar = (e) obj;
                az8 az8Var = (az8) obj2;
                qsc qscVar2 = az8Var.c;
                if (!(TextUtils.isEmpty(az8Var.x) ? az8Var.e : az8Var.n).isEmpty()) {
                    if (qscVar2.canScrollVertically(1)) {
                        for (int i8 = 0; i8 < qscVar2.getChildCount(); i8++) {
                            if (!(qscVar2.getChildAt(i8) instanceof js4)) {
                            }
                        }
                    }
                    az8Var.a(false);
                }
                if (qscVar2.M1 && !az8Var.U && eVar.getParentActivity() != null) {
                    cm.w1(eVar.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 8:
                aa9 aa9Var = (aa9) obj2;
                za zaVar = aa9Var.f;
                if (aa9Var.isAttachedToWindow()) {
                    if (zaVar.canScrollVertically(1)) {
                        while (i5 < zaVar.getChildCount()) {
                            if (!(zaVar.getChildAt(i5) instanceof js4)) {
                                i5++;
                            }
                        }
                    }
                    aa9Var.e.a();
                }
                ((mxa) obj).s();
                break;
            case 9:
                cf9 cf9Var = (cf9) obj;
                float translationY3 = cf9Var.getTranslationY();
                float f4 = ((tf9) obj2).h0;
                if (translationY3 != f4) {
                    cf9Var.setTranslationY(f4);
                    cf9Var.invalidate();
                    break;
                }
                break;
            case 10:
                ql9 ql9Var = (ql9) obj2;
                pl9 pl9Var = (pl9) obj;
                if (!pl9Var.h && !pl9Var.i) {
                    if ((ql9Var.c.k3.H.size() - 1) - ql9Var.c.j3.L0() < 5) {
                        pl9Var.a();
                        break;
                    }
                }
                break;
            default:
                ky9 ky9Var = (ky9) obj2;
                ((iy9) obj).E(i2);
                ky9Var.z3.F();
                yv9 yv9Var = ky9Var.X3;
                if (yv9Var != null && (I = ky9Var.I(yv9Var)) != null) {
                    if (I.getBottom() <= 0 || I.getTop() >= ky9Var.getHeight()) {
                        ky9Var.X3 = null;
                        yv9Var.clearFocus();
                        cm.w1(ky9Var);
                        break;
                    }
                }
                break;
        }
    }
}
