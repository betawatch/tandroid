// default package

import android.content.Context;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class uz0 extends fg9 {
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

    @Override // lg9
    public final void B(ng9 ng9Var) {
        switch (this.c) {
            case 0:
                ((fg9) this.e).B(new tz0(this, ng9Var));
                break;
            default:
                super.B(ng9Var);
                break;
        }
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        switch (this.c) {
            case 0:
                return ((fg9) this.e).D(hh9Var);
            default:
                return hh9Var.f == 0;
        }
    }

    @Override // lg9
    public final int b() {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((fg9) obj).b() + 1;
            default:
                return ((ArrayList) obj).size();
        }
    }

    @Override // lg9
    public final int d(int i) {
        switch (this.c) {
            case 0:
                wz0 wz0Var = (wz0) this.f;
                if (i == (wz0Var.F1 ? b() - 1 : 0)) {
                    return -1000;
                }
                return ((fg9) this.e).d(i - (!wz0Var.F1 ? 1 : 0));
            default:
                return 0;
        }
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        byte b = this.c;
        Object obj = this.e;
        KeyEvent.Callback callback = this.f;
        switch (b) {
            case 0:
                wz0 wz0Var = (wz0) callback;
                if (i != (wz0Var.F1 ? b() - 1 : 0)) {
                    ((fg9) obj).t(hh9Var, i - (!wz0Var.F1 ? 1 : 0));
                    break;
                }
                break;
            default:
                f6d f6dVar = (f6d) hh9Var.a;
                f6dVar.d(1, false, false);
                f6dVar.setSize(((z32) callback).K);
                f6dVar.e(((ArrayList) obj).get(i), 1, 0, null);
                break;
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                return i == -1000 ? new qf9(new wb((wz0) this.f, context)) : ((fg9) this.e).x(viewGroup, i);
            default:
                y32 y32Var = new y32(this, context);
                y32Var.b = false;
                return new qf9(y32Var);
        }
    }

    public uz0(wz0 wz0Var, fg9 fg9Var, Context context) {
        this.c = (byte) 0;
        this.f = wz0Var;
        this.e = fg9Var;
        this.d = context;
    }
}
