// default package

import android.content.Context;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class lz0 extends t99 {
    public final /* synthetic */ byte c;
    public final Context d;
    public final Object e;
    public final /* synthetic */ KeyEvent.Callback f;

    public lz0(n32 n32Var, Context context) {
        this.c = (byte) 1;
        this.f = n32Var;
        this.e = new ArrayList();
        this.d = context;
    }

    @Override // aa9
    public final void B(ca9 ca9Var) {
        switch (this.c) {
            case 0:
                ((t99) this.e).B(new kz0(this, ca9Var));
                break;
            default:
                super.B(ca9Var);
                break;
        }
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        switch (this.c) {
            case 0:
                return ((t99) this.e).D(xa9Var);
            default:
                return xa9Var.f == 0;
        }
    }

    @Override // aa9
    public final int b() {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((t99) obj).b() + 1;
            default:
                return ((ArrayList) obj).size();
        }
    }

    @Override // aa9
    public final int d(int i) {
        switch (this.c) {
            case 0:
                nz0 nz0Var = (nz0) this.f;
                if (i == (nz0Var.J1 ? b() - 1 : 0)) {
                    return -1000;
                }
                return ((t99) this.e).d(i - (!nz0Var.J1 ? 1 : 0));
            default:
                return 0;
        }
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
        byte b = this.c;
        Object obj = this.e;
        KeyEvent.Callback callback = this.f;
        switch (b) {
            case 0:
                nz0 nz0Var = (nz0) callback;
                if (i != (nz0Var.J1 ? b() - 1 : 0)) {
                    ((t99) obj).t(xa9Var, i - (!nz0Var.J1 ? 1 : 0));
                    break;
                }
                break;
            default:
                jyc jycVar = (jyc) xa9Var.a;
                jycVar.d(1, false, false);
                jycVar.setSize(((n32) callback).r);
                jycVar.e(((ArrayList) obj).get(i), 1, 0, null);
                break;
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                return i == -1000 ? new e99(new tb((nz0) this.f, context)) : ((t99) this.e).x(viewGroup, i);
            default:
                m32 m32Var = new m32(this, context);
                m32Var.b = false;
                return new e99(m32Var);
        }
    }

    public lz0(nz0 nz0Var, t99 t99Var, Context context) {
        this.c = (byte) 0;
        this.f = nz0Var;
        this.e = t99Var;
        this.d = context;
    }
}
