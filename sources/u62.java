// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class u62 extends v79 {
    public final ArrayList r;
    public final int s;
    public final Context w;
    public final /* synthetic */ x62 x;

    public u62(x62 x62Var, Context context) {
        this.x = x62Var;
        ArrayList arrayList = new ArrayList();
        this.r = arrayList;
        int i = yhf.w0;
        this.s = i;
        this.w = context;
        arrayList.addAll(p29.f(i).e());
    }

    @Override // i79
    public final String F(int i) {
        return null;
    }

    @Override // i79
    public final void G(a89 a89Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // v79
    public final int M(int i) {
        if (i == 0 || i == 2) {
            return 1;
        }
        return this.r.size();
    }

    @Override // v79
    public final Object O(int i, int i2) {
        if (i != 0 && i2 >= 0) {
            ArrayList arrayList = this.r;
            if (i2 < arrayList.size()) {
                return arrayList.get(i2);
            }
        }
        return null;
    }

    @Override // v79
    public final View T(int i, View view) {
        return null;
    }

    @Override // v79
    public final boolean V(int i, int i2, z89 z89Var) {
        return (i == 0 || i == 2 || i2 >= this.r.size()) ? false : true;
    }

    @Override // v79
    public final void W(int i, int i2, z89 z89Var) {
        if (z89Var.f == 0) {
            k29 k29Var = (k29) z89Var.a;
            Object O = O(i, i2);
            boolean z = true;
            if (i == 1 && i2 == M(i) - 1) {
                z = false;
            }
            if (O instanceof o29) {
                o29 o29Var = (o29) O;
                k29Var.a(o29Var, null, z);
                k29Var.d.a(this.x.Q.contains(Integer.valueOf(o29Var.a)), false);
            }
        }
    }

    @Override // v79, d89
    public final void f() {
        ArrayList arrayList = this.r;
        arrayList.clear();
        arrayList.addAll(p29.f(this.s).e());
        X(false);
        this.x.d0();
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        View k29Var;
        Context context = this.w;
        if (i == 0) {
            k29Var = new k29(this.x.c, context, false);
        } else if (i != 1) {
            k29Var = new View(context);
            k29Var.setTag(-33024);
        } else {
            k29Var = new View(context);
            k29Var.setLayoutParams(new l89(-1, pm.M(56.0f)));
            k29Var.setTag(-33024);
        }
        return new k79(k29Var);
    }
}
