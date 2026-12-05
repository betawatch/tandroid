// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ck1 extends ke9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ck1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // ke9
    public final void a(RecyclerView recyclerView, int i) {
        a aVar;
        a aVar2;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 3:
                zh3 zh3Var = (zh3) obj2;
                yh3[] yh3VarArr = zh3Var.f;
                ((ke9) obj).a(recyclerView, i);
                if (i != 1) {
                    aVar = ((e) zh3Var).actionBar;
                    int i2 = (int) (-aVar.getTranslationY());
                    int currentActionBarHeight = a.getCurrentActionBarHeight();
                    if (i2 != 0 && i2 != currentActionBarHeight) {
                        if (i2 >= currentActionBarHeight / 2) {
                            int i3 = currentActionBarHeight - i2;
                            yh3VarArr[0].d.A0(0, i3, null);
                            y2a y2aVar = yh3VarArr[0].e;
                            if (y2aVar != null) {
                                y2aVar.A0(0, i3, null);
                                break;
                            }
                        } else {
                            int i4 = -i2;
                            yh3VarArr[0].d.A0(0, i4, null);
                            y2a y2aVar2 = yh3VarArr[0].e;
                            if (y2aVar2 != null) {
                                y2aVar2.A0(0, i4, null);
                                break;
                            }
                        }
                    }
                }
                break;
            case 5:
                ((ke9) obj).a(recyclerView, i);
                ((c57) obj2).D.getClass();
                break;
            case 6:
                ag8 ag8Var = (ag8) obj2;
                ((ke9) obj).a(recyclerView, i);
                if (i != 1) {
                    aVar2 = ((e) ag8Var).actionBar;
                    int i5 = (int) (-aVar2.getTranslationY());
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight();
                    if (i5 != 0 && i5 != currentActionBarHeight2) {
                        int i6 = currentActionBarHeight2 / 2;
                        zf8[] zf8VarArr = ag8Var.n;
                        if (i5 >= i6) {
                            zf8VarArr[0].d.A0(0, currentActionBarHeight2 - i5, null);
                            break;
                        } else {
                            zf8VarArr[0].d.A0(0, -i5, null);
                            break;
                        }
                    }
                }
                break;
            case 11:
                if (i == 0) {
                    ((dp9) obj2).v3.U();
                    break;
                }
                break;
        }
    }

    @Override // ke9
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
                fhc fhcVar = ((dk1) obj2).a;
                if (fhcVar.canScrollVertically(1)) {
                    while (i5 < fhcVar.getChildCount()) {
                        if (!(fhcVar.getChildAt(i5) instanceof vn4)) {
                            i5++;
                        }
                    }
                    break;
                }
                ((he) obj).run();
                break;
            case 1:
                bw1 bw1Var = (bw1) obj2;
                if (recyclerView.getScrollState() == 1) {
                    pl.v1(bw1Var.m1);
                }
                int M0 = ((g96) obj).M0();
                if ((M0 == -1 ? 0 : M0) > 0 && M0 > bw1Var.b4.h - 5) {
                    if (bw1Var.g4 != 7) {
                        bw1Var.getMediaDataController().R0();
                        break;
                    } else if (!bw1Var.Y6 && !bw1Var.U6[0]) {
                        bw1Var.Y6 = true;
                        bw1Var.z6.add(Integer.valueOf(bw1Var.n6));
                        i3 = ((e) bw1Var).currentAccount;
                        gj5 a = gj5.a(i3);
                        String str = bw1Var.J3;
                        i4 = ((e) bw1Var).classGuid;
                        int i6 = bw1Var.d4;
                        int i7 = bw1Var.n6;
                        bw1Var.n6 = i7 + 1;
                        a.e(i4, i6, i7, str);
                        break;
                    }
                }
                break;
            case 2:
                if (((yv2) obj2).X.J1) {
                    pl.v1((FrameLayout) obj);
                    break;
                }
                break;
            case 3:
                ((ke9) obj).b(recyclerView, i, i2);
                zh3 zh3Var = (zh3) obj2;
                yh3 yh3Var = zh3Var.f[0];
                if (recyclerView == yh3Var.d || recyclerView == yh3Var.e) {
                    aVar = ((e) zh3Var).actionBar;
                    float translationY = aVar.getTranslationY();
                    float f2 = translationY - i2;
                    if (f2 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f2 <= 0.0f) {
                        f = f2;
                    }
                    if (f != translationY) {
                        zh3Var.p0(f);
                        break;
                    }
                }
                break;
            case 4:
                no6 no6Var = (no6) obj2;
                if (no6Var.c0 && !no6Var.X) {
                    if (no6Var.Y - ((ms) obj).M0() < 10) {
                        no6Var.i0(true);
                        break;
                    }
                }
                break;
            case 5:
                ((ke9) obj).b(recyclerView, i, i2);
                ((c57) obj2).D.b(recyclerView, i, i2);
                break;
            case 6:
                ((ke9) obj).b(recyclerView, i, i2);
                ag8 ag8Var = (ag8) obj2;
                if (recyclerView == ag8Var.n[0].d) {
                    aVar2 = ((e) ag8Var).actionBar;
                    float translationY2 = aVar2.getTranslationY();
                    float f3 = translationY2 - i2;
                    if (f3 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f3 <= 0.0f) {
                        f = f3;
                    }
                    if (f != translationY2) {
                        ag8Var.n0(f);
                        break;
                    }
                }
                break;
            case 7:
                e eVar = (e) obj;
                bq8 bq8Var = (bq8) obj2;
                fhc fhcVar2 = bq8Var.c;
                if (!(TextUtils.isEmpty(bq8Var.x) ? bq8Var.e : bq8Var.n).isEmpty()) {
                    if (fhcVar2.canScrollVertically(1)) {
                        for (int i8 = 0; i8 < fhcVar2.getChildCount(); i8++) {
                            if (!(fhcVar2.getChildAt(i8) instanceof vn4)) {
                            }
                        }
                    }
                    bq8Var.a(false);
                }
                if (fhcVar2.J1 && !bq8Var.R && eVar.getParentActivity() != null) {
                    pl.v1(eVar.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 8:
                s09 s09Var = (s09) obj2;
                wa waVar = s09Var.f;
                if (s09Var.isAttachedToWindow()) {
                    if (waVar.canScrollVertically(1)) {
                        while (i5 < waVar.getChildCount()) {
                            if (!(waVar.getChildAt(i5) instanceof vn4)) {
                                i5++;
                            }
                        }
                    }
                    s09Var.e.a();
                }
                ((ana) obj).r();
                break;
            case 9:
                v59 v59Var = (v59) obj;
                float translationY3 = v59Var.getTranslationY();
                float f4 = ((l69) obj2).e0;
                if (translationY3 != f4) {
                    v59Var.setTranslationY(f4);
                    v59Var.invalidate();
                    break;
                }
                break;
            case 10:
                ic9 ic9Var = (ic9) obj2;
                hc9 hc9Var = (hc9) obj;
                if (!hc9Var.h && !hc9Var.i) {
                    if ((ic9Var.c.g3.E.size() - 1) - ic9Var.c.f3.L0() < 5) {
                        hc9Var.a();
                        break;
                    }
                }
                break;
            default:
                dp9 dp9Var = (dp9) obj2;
                ((bp9) obj).t(i2);
                dp9Var.v3.F();
                tm9 tm9Var = dp9Var.T3;
                if (tm9Var != null && (G = dp9Var.G(tm9Var)) != null) {
                    if (G.getBottom() <= 0 || G.getTop() >= dp9Var.getHeight()) {
                        dp9Var.T3 = null;
                        tm9Var.clearFocus();
                        pl.v1(dp9Var);
                        break;
                    }
                }
                break;
        }
    }
}
