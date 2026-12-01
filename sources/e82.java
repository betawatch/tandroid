// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class e82 extends sb9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public String e;
    public final /* synthetic */ g82 f;

    public e82(g82 g82Var, Context context) {
        this.f = g82Var;
        this.c = context;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return yc9Var.f == 0;
    }

    @Override // bc9
    public final int b() {
        return this.d.size() + 2;
    }

    @Override // bc9
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        return i == b() - 1 ? 2 : 0;
    }

    @Override // bc9
    public final void f() {
        super.f();
        this.f.d0();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    @Override // bc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(yc9 yc9Var, int i) {
        Object obj;
        if (yc9Var.f != 0) {
            return;
        }
        m59 m59Var = (m59) yc9Var.a;
        boolean z = i != b() + (-2);
        int i2 = i - 1;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                obj = arrayList.get(i2);
                if (obj instanceof q59) {
                    return;
                }
                q59 q59Var = (q59) obj;
                m59Var.a(q59Var, this.e, z);
                m59Var.d.a(this.f.N.contains(Integer.valueOf(q59Var.a)), false);
                return;
            }
        }
        obj = null;
        if (obj instanceof q59) {
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        View m59Var;
        Context context = this.c;
        if (i == 0) {
            m59Var = new m59(this.f.c, context, false);
        } else if (i != 1) {
            m59Var = new View(context);
            m59Var.setTag(-33024);
        } else {
            m59Var = new View(context);
            m59Var.setLayoutParams(new kc9(-1, gl.M(56.0f)));
            m59Var.setTag(-33024);
        }
        return new db9(m59Var);
    }
}
