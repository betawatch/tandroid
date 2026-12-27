// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ra2 extends no9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public String e;
    public final /* synthetic */ ta2 f;

    public ra2(ta2 ta2Var, Context context) {
        this.f = ta2Var;
        this.c = context;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return pp9Var.f == 0;
    }

    @Override // to9
    public final int b() {
        return this.d.size() + 2;
    }

    @Override // to9
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        return i == b() - 1 ? 2 : 0;
    }

    @Override // to9
    public final void f() {
        super.f();
        this.f.d0();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    @Override // to9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pp9 pp9Var, int i) {
        Object obj;
        if (pp9Var.f != 0) {
            return;
        }
        ki9 ki9Var = (ki9) pp9Var.a;
        boolean z = i != b() + (-2);
        int i2 = i - 1;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                obj = arrayList.get(i2);
                if (obj instanceof oi9) {
                    return;
                }
                oi9 oi9Var = (oi9) obj;
                ki9Var.a(oi9Var, this.e, z);
                ki9Var.d.a(this.f.Q.contains(Integer.valueOf(oi9Var.a)), false);
                return;
            }
        }
        obj = null;
        if (obj instanceof oi9) {
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View ki9Var;
        Context context = this.c;
        if (i == 0) {
            ki9Var = new ki9(this.f.c, context, false);
        } else if (i != 1) {
            ki9Var = new View(context);
            ki9Var.setTag(-33024);
        } else {
            ki9Var = new View(context);
            ki9Var.setLayoutParams(new bp9(-1, an.M(56.0f)));
            ki9Var.setTag(-33024);
        }
        return new yn9(ki9Var);
    }
}
