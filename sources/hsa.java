// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class hsa extends bg9 {
    public final Context r;
    public final /* synthetic */ tsa s;

    public hsa(tsa tsaVar, Context context) {
        this.s = tsaVar;
        this.r = context;
    }

    @Override // of9
    public final String F(int i) {
        return null;
    }

    @Override // of9
    public final void G(gg9 gg9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // bg9
    public final int M(int i) {
        isa[] isaVarArr = this.s.w1;
        if ((isaVarArr[3].c.size() == 0 && !isaVarArr[3].g) || i >= isaVarArr[3].c.size()) {
            return 1;
        }
        isa isaVar = isaVarArr[3];
        return ((ArrayList) isaVar.d.get(isaVar.c.get(i))).size() + (i == 0 ? 0 : 1);
    }

    @Override // bg9
    public final Object O(int i, int i2) {
        return null;
    }

    @Override // bg9
    public final int P(int i, int i2) {
        isa[] isaVarArr = this.s.w1;
        if (isaVarArr[3].c.size() == 0 && !isaVarArr[3].g) {
            return 5;
        }
        if (i < isaVarArr[3].c.size()) {
            return (i == 0 || i2 != 0) ? 4 : 3;
        }
        return 6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
    
        if (r5[1] != false) goto L13;
     */
    @Override // bg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int R() {
        isa[] isaVarArr = this.s.w1;
        int i = 1;
        if (isaVarArr[3].c.size() == 0 && !isaVarArr[3].g) {
            return 1;
        }
        int size = isaVarArr[3].c.size();
        if (!isaVarArr[3].c.isEmpty()) {
            boolean[] zArr = isaVarArr[3].i;
            if (zArr[0]) {
            }
            return size + i;
        }
        i = 0;
        return size + i;
    }

    @Override // bg9
    public final View T(int i, View view) {
        tsa tsaVar = this.s;
        isa[] isaVarArr = tsaVar.w1;
        if (view == null) {
            view = new yb5(28, tsaVar.I1, this.r);
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < isaVarArr[3].c.size()) {
            view.setAlpha(1.0f);
            ((yb5) view).setText(ki6.e0(((db7) ((ArrayList) isaVarArr[3].d.get((String) isaVarArr[3].c.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // bg9
    public final boolean V(int i, int i2, hh9 hh9Var) {
        isa[] isaVarArr = this.s.w1;
        if (isaVarArr[3].c.size() != 0 || isaVarArr[3].g) {
            return i == 0 || i2 != 0;
        }
        return false;
    }

    @Override // bg9
    public final void W(int i, int i2, hh9 hh9Var) {
        tsa tsaVar = this.s;
        isa[] isaVarArr = tsaVar.w1;
        int i3 = hh9Var.f;
        View view = hh9Var.a;
        if (i3 == 6 || i3 == 5) {
            return;
        }
        ArrayList arrayList = (ArrayList) isaVarArr[3].d.get((String) isaVarArr[3].c.get(i));
        int i4 = hh9Var.f;
        if (i4 == 3) {
            db7 db7Var = (db7) arrayList.get(0);
            if (view instanceof yb5) {
                ((yb5) view).setText(ki6.e0(db7Var.k.date, false));
                return;
            }
            return;
        }
        if (i4 == 4) {
            if (i != 0) {
                i2--;
            }
            if (!(view instanceof ooa) || i2 < 0 || i2 >= arrayList.size()) {
                return;
            }
            ooa ooaVar = (ooa) view;
            db7 db7Var2 = (db7) arrayList.get(i2);
            ooaVar.E = i2 != arrayList.size() - 1 || (i == isaVarArr[3].c.size() - 1 && isaVarArr[3].g);
            ooaVar.e();
            ooaVar.c0 = db7Var2;
            ooaVar.requestLayout();
            if (tsaVar.F1) {
                ooaVar.f(tsaVar.c1[(db7.B0(db7Var2.k) > tsaVar.m1 ? 1 : (db7.B0(db7Var2.k) == tsaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(db7Var2.f1()) >= 0, !tsaVar.e1);
            } else {
                ooaVar.f(false, !tsaVar.e1);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        yb5 yb5Var;
        tsa tsaVar = this.s;
        cyb cybVar = tsaVar.I1;
        Context context = this.r;
        if (i == 3) {
            yb5Var = new yb5(28, cybVar, context);
        } else if (i == 4) {
            ooa ooaVar = new ooa(0, cybVar, context);
            ooaVar.setDelegate(tsaVar.Y1);
            yb5Var = ooaVar;
        } else {
            if (i == 5) {
                wi H = tsa.H(3, tsaVar.m1, cybVar, context);
                H.setLayoutParams(new tg9(-1, -1));
                return new qf9(H);
            }
            ro4 ro4Var = new ro4(context, cybVar);
            ro4Var.setIsSingleCell(true);
            ro4Var.x = false;
            ro4Var.setViewType(5);
            yb5Var = ro4Var;
        }
        return g37.h(yb5Var, yb5Var, -1, -2);
    }
}
