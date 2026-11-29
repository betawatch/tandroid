// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class f82 extends p99 {
    public final ArrayList r;
    public final int s;
    public final Context w;
    public final /* synthetic */ i82 x;

    public f82(i82 i82Var, Context context) {
        this.x = i82Var;
        ArrayList arrayList = new ArrayList();
        this.r = arrayList;
        int i = aec.t0;
        this.s = i;
        this.w = context;
        arrayList.addAll(q39.f(i).e());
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
        if (i == 0 || i == 2) {
            return 1;
        }
        return this.r.size();
    }

    @Override // p99
    public final Object O(int i, int i2) {
        if (i != 0 && i2 >= 0) {
            ArrayList arrayList = this.r;
            if (i2 < arrayList.size()) {
                return arrayList.get(i2);
            }
        }
        return null;
    }

    @Override // p99
    public final View T(int i, View view) {
        return null;
    }

    @Override // p99
    public final boolean V(int i, int i2, xa9 xa9Var) {
        return (i == 0 || i == 2 || i2 >= this.r.size()) ? false : true;
    }

    @Override // p99
    public final void W(int i, int i2, xa9 xa9Var) {
        if (xa9Var.f == 0) {
            l39 l39Var = (l39) xa9Var.a;
            Object O = O(i, i2);
            boolean z = true;
            if (i == 1 && i2 == M(i) - 1) {
                z = false;
            }
            if (O instanceof p39) {
                p39 p39Var = (p39) O;
                l39Var.a(p39Var, null, z);
                l39Var.d.a(this.x.x.contains(Integer.valueOf(p39Var.a)), false);
            }
        }
    }

    @Override // p99, aa9
    public final void f() {
        ArrayList arrayList = this.r;
        arrayList.clear();
        arrayList.addAll(q39.f(this.s).e());
        X(false);
        this.x.P();
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View l39Var;
        Context context = this.w;
        if (i == 0) {
            l39Var = new l39(this.x.a, context, false);
        } else if (i != 1) {
            l39Var = new View(context);
            l39Var.setTag(-33024);
        } else {
            l39Var = new View(context);
            l39Var.setLayoutParams(new ja9(-1, hm.L(56.0f)));
            l39Var.setTag(-33024);
        }
        return new e99(l39Var);
    }
}
