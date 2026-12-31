// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class k72 extends mb9 {
    public final ArrayList r;
    public final int s;
    public final Context w;
    public final /* synthetic */ n72 x;

    public k72(n72 n72Var, Context context) {
        this.x = n72Var;
        ArrayList arrayList = new ArrayList();
        this.r = arrayList;
        int i = zhf.w0;
        this.s = i;
        this.w = context;
        arrayList.addAll(c69.f(i).e());
    }

    @Override // za9
    public final String F(int i) {
        return null;
    }

    @Override // za9
    public final void G(rb9 rb9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // mb9
    public final int M(int i) {
        if (i == 0 || i == 2) {
            return 1;
        }
        return this.r.size();
    }

    @Override // mb9
    public final Object O(int i, int i2) {
        if (i != 0 && i2 >= 0) {
            ArrayList arrayList = this.r;
            if (i2 < arrayList.size()) {
                return arrayList.get(i2);
            }
        }
        return null;
    }

    @Override // mb9
    public final View T(int i, View view) {
        return null;
    }

    @Override // mb9
    public final boolean V(int i, int i2, rc9 rc9Var) {
        return (i == 0 || i == 2 || i2 >= this.r.size()) ? false : true;
    }

    @Override // mb9
    public final void W(int i, int i2, rc9 rc9Var) {
        if (rc9Var.f == 0) {
            x59 x59Var = (x59) rc9Var.a;
            Object O = O(i, i2);
            boolean z = true;
            if (i == 1 && i2 == M(i) - 1) {
                z = false;
            }
            if (O instanceof b69) {
                b69 b69Var = (b69) O;
                x59Var.a(b69Var, null, z);
                x59Var.d.a(this.x.Q.contains(Integer.valueOf(b69Var.a)), false);
            }
        }
    }

    @Override // mb9, vb9
    public final void f() {
        ArrayList arrayList = this.r;
        arrayList.clear();
        arrayList.addAll(c69.f(this.s).e());
        X(false);
        this.x.d0();
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        View x59Var;
        Context context = this.w;
        if (i == 0) {
            x59Var = new x59(this.x.c, context, false);
        } else if (i != 1) {
            x59Var = new View(context);
            x59Var.setTag(-33024);
        } else {
            x59Var = new View(context);
            x59Var.setLayoutParams(new dc9(-1, pm.M(56.0f)));
            x59Var.setTag(-33024);
        }
        return new bb9(x59Var);
    }
}
