// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class k72 extends qa9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public String e;
    public final /* synthetic */ m72 f;

    public k72(m72 m72Var, Context context) {
        this.f = m72Var;
        this.c = context;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return ub9Var.f == 0;
    }

    @Override // xa9
    public final int b() {
        return this.d.size() + 2;
    }

    @Override // xa9
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        return i == b() - 1 ? 2 : 0;
    }

    @Override // xa9
    public final void f() {
        super.f();
        this.f.P();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    @Override // xa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ub9 ub9Var, int i) {
        Object obj;
        if (ub9Var.f != 0) {
            return;
        }
        k49 k49Var = (k49) ub9Var.a;
        boolean z = i != b() + (-2);
        int i2 = i - 1;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                obj = arrayList.get(i2);
                if (obj instanceof o49) {
                    return;
                }
                o49 o49Var = (o49) obj;
                k49Var.a(o49Var, this.e, z);
                k49Var.d.a(this.f.x.contains(Integer.valueOf(o49Var.a)), false);
                return;
            }
        }
        obj = null;
        if (obj instanceof o49) {
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View k49Var;
        Context context = this.c;
        if (i == 0) {
            k49Var = new k49(this.f.a, context, false);
        } else if (i != 1) {
            k49Var = new View(context);
            k49Var.setTag(-33024);
        } else {
            k49Var = new View(context);
            k49Var.setLayoutParams(new gb9(-1, hl.M(56.0f)));
            k49Var.setTag(-33024);
        }
        return new ba9(k49Var);
    }
}
