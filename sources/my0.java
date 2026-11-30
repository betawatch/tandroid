// default package

import android.content.Context;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class my0 extends k99 {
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

    @Override // r99
    public final void B(t99 t99Var) {
        switch (this.c) {
            case 0:
                ((k99) this.e).B(new ly0(this, t99Var));
                break;
            default:
                super.B(t99Var);
                break;
        }
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        switch (this.c) {
            case 0:
                return ((k99) this.e).D(na9Var);
            default:
                return na9Var.f == 0;
        }
    }

    @Override // r99
    public final int b() {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((k99) obj).b() + 1;
            default:
                return ((ArrayList) obj).size();
        }
    }

    @Override // r99
    public final int d(int i) {
        switch (this.c) {
            case 0:
                oy0 oy0Var = (oy0) this.f;
                if (i == (oy0Var.J1 ? b() - 1 : 0)) {
                    return -1000;
                }
                return ((k99) this.e).d(i - (!oy0Var.J1 ? 1 : 0));
            default:
                return 0;
        }
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        byte b = this.c;
        Object obj = this.e;
        KeyEvent.Callback callback = this.f;
        switch (b) {
            case 0:
                oy0 oy0Var = (oy0) callback;
                if (i != (oy0Var.J1 ? b() - 1 : 0)) {
                    ((k99) obj).t(na9Var, i - (!oy0Var.J1 ? 1 : 0));
                    break;
                }
                break;
            default:
                zxc zxcVar = (zxc) na9Var.a;
                zxcVar.d(1, false, false);
                zxcVar.setSize(((r22) callback).r);
                zxcVar.e(((ArrayList) obj).get(i), 1, 0, null);
                break;
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                return i == -1000 ? new v89(new sb((oy0) this.f, context)) : ((k99) this.e).x(viewGroup, i);
            default:
                q22 q22Var = new q22(this, context);
                q22Var.b = false;
                return new v89(q22Var);
        }
    }

    public my0(oy0 oy0Var, k99 k99Var, Context context) {
        this.c = (byte) 0;
        this.f = oy0Var;
        this.e = k99Var;
        this.d = context;
    }
}
