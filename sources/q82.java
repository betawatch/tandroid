// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class q82 extends ff9 {
    public final ArrayList r;
    public final int s;
    public final Context w;
    public final /* synthetic */ t82 x;

    public q82(t82 t82Var, Context context) {
        this.x = t82Var;
        ArrayList arrayList = new ArrayList();
        this.r = arrayList;
        int i = b6f.w0;
        this.s = i;
        this.w = context;
        arrayList.addAll(q99.f(i).e());
    }

    @Override // se9
    public final String F(int i) {
        return null;
    }

    @Override // se9
    public final void G(kf9 kf9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // ff9
    public final int M(int i) {
        if (i == 0 || i == 2) {
            return 1;
        }
        return this.r.size();
    }

    @Override // ff9
    public final Object O(int i, int i2) {
        if (i != 0 && i2 >= 0) {
            ArrayList arrayList = this.r;
            if (i2 < arrayList.size()) {
                return arrayList.get(i2);
            }
        }
        return null;
    }

    @Override // ff9
    public final View T(int i, View view) {
        return null;
    }

    @Override // ff9
    public final boolean V(int i, int i2, kg9 kg9Var) {
        return (i == 0 || i == 2 || i2 >= this.r.size()) ? false : true;
    }

    @Override // ff9
    public final void W(int i, int i2, kg9 kg9Var) {
        if (kg9Var.f == 0) {
            l99 l99Var = (l99) kg9Var.a;
            Object O = O(i, i2);
            boolean z = true;
            if (i == 1 && i2 == M(i) - 1) {
                z = false;
            }
            if (O instanceof p99) {
                p99 p99Var = (p99) O;
                l99Var.a(p99Var, null, z);
                l99Var.d.a(this.x.Q.contains(Integer.valueOf(p99Var.a)), false);
            }
        }
    }

    @Override // ff9, of9
    public final void f() {
        ArrayList arrayList = this.r;
        arrayList.clear();
        arrayList.addAll(q99.f(this.s).e());
        X(false);
        this.x.e0();
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View l99Var;
        Context context = this.w;
        if (i == 0) {
            l99Var = new l99(this.x.c, context, false);
        } else if (i != 1) {
            l99Var = new View(context);
            l99Var.setTag(-33024);
        } else {
            l99Var = new View(context);
            l99Var.setLayoutParams(new wf9(-1, nm.M(56.0f)));
            l99Var.setTag(-33024);
        }
        return new ue9(l99Var);
    }
}
