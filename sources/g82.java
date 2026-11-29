// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class g82 extends t99 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public String e;
    public final /* synthetic */ i82 f;

    public g82(i82 i82Var, Context context) {
        this.f = i82Var;
        this.c = context;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return xa9Var.f == 0;
    }

    @Override // aa9
    public final int b() {
        return this.d.size() + 2;
    }

    @Override // aa9
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        return i == b() - 1 ? 2 : 0;
    }

    @Override // aa9
    public final void f() {
        super.f();
        this.f.P();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    @Override // aa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(xa9 xa9Var, int i) {
        Object obj;
        if (xa9Var.f != 0) {
            return;
        }
        l39 l39Var = (l39) xa9Var.a;
        boolean z = i != b() + (-2);
        int i2 = i - 1;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                obj = arrayList.get(i2);
                if (obj instanceof p39) {
                    return;
                }
                p39 p39Var = (p39) obj;
                l39Var.a(p39Var, this.e, z);
                l39Var.d.a(this.f.x.contains(Integer.valueOf(p39Var.a)), false);
                return;
            }
        }
        obj = null;
        if (obj instanceof p39) {
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View l39Var;
        Context context = this.c;
        if (i == 0) {
            l39Var = new l39(this.f.a, context, false);
        } else if (i != 1) {
            l39Var = new View(context);
            l39Var.setTag(-33024);
        } else {
            l39Var = new View(context);
            l39Var.setLayoutParams(new ja9(-1, hm.L(56.0f)));
            l39Var.setTag(-33024);
        }
        return new e99(l39Var);
    }
}
