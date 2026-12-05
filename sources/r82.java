// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class r82 extends sd9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public String e;
    public final /* synthetic */ t82 f;

    public r82(t82 t82Var, Context context) {
        this.f = t82Var;
        this.c = context;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return ue9Var.f == 0;
    }

    @Override // yd9
    public final int b() {
        return this.d.size() + 2;
    }

    @Override // yd9
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        return i == b() - 1 ? 2 : 0;
    }

    @Override // yd9
    public final void f() {
        super.f();
        this.f.d0();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    @Override // yd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ue9 ue9Var, int i) {
        Object obj;
        if (ue9Var.f != 0) {
            return;
        }
        p79 p79Var = (p79) ue9Var.a;
        boolean z = i != b() + (-2);
        int i2 = i - 1;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                obj = arrayList.get(i2);
                if (obj instanceof t79) {
                    return;
                }
                t79 t79Var = (t79) obj;
                p79Var.a(t79Var, this.e, z);
                p79Var.d.a(this.f.N.contains(Integer.valueOf(t79Var.a)), false);
                return;
            }
        }
        obj = null;
        if (obj instanceof t79) {
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View p79Var;
        Context context = this.c;
        if (i == 0) {
            p79Var = new p79(this.f.c, context, false);
        } else if (i != 1) {
            p79Var = new View(context);
            p79Var.setTag(-33024);
        } else {
            p79Var = new View(context);
            p79Var.setLayoutParams(new ge9(-1, pl.M(56.0f)));
            p79Var.setTag(-33024);
        }
        return new dd9(p79Var);
    }
}
