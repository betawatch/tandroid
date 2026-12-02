// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class r82 extends lc9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public String e;
    public final /* synthetic */ t82 f;

    public r82(t82 t82Var, Context context) {
        this.f = t82Var;
        this.c = context;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return pd9Var.f == 0;
    }

    @Override // sc9
    public final int b() {
        return this.d.size() + 2;
    }

    @Override // sc9
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        return i == b() - 1 ? 2 : 0;
    }

    @Override // sc9
    public final void f() {
        super.f();
        this.f.d0();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    @Override // sc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pd9 pd9Var, int i) {
        Object obj;
        if (pd9Var.f != 0) {
            return;
        }
        g69 g69Var = (g69) pd9Var.a;
        boolean z = i != b() + (-2);
        int i2 = i - 1;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                obj = arrayList.get(i2);
                if (obj instanceof k69) {
                    return;
                }
                k69 k69Var = (k69) obj;
                g69Var.a(k69Var, this.e, z);
                g69Var.d.a(this.f.N.contains(Integer.valueOf(k69Var.a)), false);
                return;
            }
        }
        obj = null;
        if (obj instanceof k69) {
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View g69Var;
        Context context = this.c;
        if (i == 0) {
            g69Var = new g69(this.f.c, context, false);
        } else if (i != 1) {
            g69Var = new View(context);
            g69Var.setTag(-33024);
        } else {
            g69Var = new View(context);
            g69Var.setLayoutParams(new bd9(-1, ol.M(56.0f)));
            g69Var.setTag(-33024);
        }
        return new wb9(g69Var);
    }
}
