// default package

import android.content.Context;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class uz0 extends gf9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public final Object e;
    public final /* synthetic */ KeyEvent.Callback f;

    public uz0(d42 d42Var, Context context) {
        this.c = (byte) 1;
        this.f = d42Var;
        this.e = new ArrayList();
        this.d = context;
    }

    @Override // mf9
    public final void B(of9 of9Var) {
        switch (this.c) {
            case 0:
                ((gf9) this.e).B(new tz0(this, of9Var));
                break;
            default:
                super.B(of9Var);
                break;
        }
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        switch (this.c) {
            case 0:
                return ((gf9) this.e).D(ig9Var);
            default:
                return ig9Var.f == 0;
        }
    }

    @Override // mf9
    public final int b() {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((gf9) obj).b() + 1;
            default:
                return ((ArrayList) obj).size();
        }
    }

    @Override // mf9
    public final int d(int i) {
        switch (this.c) {
            case 0:
                wz0 wz0Var = (wz0) this.f;
                if (i == (wz0Var.F1 ? b() - 1 : 0)) {
                    return -1000;
                }
                return ((gf9) this.e).d(i - (!wz0Var.F1 ? 1 : 0));
            default:
                return 0;
        }
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        byte b = this.c;
        Object obj = this.e;
        KeyEvent.Callback callback = this.f;
        switch (b) {
            case 0:
                wz0 wz0Var = (wz0) callback;
                if (i != (wz0Var.F1 ? b() - 1 : 0)) {
                    ((gf9) obj).t(ig9Var, i - (!wz0Var.F1 ? 1 : 0));
                    break;
                }
                break;
            default:
                i4d i4dVar = (i4d) ig9Var.a;
                i4dVar.d(1, false, false);
                i4dVar.setSize(((d42) callback).K);
                i4dVar.e(((ArrayList) obj).get(i), 1, 0, null);
                break;
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                return i == -1000 ? new re9(new wb((wz0) this.f, context)) : ((gf9) this.e).x(viewGroup, i);
            default:
                c42 c42Var = new c42(this, context);
                c42Var.b = false;
                return new re9(c42Var);
        }
    }

    public uz0(wz0 wz0Var, gf9 gf9Var, Context context) {
        this.c = (byte) 0;
        this.f = wz0Var;
        this.e = gf9Var;
        this.d = context;
    }
}
