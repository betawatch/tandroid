// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qa2 extends on9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public String e;
    public final /* synthetic */ sa2 f;

    public qa2(sa2 sa2Var, Context context) {
        this.f = sa2Var;
        this.c = context;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return qo9Var.f == 0;
    }

    @Override // un9
    public final int b() {
        return this.d.size() + 2;
    }

    @Override // un9
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        return i == b() - 1 ? 2 : 0;
    }

    @Override // un9
    public final void f() {
        super.f();
        this.f.d0();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    @Override // un9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(qo9 qo9Var, int i) {
        Object obj;
        if (qo9Var.f != 0) {
            return;
        }
        lh9 lh9Var = (lh9) qo9Var.a;
        boolean z = i != b() + (-2);
        int i2 = i - 1;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                obj = arrayList.get(i2);
                if (obj instanceof ph9) {
                    return;
                }
                ph9 ph9Var = (ph9) obj;
                lh9Var.a(ph9Var, this.e, z);
                lh9Var.d.a(this.f.Q.contains(Integer.valueOf(ph9Var.a)), false);
                return;
            }
        }
        obj = null;
        if (obj instanceof ph9) {
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View lh9Var;
        Context context = this.c;
        if (i == 0) {
            lh9Var = new lh9(this.f.c, context, false);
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
