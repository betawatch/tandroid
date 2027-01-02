// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class tj1 extends p89 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tj1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // p89
    public final void a(RecyclerView recyclerView, int i) {
        a aVar;
        a aVar2;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 3:
                rg3 rg3Var = (rg3) obj2;
                qg3[] qg3VarArr = rg3Var.f;
                ((p89) obj).a(recyclerView, i);
                if (i != 1) {
                    aVar = ((e) rg3Var).actionBar;
                    int i2 = (int) (-aVar.getTranslationY());
                    int currentActionBarHeight = a.getCurrentActionBarHeight();
                    if (i2 != 0 && i2 != currentActionBarHeight) {
                        if (i2 >= currentActionBarHeight / 2) {
                            int i3 = currentActionBarHeight - i2;
                            qg3VarArr[0].d.C0(0, i3, null);
                            b78 b78Var = qg3VarArr[0].e;
                            if (b78Var != null) {
                                b78Var.C0(0, i3, null);
                                break;
                            }
                        } else {
                            int i4 = -i2;
                            qg3VarArr[0].d.C0(0, i4, null);
                            b78 b78Var2 = qg3VarArr[0].e;
                            if (b78Var2 != null) {
                                b78Var2.C0(0, i4, null);
                                break;
                            }
                        }
                    }
                }
                break;
            case 6:
                ((p89) obj).a(recyclerView, i);
                ((a27) obj2).D.getClass();
                break;
            case 7:
                ec8 ec8Var = (ec8) obj2;
                ((p89) obj).a(recyclerView, i);
                if (i != 1) {
                    aVar2 = ((e) ec8Var).actionBar;
                    int i5 = (int) (-aVar2.getTranslationY());
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight();
                    if (i5 != 0 && i5 != currentActionBarHeight2) {
                        int i6 = currentActionBarHeight2 / 2;
                        dc8[] dc8VarArr = ec8Var.n;
                        if (i5 >= i6) {
                            dc8VarArr[0].d.C0(0, currentActionBarHeight2 - i5, null);
                            break;
                        } else {
                            dc8VarArr[0].d.C0(0, -i5, null);
                            break;
                        }
                    }
                }
                break;
            case 13:
                if (i == 0) {
                    ((ni9) obj2).y3.U();
                    break;
                }
                break;
        }
    }

    @Override // p89
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3;
        int i4;
        a aVar;
        a aVar2;
        int loadCount;
        View I;
        byte b = this.a;
        float f = 0.0f;
        int i5 = 0;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ogf ogfVar = ((uj1) obj2).a;
                if (ogfVar.canScrollVertically(1)) {
                    while (i5 < ogfVar.getChildCount()) {
                        if (!(ogfVar.getChildAt(i5) instanceof fl4)) {
                            i5++;
                        }
                    }
                    break;
                }
                ((ze) obj).run();
                break;
            case 1:
                ku1 ku1Var = (ku1) obj2;
                if (recyclerView.getScrollState() == 1) {
                    pm.x1(ku1Var.q1);
                }
                int M0 = ((h66) obj).M0();
                if ((M0 == -1 ? 0 : M0) > 0 && M0 > ku1Var.f4.h - 5) {
                    if (ku1Var.k4 != 7) {
                        ku1Var.getMediaDataController().S0();
                        break;
                    } else if (!ku1Var.d7 && !ku1Var.Z6[0]) {
                        ku1Var.d7 = true;
                        ku1Var.E6.add(Integer.valueOf(ku1Var.s6));
                        i3 = ((e) ku1Var).currentAccount;
                        ug5 a = ug5.a(i3);
                        String str = ku1Var.N3;
                        i4 = ((e) ku1Var).classGuid;
                        int i6 = ku1Var.h4;
                        int i7 = ku1Var.s6;
                        ku1Var.s6 = i7 + 1;
                        a.e(i4, i6, i7, str);
                        break;
                    }
                }
                break;
            case 2:
                if (((pt2) obj2).a0.M1) {
                    pm.x1((FrameLayout) obj);
                    break;
                }
                break;
            case 3:
                ((p89) obj).b(recyclerView, i, i2);
                rg3 rg3Var = (rg3) obj2;
                qg3 qg3Var = rg3Var.f[0];
                if (recyclerView == qg3Var.d || recyclerView == qg3Var.e) {
                    aVar = ((e) rg3Var).actionBar;
                    float translationY = aVar.getTranslationY();
                    float f2 = translationY - i2;
                    if (f2 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f2 <= 0.0f) {
                        f = f2;
                    }
                    if (f != translationY) {
                        rg3Var.x0(f);
                        break;
                    }
                }
                break;
            case 4:
                ou5 ou5Var = (ou5) obj2;
                ou5Var.E0();
                if (ou5Var.K1 && !ou5Var.J1) {
                    if (ou5Var.L1 - ((h66) obj).M0() < 10) {
                        ou5Var.A0();
                        break;
                    }
                }
                break;
            case 5:
                ul6 ul6Var = (ul6) obj2;
                if (ul6Var.f0 && !ul6Var.a0) {
                    if (ul6Var.b0 - ((nt) obj).M0() < 10) {
                        ul6Var.p0(true);
                        break;
                    }
                }
                break;
            case 6:
                ((p89) obj).b(recyclerView, i, i2);
                ((a27) obj2).D.b(recyclerView, i, i2);
                break;
            case 7:
                ((p89) obj).b(recyclerView, i, i2);
                ec8 ec8Var = (ec8) obj2;
                if (recyclerView == ec8Var.n[0].d) {
                    aVar2 = ((e) ec8Var).actionBar;
                    float translationY2 = aVar2.getTranslationY();
                    float f3 = translationY2 - i2;
                    if (f3 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f3 <= 0.0f) {
                        f = f3;
                    }
                    if (f != translationY2) {
                        ec8Var.v0(f);
                        break;
                    }
                }
                break;
            case 8:
                e eVar = (e) obj;
                ul8 ul8Var = (ul8) obj2;
                ogf ogfVar2 = ul8Var.c;
                if (!(TextUtils.isEmpty(ul8Var.x) ? ul8Var.e : ul8Var.n).isEmpty()) {
                    if (ogfVar2.canScrollVertically(1)) {
                        for (int i8 = 0; i8 < ogfVar2.getChildCount(); i8++) {
                            if (!(ogfVar2.getChildAt(i8) instanceof fl4)) {
                            }
                        }
                    }
                    ul8Var.a(false);
                }
                if (ogfVar2.M1 && !ul8Var.U && eVar.getParentActivity() != null) {
                    pm.x1(eVar.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 9:
                uv8 uv8Var = (uv8) obj2;
                za zaVar = uv8Var.f;
                if (uv8Var.isAttachedToWindow()) {
                    if (zaVar.canScrollVertically(1)) {
                        while (i5 < zaVar.getChildCount()) {
                            if (!(zaVar.getChildAt(i5) instanceof fl4)) {
                                i5++;
                            }
                        }
                    }
                    uv8Var.e.a();
                }
                ((cfa) obj).s();
                break;
            case 10:
                s09 s09Var = (s09) obj;
                float translationY3 = s09Var.getTranslationY();
                float f4 = ((h19) obj2).h0;
                if (translationY3 != f4) {
                    s09Var.setTranslationY(f4);
                    s09Var.invalidate();
                    break;
                }
                break;
            case 11:
                w49 w49Var = (w49) obj2;
                if (w49Var.x && w49Var.y && !w49Var.w) {
                    int M02 = ((h66) obj).M0();
                    int b2 = w49Var.f.b() - 1;
                    loadCount = w49Var.getLoadCount();
                    if (M02 >= b2 - loadCount) {
                        w49Var.c();
                        break;
                    }
                }
                break;
            case 12:
                r69 r69Var = (r69) obj2;
                q69 q69Var = (q69) obj;
                if (!q69Var.h && !q69Var.i) {
                    if ((r69Var.c.j3.H.size() - 1) - r69Var.c.i3.L0() < 5) {
                        q69Var.a();
                        break;
                    }
                }
                break;
            default:
                ni9 ni9Var = (ni9) obj2;
                ((mi9) obj).z(i2);
                ni9Var.y3.F();
                kg9 kg9Var = ni9Var.W3;
                if (kg9Var != null && (I = ni9Var.I(kg9Var)) != null) {
                    if (I.getBottom() <= 0 || I.getTop() >= ni9Var.getHeight()) {
                        ni9Var.W3 = null;
                        kg9Var.clearFocus();
                        pm.x1(ni9Var);
                        break;
                    }
                }
                break;
        }
    }
}
