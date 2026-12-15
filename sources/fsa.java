// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class fsa extends zf9 {
    public final Context r;
    public final /* synthetic */ rsa s;

    public fsa(rsa rsaVar, Context context) {
        this.s = rsaVar;
        this.r = context;
    }

    @Override // mf9
    public final String F(int i) {
        return null;
    }

    @Override // mf9
    public final void G(eg9 eg9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // zf9
    public final int M(int i) {
        gsa[] gsaVarArr = this.s.w1;
        if ((gsaVarArr[3].c.size() == 0 && !gsaVarArr[3].g) || i >= gsaVarArr[3].c.size()) {
            return 1;
        }
        gsa gsaVar = gsaVarArr[3];
        return ((ArrayList) gsaVar.d.get(gsaVar.c.get(i))).size() + (i == 0 ? 0 : 1);
    }

    @Override // zf9
    public final Object O(int i, int i2) {
        return null;
    }

    @Override // zf9
    public final int P(int i, int i2) {
        gsa[] gsaVarArr = this.s.w1;
        if (gsaVarArr[3].c.size() == 0 && !gsaVarArr[3].g) {
            return 5;
        }
        if (i < gsaVarArr[3].c.size()) {
            return (i == 0 || i2 != 0) ? 4 : 3;
        }
        return 6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
    
        if (r5[1] != false) goto L13;
     */
    @Override // zf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int R() {
        gsa[] gsaVarArr = this.s.w1;
        int i = 1;
        if (gsaVarArr[3].c.size() == 0 && !gsaVarArr[3].g) {
            return 1;
        }
        int size = gsaVarArr[3].c.size();
        if (!gsaVarArr[3].c.isEmpty()) {
            boolean[] zArr = gsaVarArr[3].i;
            if (zArr[0]) {
            }
            return size + i;
        }
        i = 0;
        return size + i;
    }

    @Override // zf9
    public final View T(int i, View view) {
        rsa rsaVar = this.s;
        gsa[] gsaVarArr = rsaVar.w1;
        if (view == null) {
            view = new vb5(28, rsaVar.I1, this.r);
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < gsaVarArr[3].c.size()) {
            view.setAlpha(1.0f);
            ((vb5) view).setText(ii6.e0(((bb7) ((ArrayList) gsaVarArr[3].d.get((String) gsaVarArr[3].c.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // zf9
    public final boolean V(int i, int i2, fh9 fh9Var) {
        gsa[] gsaVarArr = this.s.w1;
        if (gsaVarArr[3].c.size() != 0 || gsaVarArr[3].g) {
            return i == 0 || i2 != 0;
        }
        return false;
    }

    @Override // zf9
    public final void W(int i, int i2, fh9 fh9Var) {
        rsa rsaVar = this.s;
        gsa[] gsaVarArr = rsaVar.w1;
        int i3 = fh9Var.f;
        View view = fh9Var.a;
        if (i3 == 6 || i3 == 5) {
            return;
        }
        ArrayList arrayList = (ArrayList) gsaVarArr[3].d.get((String) gsaVarArr[3].c.get(i));
        int i4 = fh9Var.f;
        if (i4 == 3) {
            bb7 bb7Var = (bb7) arrayList.get(0);
            if (view instanceof vb5) {
                ((vb5) view).setText(ii6.e0(bb7Var.k.date, false));
                return;
            }
            return;
        }
        if (i4 == 4) {
            if (i != 0) {
                i2--;
            }
            if (!(view instanceof moa) || i2 < 0 || i2 >= arrayList.size()) {
                return;
            }
            moa moaVar = (moa) view;
            bb7 bb7Var2 = (bb7) arrayList.get(i2);
            moaVar.E = i2 != arrayList.size() - 1 || (i == gsaVarArr[3].c.size() - 1 && gsaVarArr[3].g);
            moaVar.e();
            moaVar.c0 = bb7Var2;
            moaVar.requestLayout();
            if (rsaVar.F1) {
                moaVar.f(rsaVar.c1[(bb7.B0(bb7Var2.k) > rsaVar.m1 ? 1 : (bb7.B0(bb7Var2.k) == rsaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(bb7Var2.f1()) >= 0, !rsaVar.e1);
            } else {
                moaVar.f(false, !rsaVar.e1);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        vb5 vb5Var;
        rsa rsaVar = this.s;
        ayb aybVar = rsaVar.I1;
        Context context = this.r;
        if (i == 3) {
            vb5Var = new vb5(28, aybVar, context);
        } else if (i == 4) {
            moa moaVar = new moa(0, aybVar, context);
            moaVar.setDelegate(rsaVar.Y1);
            vb5Var = moaVar;
        } else {
            if (i == 5) {
                wi H = rsa.H(3, rsaVar.m1, aybVar, context);
                H.setLayoutParams(new rg9(-1, -1));
                return new of9(H);
            }
            ro4 ro4Var = new ro4(context, aybVar);
            ro4Var.setIsSingleCell(true);
            ro4Var.x = false;
            ro4Var.setViewType(5);
            vb5Var = ro4Var;
        }
        return e37.h(vb5Var, vb5Var, -1, -2);
    }
}
