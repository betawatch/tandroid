// default package

import android.content.Context;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class c11 extends on9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public final Object e;
    public final /* synthetic */ KeyEvent.Callback f;

    public c11(q52 q52Var, Context context) {
        this.c = (byte) 1;
        this.f = q52Var;
        this.e = new ArrayList();
        this.d = context;
    }

    @Override // un9
    public final void B(wn9 wn9Var) {
        switch (this.c) {
            case 0:
                ((on9) this.e).B(new b11(this, wn9Var));
                break;
            default:
                super.B(wn9Var);
                break;
        }
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        switch (this.c) {
            case 0:
                return ((on9) this.e).D(qo9Var);
            default:
                return qo9Var.f == 0;
        }
    }

    @Override // un9
    public final int b() {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((on9) obj).b() + 1;
            default:
                return ((ArrayList) obj).size();
        }
    }

    @Override // un9
    public final int d(int i) {
        switch (this.c) {
            case 0:
                e11 e11Var = (e11) this.f;
                if (i == (e11Var.I1 ? b() - 1 : 0)) {
                    return -1000;
                }
                return ((on9) this.e).d(i - (!e11Var.I1 ? 1 : 0));
            default:
                return 0;
        }
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        byte b = this.c;
        Object obj = this.e;
        KeyEvent.Callback callback = this.f;
        switch (b) {
            case 0:
                e11 e11Var = (e11) callback;
                if (i != (e11Var.I1 ? b() - 1 : 0)) {
                    ((on9) obj).t(qo9Var, i - (!e11Var.I1 ? 1 : 0));
                    break;
                }
                break;
            default:
                u0f u0fVar = (u0f) qo9Var.a;
                u0fVar.d(1, false, false);
                u0fVar.setSize(((q52) callback).N);
                u0fVar.e(((ArrayList) obj).get(i), 1, 0, null);
                break;
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                return i == -1000 ? new zm9(new wb((e11) this.f, context)) : ((on9) this.e).x(viewGroup, i);
            default:
                p52 p52Var = new p52(this, context);
                p52Var.b = false;
                return new zm9(p52Var);
        }
    }

    public c11(e11 e11Var, on9 on9Var, Context context) {
        this.c = (byte) 0;
        this.f = e11Var;
        this.e = on9Var;
        this.d = context;
    }
}
