// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class bi4 extends p99 {
    public final Context r;
    public final ai4 s = new ai4(this);
    public final /* synthetic */ fi4 w;

    public bi4(fi4 fi4Var, Context context) {
        this.w = fi4Var;
        this.r = context;
    }

    @Override // c99
    public final String F(int i) {
        return null;
    }

    @Override // c99
    public final void G(u99 u99Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // p99
    public final int M(int i) {
        fi4 fi4Var = this.w;
        ArrayList arrayList = fi4Var.n;
        if (i < arrayList.size()) {
            return ((ArrayList) fi4Var.r.get(arrayList.get(i))).size() + (i == 0 ? 0 : 1);
        }
        return 1;
    }

    @Override // p99
    public final Object O(int i, int i2) {
        return null;
    }

    @Override // p99
    public final int P(int i, int i2) {
        if (i < this.w.n.size()) {
            return (i == 0 || i2 != 0) ? 1 : 0;
        }
        return 2;
    }

    @Override // p99
    public final int R() {
        fi4 fi4Var = this.w;
        ArrayList arrayList = fi4Var.n;
        int i = 0;
        if (fi4Var.f.isEmpty() || (arrayList.isEmpty() && fi4Var.N)) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !fi4Var.O) {
            i = 1;
        }
        return size + i;
    }

    @Override // p99
    public final View T(int i, View view) {
        ArrayList arrayList = this.w.n;
        if (view == null) {
            view = new h75(this.r, null);
            view.setBackgroundColor(brb.w0(null, brb.e7, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            ((h75) view).setText(nd6.e0(((s67) ((ArrayList) r0.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // p99
    public final boolean V(int i, int i2, xa9 xa9Var) {
        return true;
    }

    @Override // p99
    public final void W(int i, int i2, xa9 xa9Var) {
        fi4 fi4Var = this.w;
        ArrayList arrayList = fi4Var.n;
        int i3 = xa9Var.f;
        View view = xa9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) fi4Var.r.get((String) arrayList.get(i));
            int i4 = xa9Var.f;
            boolean z = false;
            if (i4 == 0) {
                ((h75) view).setText(nd6.e0(((s67) arrayList2.get(0)).k.date, false));
                return;
            }
            if (i4 == 1) {
                if (i != 0) {
                    i2--;
                }
                wha whaVar = (wha) view;
                s67 s67Var = (s67) arrayList2.get(i2);
                boolean z2 = whaVar.getMessage() != null && whaVar.getMessage().e1() == s67Var.e1();
                if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && fi4Var.N)) {
                    z = true;
                }
                whaVar.E = z;
                whaVar.e();
                whaVar.c0 = s67Var;
                whaVar.requestLayout();
                whaVar.getViewTreeObserver().addOnPreDrawListener(new t42(this, whaVar, s67Var, z2, (byte) 4));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        h75 h75Var;
        Context context = this.r;
        if (i == 0) {
            h75Var = new h75(context, null);
        } else if (i != 1) {
            xl4 xl4Var = new xl4(context, null);
            xl4Var.setViewType(5);
            xl4Var.setIsSingleCell(true);
            h75Var = xl4Var;
        } else {
            wha whaVar = new wha(1, null, context);
            whaVar.setDelegate(this.s);
            h75Var = whaVar;
        }
        return ow6.h(h75Var, h75Var, -1, -2);
    }
}
