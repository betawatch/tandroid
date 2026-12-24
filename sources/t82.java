// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class t82 extends ai9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public String e;
    public final /* synthetic */ v82 f;

    public t82(v82 v82Var, Context context) {
        this.f = v82Var;
        this.c = context;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        return cj9Var.f == 0;
    }

    @Override // gi9
    public final int b() {
        return this.d.size() + 2;
    }

    @Override // gi9
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        return i == b() - 1 ? 2 : 0;
    }

    @Override // gi9
    public final void f() {
        super.f();
        this.f.d0();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    @Override // gi9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(cj9 cj9Var, int i) {
        Object obj;
        if (cj9Var.f != 0) {
            return;
        }
        wb9 wb9Var = (wb9) cj9Var.a;
        boolean z = i != b() + (-2);
        int i2 = i - 1;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                obj = arrayList.get(i2);
                if (obj instanceof ac9) {
                    return;
                }
                ac9 ac9Var = (ac9) obj;
                wb9Var.a(ac9Var, this.e, z);
                wb9Var.d.a(this.f.N.contains(Integer.valueOf(ac9Var.a)), false);
                return;
            }
        }
        obj = null;
        if (obj instanceof ac9) {
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View wb9Var;
        Context context = this.c;
        if (i == 0) {
            wb9Var = new wb9(this.f.c, context, false);
        } else if (i != 1) {
            wb9Var = new View(context);
            wb9Var.setTag(-33024);
        } else {
            wb9Var = new View(context);
            wb9Var.setLayoutParams(new oi9(-1, bm.M(56.0f)));
            wb9Var.setTag(-33024);
        }
        return new lh9(wb9Var);
    }
}
