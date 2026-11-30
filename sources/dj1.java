// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class dj1 extends kb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ dj1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // kb9
    public final void a(RecyclerView recyclerView, int i) {
        a aVar;
        a aVar2;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 3:
                ng3 ng3Var = (ng3) obj2;
                mg3[] mg3VarArr = ng3Var.f;
                ((kb9) obj).a(recyclerView, i);
                if (i != 1) {
                    aVar = ((e) ng3Var).actionBar;
                    int i2 = (int) (-aVar.getTranslationY());
                    int currentActionBarHeight = a.getCurrentActionBarHeight();
                    if (i2 != 0 && i2 != currentActionBarHeight) {
                        if (i2 >= currentActionBarHeight / 2) {
                            int i3 = currentActionBarHeight - i2;
                            mg3VarArr[0].d.z0(0, i3, null);
                            yz9 yz9Var = mg3VarArr[0].e;
                            if (yz9Var != null) {
                                yz9Var.z0(0, i3, null);
                                break;
                            }
                        } else {
                            int i4 = -i2;
                            mg3VarArr[0].d.z0(0, i4, null);
                            yz9 yz9Var2 = mg3VarArr[0].e;
                            if (yz9Var2 != null) {
                                yz9Var2.z0(0, i4, null);
                                break;
                            }
                        }
                    }
                }
                break;
            case 5:
                ((kb9) obj).a(recyclerView, i);
                ((z27) obj2).D.getClass();
                break;
            case 6:
                yc8 yc8Var = (yc8) obj2;
                ((kb9) obj).a(recyclerView, i);
                if (i != 1) {
                    aVar2 = ((e) yc8Var).actionBar;
                    int i5 = (int) (-aVar2.getTranslationY());
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight();
                    if (i5 != 0 && i5 != currentActionBarHeight2) {
                        int i6 = currentActionBarHeight2 / 2;
                        xc8[] xc8VarArr = yc8Var.n;
                        if (i5 >= i6) {
                            ((ra9) xc8VarArr[0].f).z0(0, currentActionBarHeight2 - i5, null);
                            break;
                        } else {
                            ((ra9) xc8VarArr[0].f).z0(0, -i5, null);
                            break;
                        }
                    }
                }
                break;
            case 11:
                if (i == 0) {
                    ((em9) obj2).v3.U();
                    break;
                }
                break;
        }
    }

    @Override // kb9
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
                odc odcVar = ((ej1) obj2).a;
                if (odcVar.canScrollVertically(1)) {
                    while (i5 < odcVar.getChildCount()) {
                        if (!(odcVar.getChildAt(i5) instanceof ul4)) {
                            i5++;
                        }
                    }
                    break;
                }
                ((zd) obj).run();
                break;
            case 1:
                cv1 cv1Var = (cv1) obj2;
                if (recyclerView.getScrollState() == 1) {
                    hl.u1(cv1Var.m1);
                }
                int M0 = ((e76) obj).M0();
                if ((M0 == -1 ? 0 : M0) > 0 && M0 > cv1Var.b4.h - 5) {
                    if (cv1Var.g4 != 7) {
                        cv1Var.getMediaDataController().R0();
                        break;
                    } else if (!cv1Var.Y6 && !cv1Var.U6[0]) {
                        cv1Var.Y6 = true;
                        cv1Var.z6.add(Integer.valueOf(cv1Var.n6));
                        i3 = ((e) cv1Var).currentAccount;
                        fh5 a = fh5.a(i3);
                        String str = cv1Var.J3;
                        i4 = ((e) cv1Var).classGuid;
                        int i6 = cv1Var.d4;
                        int i7 = cv1Var.n6;
                        cv1Var.n6 = i7 + 1;
                        a.e(i4, i6, i7, str);
                        break;
                    }
                }
                break;
            case 2:
                if (((mu2) obj2).X.J1) {
                    hl.u1((FrameLayout) obj);
                    break;
                }
                break;
            case 3:
                ((kb9) obj).b(recyclerView, i, i2);
                ng3 ng3Var = (ng3) obj2;
                mg3 mg3Var = ng3Var.f[0];
                if (recyclerView == mg3Var.d || recyclerView == mg3Var.e) {
                    aVar = ((e) ng3Var).actionBar;
                    float translationY = aVar.getTranslationY();
                    float f2 = translationY - i2;
                    if (f2 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f2 <= 0.0f) {
                        f = f2;
                    }
                    if (f != translationY) {
                        ng3Var.o0(f);
                        break;
                    }
                }
                break;
            case 4:
                lm6 lm6Var = (lm6) obj2;
                if (lm6Var.c0 && !lm6Var.X) {
                    if (lm6Var.Y - ((zr) obj).M0() < 10) {
                        lm6Var.h0(true);
                        break;
                    }
                }
                break;
            case 5:
                ((kb9) obj).b(recyclerView, i, i2);
                ((z27) obj2).D.b(recyclerView, i, i2);
                break;
            case 6:
                ((kb9) obj).b(recyclerView, i, i2);
                yc8 yc8Var = (yc8) obj2;
                if (recyclerView == ((ra9) yc8Var.n[0].f)) {
                    aVar2 = ((e) yc8Var).actionBar;
                    float translationY2 = aVar2.getTranslationY();
                    float f3 = translationY2 - i2;
                    if (f3 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f3 <= 0.0f) {
                        f = f3;
                    }
                    if (f != translationY2) {
                        yc8Var.m0(f);
                        break;
                    }
                }
                break;
            case 7:
                e eVar = (e) obj;
                xm8 xm8Var = (xm8) obj2;
                odc odcVar2 = xm8Var.c;
                if (!(TextUtils.isEmpty(xm8Var.x) ? xm8Var.e : xm8Var.n).isEmpty()) {
                    if (odcVar2.canScrollVertically(1)) {
                        for (int i8 = 0; i8 < odcVar2.getChildCount(); i8++) {
                            if (!(odcVar2.getChildAt(i8) instanceof ul4)) {
                            }
                        }
                    }
                    xm8Var.a(false);
                }
                if (odcVar2.J1 && !xm8Var.R && eVar.getParentActivity() != null) {
                    hl.u1(eVar.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 8:
                px8 px8Var = (px8) obj2;
                wa waVar = px8Var.f;
                if (px8Var.isAttachedToWindow()) {
                    if (waVar.canScrollVertically(1)) {
                        while (i5 < waVar.getChildCount()) {
                            if (!(waVar.getChildAt(i5) instanceof ul4)) {
                                i5++;
                            }
                        }
                    }
                    px8Var.e.a();
                }
                ((wja) obj).p();
                break;
            case 9:
                q29 q29Var = (q29) obj;
                float translationY3 = q29Var.getTranslationY();
                float f4 = ((h39) obj2).e0;
                if (translationY3 != f4) {
                    q29Var.setTranslationY(f4);
                    q29Var.invalidate();
                    break;
                }
                break;
            case 10:
                f99 f99Var = (f99) obj2;
                e99 e99Var = (e99) obj;
                if (!e99Var.h && !e99Var.i) {
                    if ((f99Var.c.g3.E.size() - 1) - f99Var.c.f3.L0() < 5) {
                        e99Var.a();
                        break;
                    }
                }
                break;
            default:
                em9 em9Var = (em9) obj2;
                ((cm9) obj).D(i2);
                em9Var.v3.F();
                tj9 tj9Var = em9Var.T3;
                if (tj9Var != null && (G = em9Var.G(tj9Var)) != null) {
                    if (G.getBottom() <= 0 || G.getTop() >= em9Var.getHeight()) {
                        em9Var.T3 = null;
                        tj9Var.clearFocus();
                        hl.u1(em9Var);
                        break;
                    }
                }
                break;
        }
    }
}
