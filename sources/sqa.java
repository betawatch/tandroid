// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class sqa extends te9 {
    public final Context r;
    public final /* synthetic */ era s;

    public sqa(era eraVar, Context context) {
        this.s = eraVar;
        this.r = context;
    }

    @Override // ge9
    public final String F(int i) {
        return null;
    }

    @Override // ge9
    public final void G(ye9 ye9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // te9
    public final int M(int i) {
        tqa[] tqaVarArr = this.s.w1;
        if ((tqaVarArr[3].c.size() == 0 && !tqaVarArr[3].g) || i >= tqaVarArr[3].c.size()) {
            return 1;
        }
        tqa tqaVar = tqaVarArr[3];
        return ((ArrayList) tqaVar.d.get(tqaVar.c.get(i))).size() + (i == 0 ? 0 : 1);
    }

    @Override // te9
    public final Object O(int i, int i2) {
        return null;
    }

    @Override // te9
    public final int P(int i, int i2) {
        tqa[] tqaVarArr = this.s.w1;
        if (tqaVarArr[3].c.size() == 0 && !tqaVarArr[3].g) {
            return 5;
        }
        if (i < tqaVarArr[3].c.size()) {
            return (i == 0 || i2 != 0) ? 4 : 3;
        }
        return 6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
    
        if (r5[1] != false) goto L13;
     */
    @Override // te9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int R() {
        tqa[] tqaVarArr = this.s.w1;
        int i = 1;
        if (tqaVarArr[3].c.size() == 0 && !tqaVarArr[3].g) {
            return 1;
        }
        int size = tqaVarArr[3].c.size();
        if (!tqaVarArr[3].c.isEmpty()) {
            boolean[] zArr = tqaVarArr[3].i;
            if (zArr[0]) {
            }
            return size + i;
        }
        i = 0;
        return size + i;
    }

    @Override // te9
    public final View T(int i, View view) {
        era eraVar = this.s;
        tqa[] tqaVarArr = eraVar.w1;
        if (view == null) {
            view = new ab5(28, eraVar.I1, this.r);
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < tqaVarArr[3].c.size()) {
            view.setAlpha(1.0f);
            ((ab5) view).setText(jh6.e0(((ca7) ((ArrayList) tqaVarArr[3].d.get((String) tqaVarArr[3].c.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // te9
    public final boolean V(int i, int i2, zf9 zf9Var) {
        tqa[] tqaVarArr = this.s.w1;
        if (tqaVarArr[3].c.size() != 0 || tqaVarArr[3].g) {
            return i == 0 || i2 != 0;
        }
        return false;
    }

    @Override // te9
    public final void W(int i, int i2, zf9 zf9Var) {
        era eraVar = this.s;
        tqa[] tqaVarArr = eraVar.w1;
        int i3 = zf9Var.f;
        View view = zf9Var.a;
        if (i3 == 6 || i3 == 5) {
            return;
        }
        ArrayList arrayList = (ArrayList) tqaVarArr[3].d.get((String) tqaVarArr[3].c.get(i));
        int i4 = zf9Var.f;
        if (i4 == 3) {
            ca7 ca7Var = (ca7) arrayList.get(0);
            if (view instanceof ab5) {
                ((ab5) view).setText(jh6.e0(ca7Var.k.date, false));
                return;
            }
            return;
        }
        if (i4 == 4) {
            if (i != 0) {
                i2--;
            }
            if (!(view instanceof zma) || i2 < 0 || i2 >= arrayList.size()) {
                return;
            }
            zma zmaVar = (zma) view;
            ca7 ca7Var2 = (ca7) arrayList.get(i2);
            zmaVar.E = i2 != arrayList.size() - 1 || (i == tqaVarArr[3].c.size() - 1 && tqaVarArr[3].g);
            zmaVar.e();
            zmaVar.c0 = ca7Var2;
            zmaVar.requestLayout();
            if (eraVar.F1) {
                zmaVar.f(eraVar.c1[(ca7.B0(ca7Var2.k) > eraVar.m1 ? 1 : (ca7.B0(ca7Var2.k) == eraVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(ca7Var2.f1()) >= 0, !eraVar.e1);
            } else {
                zmaVar.f(false, !eraVar.e1);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        ab5 ab5Var;
        era eraVar = this.s;
        ewb ewbVar = eraVar.I1;
        Context context = this.r;
        if (i == 3) {
            ab5Var = new ab5(28, ewbVar, context);
        } else if (i == 4) {
            zma zmaVar = new zma(0, ewbVar, context);
            zmaVar.setDelegate(eraVar.Y1);
            ab5Var = zmaVar;
        } else {
            if (i == 5) {
                vi H = era.H(3, eraVar.m1, ewbVar, context);
                H.setLayoutParams(new lf9(-1, -1));
                return new ie9(H);
            }
            ao4 ao4Var = new ao4(context, ewbVar);
            ao4Var.setIsSingleCell(true);
            ao4Var.x = false;
            ao4Var.setViewType(5);
            ab5Var = ao4Var;
        }
        return xz6.h(ab5Var, ab5Var, -1, -2);
    }
}
