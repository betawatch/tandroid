// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class pj1 extends pc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pj1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // pc9
    public final void a(RecyclerView recyclerView, int i) {
        a aVar;
        a aVar2;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 3:
                gh3 gh3Var = (gh3) obj2;
                fh3[] fh3VarArr = gh3Var.f;
                ((pc9) obj).a(recyclerView, i);
                if (i != 1) {
                    aVar = ((e) gh3Var).actionBar;
                    int i2 = (int) (-aVar.getTranslationY());
                    int currentActionBarHeight = a.getCurrentActionBarHeight();
                    if (i2 != 0 && i2 != currentActionBarHeight) {
                        if (i2 >= currentActionBarHeight / 2) {
                            int i3 = currentActionBarHeight - i2;
                            fh3VarArr[0].d.A0(0, i3, null);
                            c1a c1aVar = fh3VarArr[0].e;
                            if (c1aVar != null) {
                                c1aVar.A0(0, i3, null);
                                break;
                            }
                        } else {
                            int i4 = -i2;
                            fh3VarArr[0].d.A0(0, i4, null);
                            c1a c1aVar2 = fh3VarArr[0].e;
                            if (c1aVar2 != null) {
                                c1aVar2.A0(0, i4, null);
                                break;
                            }
                        }
                    }
                }
                break;
            case 5:
                ((pc9) obj).a(recyclerView, i);
                ((x37) obj2).D.getClass();
                break;
            case 6:
                ce8 ce8Var = (ce8) obj2;
                ((pc9) obj).a(recyclerView, i);
                if (i != 1) {
                    aVar2 = ((e) ce8Var).actionBar;
                    int i5 = (int) (-aVar2.getTranslationY());
                    int currentActionBarHeight2 = a.getCurrentActionBarHeight();
                    if (i5 != 0 && i5 != currentActionBarHeight2) {
                        int i6 = currentActionBarHeight2 / 2;
                        be8[] be8VarArr = ce8Var.n;
                        if (i5 >= i6) {
                            be8VarArr[0].d.A0(0, currentActionBarHeight2 - i5, null);
                            break;
                        } else {
                            be8VarArr[0].d.A0(0, -i5, null);
                            break;
                        }
                    }
                }
                break;
            case 11:
                if (i == 0) {
                    ((in9) obj2).v3.U();
                    break;
                }
                break;
        }
    }

    @Override // pc9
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
                vec vecVar = ((qj1) obj2).a;
                if (vecVar.canScrollVertically(1)) {
                    while (i5 < vecVar.getChildCount()) {
                        if (!(vecVar.getChildAt(i5) instanceof rm4)) {
                            i5++;
                        }
                    }
                    break;
                }
                ((yd) obj).run();
                break;
            case 1:
                ov1 ov1Var = (ov1) obj2;
                if (recyclerView.getScrollState() == 1) {
                    gl.u1(ov1Var.m1);
                }
                int M0 = ((a86) obj).M0();
                if ((M0 == -1 ? 0 : M0) > 0 && M0 > ov1Var.b4.h - 5) {
                    if (ov1Var.g4 != 7) {
                        ov1Var.getMediaDataController().R0();
                        break;
                    } else if (!ov1Var.Y6 && !ov1Var.U6[0]) {
                        ov1Var.Y6 = true;
                        ov1Var.z6.add(Integer.valueOf(ov1Var.n6));
                        i3 = ((e) ov1Var).currentAccount;
                        ci5 a = ci5.a(i3);
                        String str = ov1Var.J3;
                        i4 = ((e) ov1Var).classGuid;
                        int i6 = ov1Var.d4;
                        int i7 = ov1Var.n6;
                        ov1Var.n6 = i7 + 1;
                        a.e(i4, i6, i7, str);
                        break;
                    }
                }
                break;
            case 2:
                if (((fv2) obj2).X.J1) {
                    gl.u1((FrameLayout) obj);
                    break;
                }
                break;
            case 3:
                ((pc9) obj).b(recyclerView, i, i2);
                gh3 gh3Var = (gh3) obj2;
                fh3 fh3Var = gh3Var.f[0];
                if (recyclerView == fh3Var.d || recyclerView == fh3Var.e) {
                    aVar = ((e) gh3Var).actionBar;
                    float translationY = aVar.getTranslationY();
                    float f2 = translationY - i2;
                    if (f2 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f2 <= 0.0f) {
                        f = f2;
                    }
                    if (f != translationY) {
                        gh3Var.p0(f);
                        break;
                    }
                }
                break;
            case 4:
                in6 in6Var = (in6) obj2;
                if (in6Var.c0 && !in6Var.X) {
                    if (in6Var.Y - ((yr) obj).M0() < 10) {
                        in6Var.i0(true);
                        break;
                    }
                }
                break;
            case 5:
                ((pc9) obj).b(recyclerView, i, i2);
                ((x37) obj2).D.b(recyclerView, i, i2);
                break;
            case 6:
                ((pc9) obj).b(recyclerView, i, i2);
                ce8 ce8Var = (ce8) obj2;
                if (recyclerView == ce8Var.n[0].d) {
                    aVar2 = ((e) ce8Var).actionBar;
                    float translationY2 = aVar2.getTranslationY();
                    float f3 = translationY2 - i2;
                    if (f3 < (-a.getCurrentActionBarHeight())) {
                        f = -a.getCurrentActionBarHeight();
                    } else if (f3 <= 0.0f) {
                        f = f3;
                    }
                    if (f != translationY2) {
                        ce8Var.n0(f);
                        break;
                    }
                }
                break;
            case 7:
                e eVar = (e) obj;
                do8 do8Var = (do8) obj2;
                vec vecVar2 = do8Var.c;
                if (!(TextUtils.isEmpty(do8Var.x) ? do8Var.e : do8Var.n).isEmpty()) {
                    if (vecVar2.canScrollVertically(1)) {
                        for (int i8 = 0; i8 < vecVar2.getChildCount(); i8++) {
                            if (!(vecVar2.getChildAt(i8) instanceof rm4)) {
                            }
                        }
                    }
                    do8Var.a(false);
                }
                if (vecVar2.J1 && !do8Var.R && eVar.getParentActivity() != null) {
                    gl.u1(eVar.getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 8:
                ty8 ty8Var = (ty8) obj2;
                va vaVar = ty8Var.f;
                if (ty8Var.isAttachedToWindow()) {
                    if (vaVar.canScrollVertically(1)) {
                        while (i5 < vaVar.getChildCount()) {
                            if (!(vaVar.getChildAt(i5) instanceof rm4)) {
                                i5++;
                            }
                        }
                    }
                    ty8Var.e.a();
                }
                ((cla) obj).p();
                break;
            case 9:
                u39 u39Var = (u39) obj;
                float translationY3 = u39Var.getTranslationY();
                float f4 = ((l49) obj2).e0;
                if (translationY3 != f4) {
                    u39Var.setTranslationY(f4);
                    u39Var.invalidate();
                    break;
                }
                break;
            case 10:
                ja9 ja9Var = (ja9) obj2;
                ia9 ia9Var = (ia9) obj;
                if (!ia9Var.h && !ia9Var.i) {
                    if ((ja9Var.c.g3.E.size() - 1) - ja9Var.c.f3.L0() < 5) {
                        ia9Var.a();
                        break;
                    }
                }
                break;
            default:
                in9 in9Var = (in9) obj2;
                ((gn9) obj).q(i2);
                in9Var.v3.F();
                xk9 xk9Var = in9Var.T3;
                if (xk9Var != null && (G = in9Var.G(xk9Var)) != null) {
                    if (G.getBottom() <= 0 || G.getTop() >= in9Var.getHeight()) {
                        in9Var.T3 = null;
                        xk9Var.clearFocus();
                        gl.u1(in9Var);
                        break;
                    }
                }
                break;
        }
    }
}
