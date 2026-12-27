// default package

import android.content.Context;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class c11 extends no9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public final Object e;
    public final /* synthetic */ KeyEvent.Callback f;

    public c11(r52 r52Var, Context context) {
        this.c = (byte) 1;
        this.f = r52Var;
        this.e = new ArrayList();
        this.d = context;
    }

    @Override // to9
    public final void B(vo9 vo9Var) {
        switch (this.c) {
            case 0:
                ((no9) this.e).B(new b11(this, vo9Var));
                break;
            default:
                super.B(vo9Var);
                break;
        }
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        switch (this.c) {
            case 0:
                return ((no9) this.e).D(pp9Var);
            default:
                return pp9Var.f == 0;
        }
    }

    @Override // to9
    public final int b() {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((no9) obj).b() + 1;
            default:
                return ((ArrayList) obj).size();
        }
    }

    @Override // to9
    public final int d(int i) {
        switch (this.c) {
            case 0:
                e11 e11Var = (e11) this.f;
                if (i == (e11Var.I1 ? b() - 1 : 0)) {
                    return -1000;
                }
                return ((no9) this.e).d(i - (!e11Var.I1 ? 1 : 0));
            default:
                return 0;
        }
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        byte b = this.c;
        Object obj = this.e;
        KeyEvent.Callback callback = this.f;
        switch (b) {
            case 0:
                e11 e11Var = (e11) callback;
                if (i != (e11Var.I1 ? b() - 1 : 0)) {
                    ((no9) obj).t(pp9Var, i - (!e11Var.I1 ? 1 : 0));
                    break;
                }
                break;
            default:
                j2f j2fVar = (j2f) pp9Var.a;
                j2fVar.d(1, false, false);
                j2fVar.setSize(((r52) callback).N);
                j2fVar.e(((ArrayList) obj).get(i), 1, 0, null);
                break;
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                return i == -1000 ? new yn9(new wb((e11) this.f, context)) : ((no9) this.e).x(viewGroup, i);
            default:
                q52 q52Var = new q52(this, context);
                q52Var.b = false;
                return new yn9(q52Var);
        }
    }

    public c11(e11 e11Var, no9 no9Var, Context context) {
        this.c = (byte) 0;
        this.f = e11Var;
        this.e = no9Var;
        this.d = context;
    }
}
