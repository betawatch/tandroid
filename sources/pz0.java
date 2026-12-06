// default package

import android.content.Context;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class pz0 extends be9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public final Object e;
    public final /* synthetic */ KeyEvent.Callback f;

    public pz0(z32 z32Var, Context context) {
        this.c = (byte) 1;
        this.f = z32Var;
        this.e = new ArrayList();
        this.d = context;
    }

    @Override // ie9
    public final void B(ke9 ke9Var) {
        switch (this.c) {
            case 0:
                ((be9) this.e).B(new oz0(this, ke9Var));
                break;
            default:
                super.B(ke9Var);
                break;
        }
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        switch (this.c) {
            case 0:
                return ((be9) this.e).D(ef9Var);
            default:
                return ef9Var.f == 0;
        }
    }

    @Override // ie9
    public final int b() {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((be9) obj).b() + 1;
            default:
                return ((ArrayList) obj).size();
        }
    }

    @Override // ie9
    public final int d(int i) {
        switch (this.c) {
            case 0:
                rz0 rz0Var = (rz0) this.f;
                if (i == (rz0Var.F1 ? b() - 1 : 0)) {
                    return -1000;
                }
                return ((be9) this.e).d(i - (!rz0Var.F1 ? 1 : 0));
            default:
                return 0;
        }
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        byte b = this.c;
        Object obj = this.e;
        KeyEvent.Callback callback = this.f;
        switch (b) {
            case 0:
                rz0 rz0Var = (rz0) callback;
                if (i != (rz0Var.F1 ? b() - 1 : 0)) {
                    ((be9) obj).t(ef9Var, i - (!rz0Var.F1 ? 1 : 0));
                    break;
                }
                break;
            default:
                n3d n3dVar = (n3d) ef9Var.a;
                n3dVar.d(1, false, false);
                n3dVar.setSize(((z32) callback).K);
                n3dVar.e(((ArrayList) obj).get(i), 1, 0, null);
                break;
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                return i == -1000 ? new md9(new vb((rz0) this.f, context)) : ((be9) this.e).x(viewGroup, i);
            default:
                y32 y32Var = new y32(this, context);
                y32Var.b = false;
                return new md9(y32Var);
        }
    }

    public pz0(rz0 rz0Var, be9 be9Var, Context context) {
        this.c = (byte) 0;
        this.f = rz0Var;
        this.e = be9Var;
        this.d = context;
    }
}
