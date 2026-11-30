// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class j72 extends k99 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public String e;
    public final /* synthetic */ l72 f;

    public j72(l72 l72Var, Context context) {
        this.f = l72Var;
        this.c = context;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return na9Var.f == 0;
    }

    @Override // r99
    public final int b() {
        return this.d.size() + 2;
    }

    @Override // r99
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        return i == b() - 1 ? 2 : 0;
    }

    @Override // r99
    public final void f() {
        super.f();
        this.f.P();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    @Override // r99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(na9 na9Var, int i) {
        Object obj;
        if (na9Var.f != 0) {
            return;
        }
        e39 e39Var = (e39) na9Var.a;
        boolean z = i != b() + (-2);
        int i2 = i - 1;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                obj = arrayList.get(i2);
                if (obj instanceof i39) {
                    return;
                }
                i39 i39Var = (i39) obj;
                e39Var.a(i39Var, this.e, z);
                e39Var.d.a(this.f.x.contains(Integer.valueOf(i39Var.a)), false);
                return;
            }
        }
        obj = null;
        if (obj instanceof i39) {
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View e39Var;
        Context context = this.c;
        if (i == 0) {
            e39Var = new e39(this.f.a, context, false);
        } else if (i != 1) {
            e39Var = new View(context);
            e39Var.setTag(-33024);
        } else {
            e39Var = new View(context);
            e39Var.setLayoutParams(new z99(-1, gl.M(56.0f)));
            e39Var.setTag(-33024);
        }
        return new v89(e39Var);
    }
}
