// default package

import android.content.Context;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class my0 extends qa9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public final Object e;
    public final /* synthetic */ KeyEvent.Callback f;

    public my0(r22 r22Var, Context context) {
        this.c = (byte) 1;
        this.f = r22Var;
        this.e = new ArrayList();
        this.d = context;
    }

    @Override // xa9
    public final void B(za9 za9Var) {
        switch (this.c) {
            case 0:
                ((qa9) this.e).B(new ly0(this, za9Var));
                break;
            default:
                super.B(za9Var);
                break;
        }
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        switch (this.c) {
            case 0:
                return ((qa9) this.e).D(ub9Var);
            default:
                return ub9Var.f == 0;
        }
    }

    @Override // xa9
    public final int b() {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((qa9) obj).b() + 1;
            default:
                return ((ArrayList) obj).size();
        }
    }

    @Override // xa9
    public final int d(int i) {
        switch (this.c) {
            case 0:
                oy0 oy0Var = (oy0) this.f;
                if (i == (oy0Var.J1 ? b() - 1 : 0)) {
                    return -1000;
                }
                return ((qa9) this.e).d(i - (!oy0Var.J1 ? 1 : 0));
            default:
                return 0;
        }
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        byte b = this.c;
        Object obj = this.e;
        KeyEvent.Callback callback = this.f;
        switch (b) {
            case 0:
                oy0 oy0Var = (oy0) callback;
                if (i != (oy0Var.J1 ? b() - 1 : 0)) {
                    ((qa9) obj).t(ub9Var, i - (!oy0Var.J1 ? 1 : 0));
                    break;
                }
                break;
            default:
                rzc rzcVar = (rzc) ub9Var.a;
                rzcVar.d(1, false, false);
                rzcVar.setSize(((r22) callback).r);
                rzcVar.e(((ArrayList) obj).get(i), 1, 0, null);
                break;
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                return i == -1000 ? new ba9(new tb((oy0) this.f, context)) : ((qa9) this.e).x(viewGroup, i);
            default:
                q22 q22Var = new q22(this, context);
                q22Var.b = false;
                return new ba9(q22Var);
        }
    }

    public my0(oy0 oy0Var, qa9 qa9Var, Context context) {
        this.c = (byte) 0;
        this.f = oy0Var;
        this.e = qa9Var;
        this.d = context;
    }
}
