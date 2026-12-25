// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class gm1 extends lo9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gm1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // lo9
    public final void a(RecyclerView recyclerView, int i) {
        a aVar;
        a aVar2;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 3:
                nm3 nm3Var = (nm3) obj2;
                mm3[] mm3VarArr = nm3Var.f;
                ((lo9) obj).a(recyclerView, i);
                if (i != 1) {
                    aVar = ((e) nm3Var).actionBar;
                    int i2 = (int) (-aVar.getTranslationY());
                    int currentActionBarHeight = a.getCurrentActionBarHeight();
                    if (i2 != 0 && i2 != currentActionBarHeight) {
                        if (i2 >= currentActionBarHeight / 2) {
                            int i3 = currentActionBarHeight - i2;
                            mm3VarArr[0].d.C0(0, i3, null);
                            bda bdaVar = mm3VarArr[0].e;
                            if (bdaVar != null) {
                                bdaVar.C0(0, i3, null);
                                break;
                            }
                        } else {
                            int i4 = -i2;
                            mm3VarArr[0].d.C0(0, i4, null);
                            bda bdaVar2 = mm3VarArr[0].e;
                            if (bdaVar2 != null) {
                                bdaVar2.C0(0, i4, null);
                                break;
                            }
                        }
                    }
                }
                break;
            case 5:
                ((lo9) obj).a(recyclerView, i);
                ((pd7) obj2).D.getClass();
                break;
            case 6:
                op8 op8Var = (op8) obj2;
                ((lo9) obj).a(recyclerView, i);
                if (i != 1) {
                    aVar2 = ((e) op8Var).actionBar;
                    int i5 = (int) (-aVar2.getTranslationY());
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight();
                    if (i5 != 0 && i5 != currentActionBarHeight2) {
                        int i6 = currentActionBarHeight2 / 2;
                        np8[] np8VarArr = op8Var.n;
                        if (i5 >= i6) {
                            np8VarArr[0].d.C0(0, currentActionBarHeight2 - i5, null);
                            break;
                        } else {
                            np8VarArr[0].d.C0(0, -i5, null);
                            break;
                        }
                    }
                }
                break;
            case 11:
                if (i == 0) {
                    ((az9) obj2).y3.U();
                    break;
                }
                break;
        }
    }

    @Override // lo9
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
                ptc ptcVar = ((hm1) obj2).a;
                if (ptcVar.canScrollVertically(1)) {
                    while (i5 < ptcVar.getChildCount()) {
                        if (!(ptcVar.getChildAt(i5) instanceof nt4)) {
                            i5++;
                        }
                    }
                    break;
                }
                ((cf) obj).run();
                break;
            case 1:
                wx1 wx1Var = (wx1) obj2;
                if (recyclerView.getScrollState() == 1) {
                    cn.x1(wx1Var.q1);
                }
                int M0 = ((bi6) obj).M0();
                if ((M0 == -1 ? 0 : M0) > 0 && M0 > wx1Var.f4.h - 5) {
                    if (wx1Var.k4 != 7) {
                        wx1Var.getMediaDataController().S0();
                        break;
                    } else if (!wx1Var.c7 && !wx1Var.Y6[0]) {
                        wx1Var.c7 = true;
                        wx1Var.D6.add(Integer.valueOf(wx1Var.r6));
                        i3 = ((e) wx1Var).currentAccount;
                        kr5 a = kr5.a(i3);
                        String str = wx1Var.N3;
                        i4 = ((e) wx1Var).classGuid;
                        int i6 = wx1Var.h4;
                        int i7 = wx1Var.r6;
                        wx1Var.r6 = i7 + 1;
                        a.e(i4, i6, i7, str);
                        break;
                    }
                }
                break;
            case 2:
                if (((zy2) obj2).a0.M1) {
                    cn.x1((FrameLayout) obj);
                    break;
                }
                break;
            case 3:
                ((lo9) obj).b(recyclerView, i, i2);
                nm3 nm3Var = (nm3) obj2;
                mm3 mm3Var = nm3Var.f[0];
                if (recyclerView == mm3Var.d || recyclerView == mm3Var.e) {
                    aVar = ((e) nm3Var).actionBar;
                    float translationY = aVar.getTranslationY();
                    float f2 = translationY - i2;
                    if (f2 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f2 <= 0.0f) {
                        f = f2;
                    }
                    if (f != translationY) {
                        nm3Var.x0(f);
                        break;
                    }
                }
                break;
            case 4:
                nx6 nx6Var = (nx6) obj2;
                if (nx6Var.f0 && !nx6Var.a0) {
                    if (nx6Var.b0 - ((au) obj).M0() < 10) {
                        nx6Var.p0(true);
                        break;
                    }
                }
                break;
            case 5:
                ((lo9) obj).b(recyclerView, i, i2);
                ((pd7) obj2).D.b(recyclerView, i, i2);
                break;
            case 6:
                ((lo9) obj).b(recyclerView, i, i2);
                op8 op8Var = (op8) obj2;
                if (recyclerView == op8Var.n[0].d) {
                    aVar2 = ((e) op8Var).actionBar;
                    float translationY2 = aVar2.getTranslationY();
                    float f3 = translationY2 - i2;
                    if (f3 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f3 <= 0.0f) {
                        f = f3;
                    }
                    if (f != translationY2) {
                        op8Var.v0(f);
                        break;
                    }
                }
                break;
            case 7:
                e eVar = (e) obj;
                oz8 oz8Var = (oz8) obj2;
                ptc ptcVar2 = oz8Var.c;
                if (!(TextUtils.isEmpty(oz8Var.x) ? oz8Var.e : oz8Var.n).isEmpty()) {
                    if (ptcVar2.canScrollVertically(1)) {
                        for (int i8 = 0; i8 < ptcVar2.getChildCount(); i8++) {
                            if (!(ptcVar2.getChildAt(i8) instanceof nt4)) {
                            }
                        }
                    }
                    oz8Var.a(false);
                }
                if (ptcVar2.M1 && !oz8Var.U && eVar.getParentActivity() != null) {
                    cn.x1(eVar.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 8:
                pa9 pa9Var = (pa9) obj2;
                za zaVar = pa9Var.f;
                if (pa9Var.isAttachedToWindow()) {
                    if (zaVar.canScrollVertically(1)) {
                        while (i5 < zaVar.getChildCount()) {
                            if (!(zaVar.getChildAt(i5) instanceof nt4)) {
                                i5++;
                            }
                        }
                    }
                    pa9Var.e.a();
                }
                ((dya) obj).s();
                break;
            case 9:
                wf9 wf9Var = (wf9) obj;
                float translationY3 = wf9Var.getTranslationY();
                float f4 = ((ng9) obj2).h0;
                if (translationY3 != f4) {
                    wf9Var.setTranslationY(f4);
                    wf9Var.invalidate();
                    break;
                }
                break;
            case 10:
                km9 km9Var = (km9) obj2;
                jm9 jm9Var = (jm9) obj;
                if (!jm9Var.h && !jm9Var.i) {
                    if ((km9Var.c.j3.H.size() - 1) - km9Var.c.i3.L0() < 5) {
                        jm9Var.a();
                        break;
                    }
                }
                break;
            default:
                az9 az9Var = (az9) obj2;
                ((yy9) obj).H(i2);
                az9Var.y3.F();
                pw9 pw9Var = az9Var.W3;
                if (pw9Var != null && (I = az9Var.I(pw9Var)) != null) {
                    if (I.getBottom() <= 0 || I.getTop() >= az9Var.getHeight()) {
                        az9Var.W3 = null;
                        pw9Var.clearFocus();
                        cn.x1(az9Var);
                        break;
                    }
                }
                break;
        }
    }
}
