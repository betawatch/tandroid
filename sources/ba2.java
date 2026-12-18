// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ba2 extends an9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public String e;
    public final /* synthetic */ da2 f;

    public ba2(da2 da2Var, Context context) {
        this.f = da2Var;
        this.c = context;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return co9Var.f == 0;
    }

    @Override // gn9
    public final int b() {
        return this.d.size() + 2;
    }

    @Override // gn9
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        return i == b() - 1 ? 2 : 0;
    }

    @Override // gn9
    public final void f() {
        super.f();
        this.f.d0();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    @Override // gn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(co9 co9Var, int i) {
        Object obj;
        if (co9Var.f != 0) {
            return;
        }
        wg9 wg9Var = (wg9) co9Var.a;
        boolean z = i != b() + (-2);
        int i2 = i - 1;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                obj = arrayList.get(i2);
                if (obj instanceof ah9) {
                    return;
                }
                ah9 ah9Var = (ah9) obj;
                wg9Var.a(ah9Var, this.e, z);
                wg9Var.d.a(this.f.Q.contains(Integer.valueOf(ah9Var.a)), false);
                return;
            }
        }
        obj = null;
        if (obj instanceof ah9) {
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View wg9Var;
        Context context = this.c;
        if (i == 0) {
            wg9Var = new wg9(this.f.c, context, false);
        } else if (i != 1) {
            wg9Var = new View(context);
            wg9Var.setTag(-33024);
        } else {
            wg9Var = new View(context);
            wg9Var.setLayoutParams(new on9(-1, cm.M(56.0f)));
            wg9Var.setTag(-33024);
        }
        return new lm9(wg9Var);
    }
}
