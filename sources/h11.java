// default package

import android.content.Context;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class h11 extends tn9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public final Object e;
    public final /* synthetic */ KeyEvent.Callback f;

    public h11(w52 w52Var, Context context) {
        this.c = (byte) 1;
        this.f = w52Var;
        this.e = new ArrayList();
        this.d = context;
    }

    @Override // zn9
    public final void B(bo9 bo9Var) {
        switch (this.c) {
            case 0:
                ((tn9) this.e).B(new g11(this, bo9Var));
                break;
            default:
                super.B(bo9Var);
                break;
        }
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        switch (this.c) {
            case 0:
                return ((tn9) this.e).D(vo9Var);
            default:
                return vo9Var.f == 0;
        }
    }

    @Override // zn9
    public final int b() {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((tn9) obj).b() + 1;
            default:
                return ((ArrayList) obj).size();
        }
    }

    @Override // zn9
    public final int d(int i) {
        switch (this.c) {
            case 0:
                j11 j11Var = (j11) this.f;
                if (i == (j11Var.I1 ? b() - 1 : 0)) {
                    return -1000;
                }
                return ((tn9) this.e).d(i - (!j11Var.I1 ? 1 : 0));
            default:
                return 0;
        }
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        byte b = this.c;
        Object obj = this.e;
        KeyEvent.Callback callback = this.f;
        switch (b) {
            case 0:
                j11 j11Var = (j11) callback;
                if (i != (j11Var.I1 ? b() - 1 : 0)) {
                    ((tn9) obj).t(vo9Var, i - (!j11Var.I1 ? 1 : 0));
                    break;
                }
                break;
            default:
                shd shdVar = (shd) vo9Var.a;
                shdVar.d(1, false, false);
                shdVar.setSize(((w52) callback).N);
                shdVar.e(((ArrayList) obj).get(i), 1, 0, null);
                break;
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                return i == -1000 ? new en9(new wb((j11) this.f, context)) : ((tn9) this.e).x(viewGroup, i);
            default:
                v52 v52Var = new v52(this, context);
                v52Var.b = false;
                return new en9(v52Var);
        }
    }

    public h11(j11 j11Var, tn9 tn9Var, Context context) {
        this.c = (byte) 0;
        this.f = j11Var;
        this.e = tn9Var;
        this.d = context;
    }
}
