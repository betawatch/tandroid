// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class cm1 extends fp9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cm1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // fp9
    public final void a(RecyclerView recyclerView, int i) {
        a aVar;
        a aVar2;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 3:
                im3 im3Var = (im3) obj2;
                hm3[] hm3VarArr = im3Var.f;
                ((fp9) obj).a(recyclerView, i);
                if (i != 1) {
                    aVar = ((e) im3Var).actionBar;
                    int i2 = (int) (-aVar.getTranslationY());
                    int currentActionBarHeight = a.getCurrentActionBarHeight();
                    if (i2 != 0 && i2 != currentActionBarHeight) {
                        if (i2 >= currentActionBarHeight / 2) {
                            int i3 = currentActionBarHeight - i2;
                            hm3VarArr[0].d.C0(0, i3, null);
                            tda tdaVar = hm3VarArr[0].e;
                            if (tdaVar != null) {
                                tdaVar.C0(0, i3, null);
                                break;
                            }
                        } else {
                            int i4 = -i2;
                            hm3VarArr[0].d.C0(0, i4, null);
                            tda tdaVar2 = hm3VarArr[0].e;
                            if (tdaVar2 != null) {
                                tdaVar2.C0(0, i4, null);
                                break;
                            }
                        }
                    }
                }
                break;
            case 5:
                ((fp9) obj).a(recyclerView, i);
                ((wd7) obj2).D.getClass();
                break;
            case 6:
                jq8 jq8Var = (jq8) obj2;
                ((fp9) obj).a(recyclerView, i);
                if (i != 1) {
                    aVar2 = ((e) jq8Var).actionBar;
                    int i5 = (int) (-aVar2.getTranslationY());
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight();
                    if (i5 != 0 && i5 != currentActionBarHeight2) {
                        int i6 = currentActionBarHeight2 / 2;
                        iq8[] iq8VarArr = jq8Var.n;
                        if (i5 >= i6) {
                            iq8VarArr[0].d.C0(0, currentActionBarHeight2 - i5, null);
                            break;
                        } else {
                            iq8VarArr[0].d.C0(0, -i5, null);
                            break;
                        }
                    }
                }
                break;
            case 11:
                if (i == 0) {
                    ((uz9) obj2).y3.U();
                    break;
                }
                break;
        }
    }

    @Override // fp9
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
                cee ceeVar = ((dm1) obj2).a;
                if (ceeVar.canScrollVertically(1)) {
                    while (i5 < ceeVar.getChildCount()) {
                        if (!(ceeVar.getChildAt(i5) instanceof it4)) {
                            i5++;
                        }
                    }
                    break;
                }
                ((bf) obj).run();
                break;
            case 1:
                rx1 rx1Var = (rx1) obj2;
                if (recyclerView.getScrollState() == 1) {
                    an.x1(rx1Var.q1);
                }
                int M0 = ((xh6) obj).M0();
                if ((M0 == -1 ? 0 : M0) > 0 && M0 > rx1Var.f4.h - 5) {
                    if (rx1Var.k4 != 7) {
                        rx1Var.getMediaDataController().S0();
                        break;
                    } else if (!rx1Var.d7 && !rx1Var.Z6[0]) {
                        rx1Var.d7 = true;
                        rx1Var.E6.add(Integer.valueOf(rx1Var.s6));
                        i3 = ((e) rx1Var).currentAccount;
                        fr5 a = fr5.a(i3);
                        String str = rx1Var.N3;
                        i4 = ((e) rx1Var).classGuid;
                        int i6 = rx1Var.h4;
                        int i7 = rx1Var.s6;
                        rx1Var.s6 = i7 + 1;
                        a.e(i4, i6, i7, str);
                        break;
                    }
                }
                break;
            case 2:
                if (((ty2) obj2).a0.M1) {
                    an.x1((FrameLayout) obj);
                    break;
                }
                break;
            case 3:
                ((fp9) obj).b(recyclerView, i, i2);
                im3 im3Var = (im3) obj2;
                hm3 hm3Var = im3Var.f[0];
                if (recyclerView == hm3Var.d || recyclerView == hm3Var.e) {
                    aVar = ((e) im3Var).actionBar;
                    float translationY = aVar.getTranslationY();
                    float f2 = translationY - i2;
                    if (f2 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f2 <= 0.0f) {
                        f = f2;
                    }
                    if (f != translationY) {
                        im3Var.x0(f);
                        break;
                    }
                }
                break;
            case 4:
                jx6 jx6Var = (jx6) obj2;
                if (jx6Var.f0 && !jx6Var.a0) {
                    if (jx6Var.b0 - ((yt) obj).M0() < 10) {
                        jx6Var.q0(true);
                        break;
                    }
                }
                break;
            case 5:
                ((fp9) obj).b(recyclerView, i, i2);
                ((wd7) obj2).D.b(recyclerView, i, i2);
                break;
            case 6:
                ((fp9) obj).b(recyclerView, i, i2);
                jq8 jq8Var = (jq8) obj2;
                if (recyclerView == jq8Var.n[0].d) {
                    aVar2 = ((e) jq8Var).actionBar;
                    float translationY2 = aVar2.getTranslationY();
                    float f3 = translationY2 - i2;
                    if (f3 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f3 <= 0.0f) {
                        f = f3;
                    }
                    if (f != translationY2) {
                        jq8Var.v0(f);
                        break;
                    }
                }
                break;
            case 7:
                e eVar = (e) obj;
                k09 k09Var = (k09) obj2;
                cee ceeVar2 = k09Var.c;
                if (!(TextUtils.isEmpty(k09Var.x) ? k09Var.e : k09Var.n).isEmpty()) {
                    if (ceeVar2.canScrollVertically(1)) {
                        for (int i8 = 0; i8 < ceeVar2.getChildCount(); i8++) {
                            if (!(ceeVar2.getChildAt(i8) instanceof it4)) {
                            }
                        }
                    }
                    k09Var.a(false);
                }
                if (ceeVar2.M1 && !k09Var.U && eVar.getParentActivity() != null) {
                    an.x1(eVar.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 8:
                kb9 kb9Var = (kb9) obj2;
                za zaVar = kb9Var.f;
                if (kb9Var.isAttachedToWindow()) {
                    if (zaVar.canScrollVertically(1)) {
                        while (i5 < zaVar.getChildCount()) {
                            if (!(zaVar.getChildAt(i5) instanceof it4)) {
                                i5++;
                            }
                        }
                    }
                    kb9Var.e.a();
                }
                ((uya) obj).s();
                break;
            case 9:
                rg9 rg9Var = (rg9) obj;
                float translationY3 = rg9Var.getTranslationY();
                float f4 = ((hh9) obj2).h0;
                if (translationY3 != f4) {
                    rg9Var.setTranslationY(f4);
                    rg9Var.invalidate();
                    break;
                }
                break;
            case 10:
                en9 en9Var = (en9) obj2;
                dn9 dn9Var = (dn9) obj;
                if (!dn9Var.h && !dn9Var.i) {
                    if ((en9Var.c.j3.H.size() - 1) - en9Var.c.i3.L0() < 5) {
                        dn9Var.a();
                        break;
                    }
                }
                break;
            default:
                uz9 uz9Var = (uz9) obj2;
                ((sz9) obj).g0(i2);
                uz9Var.y3.F();
                ix9 ix9Var = uz9Var.W3;
                if (ix9Var != null && (I = uz9Var.I(ix9Var)) != null) {
                    if (I.getBottom() <= 0 || I.getTop() >= uz9Var.getHeight()) {
                        uz9Var.W3 = null;
                        ix9Var.clearFocus();
                        an.x1(uz9Var);
                        break;
                    }
                }
                break;
        }
    }
}
