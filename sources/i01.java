// default package

import android.content.Context;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class i01 extends an9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public final Object e;
    public final /* synthetic */ KeyEvent.Callback f;

    public i01(b52 b52Var, Context context) {
        this.c = (byte) 1;
        this.f = b52Var;
        this.e = new ArrayList();
        this.d = context;
    }

    @Override // gn9
    public final void B(in9 in9Var) {
        switch (this.c) {
            case 0:
                ((an9) this.e).B(new h01(this, in9Var));
                break;
            default:
                super.B(in9Var);
                break;
        }
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        switch (this.c) {
            case 0:
                return ((an9) this.e).D(co9Var);
            default:
                return co9Var.f == 0;
        }
    }

    @Override // gn9
    public final int b() {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((an9) obj).b() + 1;
            default:
                return ((ArrayList) obj).size();
        }
    }

    @Override // gn9
    public final int d(int i) {
        switch (this.c) {
            case 0:
                k01 k01Var = (k01) this.f;
                if (i == (k01Var.I1 ? b() - 1 : 0)) {
                    return -1000;
                }
                return ((an9) this.e).d(i - (!k01Var.I1 ? 1 : 0));
            default:
                return 0;
        }
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        byte b = this.c;
        Object obj = this.e;
        KeyEvent.Callback callback = this.f;
        switch (b) {
            case 0:
                k01 k01Var = (k01) callback;
                if (i != (k01Var.I1 ? b() - 1 : 0)) {
                    ((an9) obj).t(co9Var, i - (!k01Var.I1 ? 1 : 0));
                    break;
                }
                break;
            default:
                ngd ngdVar = (ngd) co9Var.a;
                ngdVar.d(1, false, false);
                ngdVar.setSize(((b52) callback).N);
                ngdVar.e(((ArrayList) obj).get(i), 1, 0, null);
                break;
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                return i == -1000 ? new lm9(new wb((k01) this.f, context)) : ((an9) this.e).x(viewGroup, i);
            default:
                a52 a52Var = new a52(this, context);
                a52Var.b = false;
                return new lm9(a52Var);
        }
    }

    public i01(k01 k01Var, an9 an9Var, Context context) {
        this.c = (byte) 0;
        this.f = k01Var;
        this.e = an9Var;
        this.d = context;
    }
}
