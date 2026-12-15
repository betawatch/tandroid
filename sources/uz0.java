// default package

import android.content.Context;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class uz0 extends cg9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public final Object e;
    public final /* synthetic */ KeyEvent.Callback f;

    public uz0(z32 z32Var, Context context) {
        this.c = (byte) 1;
        this.f = z32Var;
        this.e = new ArrayList();
        this.d = context;
    }

    @Override // ig9
    public final void B(kg9 kg9Var) {
        switch (this.c) {
            case 0:
                ((cg9) this.e).B(new tz0(this, kg9Var));
                break;
            default:
                super.B(kg9Var);
                break;
        }
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        switch (this.c) {
            case 0:
                return ((cg9) this.e).D(eh9Var);
            default:
                return eh9Var.f == 0;
        }
    }

    @Override // ig9
    public final int b() {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((cg9) obj).b() + 1;
            default:
                return ((ArrayList) obj).size();
        }
    }

    @Override // ig9
    public final int d(int i) {
        switch (this.c) {
            case 0:
                wz0 wz0Var = (wz0) this.f;
                if (i == (wz0Var.F1 ? b() - 1 : 0)) {
                    return -1000;
                }
                return ((cg9) this.e).d(i - (!wz0Var.F1 ? 1 : 0));
            default:
                return 0;
        }
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        byte b = this.c;
        Object obj = this.e;
        KeyEvent.Callback callback = this.f;
        switch (b) {
            case 0:
                wz0 wz0Var = (wz0) callback;
                if (i != (wz0Var.F1 ? b() - 1 : 0)) {
                    ((cg9) obj).t(eh9Var, i - (!wz0Var.F1 ? 1 : 0));
                    break;
                }
                break;
            default:
                b6d b6dVar = (b6d) eh9Var.a;
                b6dVar.d(1, false, false);
                b6dVar.setSize(((z32) callback).K);
                b6dVar.e(((ArrayList) obj).get(i), 1, 0, null);
                break;
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                return i == -1000 ? new nf9(new wb((wz0) this.f, context)) : ((cg9) this.e).x(viewGroup, i);
            default:
                y32 y32Var = new y32(this, context);
                y32Var.b = false;
                return new nf9(y32Var);
        }
    }

    public uz0(wz0 wz0Var, cg9 cg9Var, Context context) {
        this.c = (byte) 0;
        this.f = wz0Var;
        this.e = cg9Var;
        this.d = context;
    }
}
