// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class r82 extends kc9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public String e;
    public final /* synthetic */ t82 f;

    public r82(t82 t82Var, Context context) {
        this.f = t82Var;
        this.c = context;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        return od9Var.f == 0;
    }

    @Override // rc9
    public final int b() {
        return this.d.size() + 2;
    }

    @Override // rc9
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        return i == b() - 1 ? 2 : 0;
    }

    @Override // rc9
    public final void f() {
        super.f();
        this.f.d0();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    @Override // rc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(od9 od9Var, int i) {
        Object obj;
        if (od9Var.f != 0) {
            return;
        }
        f69 f69Var = (f69) od9Var.a;
        boolean z = i != b() + (-2);
        int i2 = i - 1;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                obj = arrayList.get(i2);
                if (obj instanceof j69) {
                    return;
                }
                j69 j69Var = (j69) obj;
                f69Var.a(j69Var, this.e, z);
                f69Var.d.a(this.f.N.contains(Integer.valueOf(j69Var.a)), false);
                return;
            }
        }
        obj = null;
        if (obj instanceof j69) {
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        View f69Var;
        Context context = this.c;
        if (i == 0) {
            f69Var = new f69(this.f.c, context, false);
        } else if (i != 1) {
            f69Var = new View(context);
            f69Var.setTag(-33024);
        } else {
            f69Var = new View(context);
            f69Var.setLayoutParams(new ad9(-1, ol.M(56.0f)));
            f69Var.setTag(-33024);
        }
        return new vb9(f69Var);
    }
}
