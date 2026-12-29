// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class r82 extends xg9 {
    public final ArrayList r;
    public final int s;
    public final Context w;
    public final /* synthetic */ u82 x;

    public r82(u82 u82Var, Context context) {
        this.x = u82Var;
        ArrayList arrayList = new ArrayList();
        this.r = arrayList;
        int i = t9f.w0;
        this.s = i;
        this.w = context;
        arrayList.addAll(jb9.f(i).e());
    }

    @Override // kg9
    public final String F(int i) {
        return null;
    }

    @Override // kg9
    public final void G(ch9 ch9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // xg9
    public final int M(int i) {
        if (i == 0 || i == 2) {
            return 1;
        }
        return this.r.size();
    }

    @Override // xg9
    public final Object O(int i, int i2) {
        if (i != 0 && i2 >= 0) {
            ArrayList arrayList = this.r;
            if (i2 < arrayList.size()) {
                return arrayList.get(i2);
            }
        }
        return null;
    }

    @Override // xg9
    public final View T(int i, View view) {
        return null;
    }

    @Override // xg9
    public final boolean V(int i, int i2, ci9 ci9Var) {
        return (i == 0 || i == 2 || i2 >= this.r.size()) ? false : true;
    }

    @Override // xg9
    public final void W(int i, int i2, ci9 ci9Var) {
        if (ci9Var.f == 0) {
            eb9 eb9Var = (eb9) ci9Var.a;
            Object O = O(i, i2);
            boolean z = true;
            if (i == 1 && i2 == M(i) - 1) {
                z = false;
            }
            if (O instanceof ib9) {
                ib9 ib9Var = (ib9) O;
                eb9Var.a(ib9Var, null, z);
                eb9Var.d.a(this.x.Q.contains(Integer.valueOf(ib9Var.a)), false);
            }
        }
    }

    @Override // xg9, gh9
    public final void f() {
        ArrayList arrayList = this.r;
        arrayList.clear();
        arrayList.addAll(jb9.f(this.s).e());
        X(false);
        this.x.e0();
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View eb9Var;
        Context context = this.w;
        if (i == 0) {
            eb9Var = new eb9(this.x.c, context, false);
        } else if (i != 1) {
            eb9Var = new View(context);
            eb9Var.setTag(-33024);
        } else {
            eb9Var = new View(context);
            eb9Var.setLayoutParams(new oh9(-1, nm.M(56.0f)));
            eb9Var.setTag(-33024);
        }
        return new mg9(eb9Var);
    }
}
