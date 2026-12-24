// default package

import android.content.Context;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class i11 extends to9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public final Object e;
    public final /* synthetic */ KeyEvent.Callback f;

    public i11(y52 y52Var, Context context) {
        this.c = (byte) 1;
        this.f = y52Var;
        this.e = new ArrayList();
        this.d = context;
    }

    @Override // zo9
    public final void B(bp9 bp9Var) {
        switch (this.c) {
            case 0:
                ((to9) this.e).B(new h11(this, bp9Var));
                break;
            default:
                super.B(bp9Var);
                break;
        }
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        switch (this.c) {
            case 0:
                return ((to9) this.e).D(vp9Var);
            default:
                return vp9Var.f == 0;
        }
    }

    @Override // zo9
    public final int b() {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((to9) obj).b() + 1;
            default:
                return ((ArrayList) obj).size();
        }
    }

    @Override // zo9
    public final int d(int i) {
        switch (this.c) {
            case 0:
                k11 k11Var = (k11) this.f;
                if (i == (k11Var.I1 ? b() - 1 : 0)) {
                    return -1000;
                }
                return ((to9) this.e).d(i - (!k11Var.I1 ? 1 : 0));
            default:
                return 0;
        }
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        byte b = this.c;
        Object obj = this.e;
        KeyEvent.Callback callback = this.f;
        switch (b) {
            case 0:
                k11 k11Var = (k11) callback;
                if (i != (k11Var.I1 ? b() - 1 : 0)) {
                    ((to9) obj).t(vp9Var, i - (!k11Var.I1 ? 1 : 0));
                    break;
                }
                break;
            default:
                cjd cjdVar = (cjd) vp9Var.a;
                cjdVar.d(1, false, false);
                cjdVar.setSize(((y52) callback).N);
                cjdVar.e(((ArrayList) obj).get(i), 1, 0, null);
                break;
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                return i == -1000 ? new eo9(new wb((k11) this.f, context)) : ((to9) this.e).x(viewGroup, i);
            default:
                x52 x52Var = new x52(this, context);
                x52Var.b = false;
                return new eo9(x52Var);
        }
    }

    public i11(k11 k11Var, to9 to9Var, Context context) {
        this.c = (byte) 0;
        this.f = k11Var;
        this.e = to9Var;
        this.d = context;
    }
}
