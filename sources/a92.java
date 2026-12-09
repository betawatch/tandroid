// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class a92 extends gf9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public String e;
    public final /* synthetic */ c92 f;

    public a92(c92 c92Var, Context context) {
        this.f = c92Var;
        this.c = context;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return ig9Var.f == 0;
    }

    @Override // mf9
    public final int b() {
        return this.d.size() + 2;
    }

    @Override // mf9
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        return i == b() - 1 ? 2 : 0;
    }

    @Override // mf9
    public final void f() {
        super.f();
        this.f.d0();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    @Override // mf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ig9 ig9Var, int i) {
        Object obj;
        if (ig9Var.f != 0) {
            return;
        }
        d99 d99Var = (d99) ig9Var.a;
        boolean z = i != b() + (-2);
        int i2 = i - 1;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                obj = arrayList.get(i2);
                if (obj instanceof h99) {
                    return;
                }
                h99 h99Var = (h99) obj;
                d99Var.a(h99Var, this.e, z);
                d99Var.d.a(this.f.N.contains(Integer.valueOf(h99Var.a)), false);
                return;
            }
        }
        obj = null;
        if (obj instanceof h99) {
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        View d99Var;
        Context context = this.c;
        if (i == 0) {
            d99Var = new d99(this.f.c, context, false);
        } else if (i != 1) {
            d99Var = new View(context);
            d99Var.setTag(-33024);
        } else {
            d99Var = new View(context);
            d99Var.setLayoutParams(new uf9(-1, bm.M(56.0f)));
            d99Var.setTag(-33024);
        }
        return new re9(d99Var);
    }
}
