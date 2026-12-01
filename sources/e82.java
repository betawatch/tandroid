// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class e82 extends tb9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public String e;
    public final /* synthetic */ g82 f;

    public e82(g82 g82Var, Context context) {
        this.f = g82Var;
        this.c = context;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return zc9Var.f == 0;
    }

    @Override // cc9
    public final int b() {
        return this.d.size() + 2;
    }

    @Override // cc9
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        return i == b() - 1 ? 2 : 0;
    }

    @Override // cc9
    public final void f() {
        super.f();
        this.f.d0();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    @Override // cc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zc9 zc9Var, int i) {
        Object obj;
        if (zc9Var.f != 0) {
            return;
        }
        o59 o59Var = (o59) zc9Var.a;
        boolean z = i != b() + (-2);
        int i2 = i - 1;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                obj = arrayList.get(i2);
                if (obj instanceof s59) {
                    return;
                }
                s59 s59Var = (s59) obj;
                o59Var.a(s59Var, this.e, z);
                o59Var.d.a(this.f.N.contains(Integer.valueOf(s59Var.a)), false);
                return;
            }
        }
        obj = null;
        if (obj instanceof s59) {
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View o59Var;
        Context context = this.c;
        if (i == 0) {
            o59Var = new o59(this.f.c, context, false);
        } else if (i != 1) {
            o59Var = new View(context);
            o59Var.setTag(-33024);
        } else {
            o59Var = new View(context);
            o59Var.setLayoutParams(new lc9(-1, gl.M(56.0f)));
            o59Var.setTag(-33024);
        }
        return new eb9(o59Var);
    }
}
