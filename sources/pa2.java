// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class pa2 extends kn9 {
    public final ArrayList r;
    public final int s;
    public final Context w;
    public final /* synthetic */ sa2 x;

    public pa2(sa2 sa2Var, Context context) {
        this.x = sa2Var;
        ArrayList arrayList = new ArrayList();
        this.r = arrayList;
        int i = aee.w0;
        this.s = i;
        this.w = context;
        arrayList.addAll(qh9.f(i).e());
    }

    @Override // xm9
    public final String F(int i) {
        return null;
    }

    @Override // xm9
    public final void G(pn9 pn9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // kn9
    public final int M(int i) {
        if (i == 0 || i == 2) {
            return 1;
        }
        return this.r.size();
    }

    @Override // kn9
    public final Object O(int i, int i2) {
        if (i != 0 && i2 >= 0) {
            ArrayList arrayList = this.r;
            if (i2 < arrayList.size()) {
                return arrayList.get(i2);
            }
        }
        return null;
    }

    @Override // kn9
    public final View T(int i, View view) {
        return null;
    }

    @Override // kn9
    public final boolean V(int i, int i2, qo9 qo9Var) {
        return (i == 0 || i == 2 || i2 >= this.r.size()) ? false : true;
    }

    @Override // kn9
    public final void W(int i, int i2, qo9 qo9Var) {
        if (qo9Var.f == 0) {
            lh9 lh9Var = (lh9) qo9Var.a;
            Object O = O(i, i2);
            boolean z = true;
            if (i == 1 && i2 == M(i) - 1) {
                z = false;
            }
            if (O instanceof ph9) {
                ph9 ph9Var = (ph9) O;
                lh9Var.a(ph9Var, null, z);
                lh9Var.d.a(this.x.Q.contains(Integer.valueOf(ph9Var.a)), false);
            }
        }
    }

    @Override // kn9, un9
    public final void f() {
        ArrayList arrayList = this.r;
        arrayList.clear();
        arrayList.addAll(qh9.f(this.s).e());
        X(false);
        this.x.d0();
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View lh9Var;
        Context context = this.w;
        if (i == 0) {
            lh9Var = new lh9(this.x.c, context, false);
        } else if (i != 1) {
            lh9Var = new View(context);
            lh9Var.setTag(-33024);
        } else {
            lh9Var = new View(context);
            lh9Var.setLayoutParams(new co9(-1, an.M(56.0f)));
            lh9Var.setTag(-33024);
        }
        return new zm9(lh9Var);
    }
}
