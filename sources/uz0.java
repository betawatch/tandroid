// default package

import android.content.Context;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class uz0 extends dg9 {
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

    @Override // jg9
    public final void B(lg9 lg9Var) {
        switch (this.c) {
            case 0:
                ((dg9) this.e).B(new tz0(this, lg9Var));
                break;
            default:
                super.B(lg9Var);
                break;
        }
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        switch (this.c) {
            case 0:
                return ((dg9) this.e).D(fh9Var);
            default:
                return fh9Var.f == 0;
        }
    }

    @Override // jg9
    public final int b() {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((dg9) obj).b() + 1;
            default:
                return ((ArrayList) obj).size();
        }
    }

    @Override // jg9
    public final int d(int i) {
        switch (this.c) {
            case 0:
                wz0 wz0Var = (wz0) this.f;
                if (i == (wz0Var.F1 ? b() - 1 : 0)) {
                    return -1000;
                }
                return ((dg9) this.e).d(i - (!wz0Var.F1 ? 1 : 0));
            default:
                return 0;
        }
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        byte b = this.c;
        Object obj = this.e;
        KeyEvent.Callback callback = this.f;
        switch (b) {
            case 0:
                wz0 wz0Var = (wz0) callback;
                if (i != (wz0Var.F1 ? b() - 1 : 0)) {
                    ((dg9) obj).t(fh9Var, i - (!wz0Var.F1 ? 1 : 0));
                    break;
                }
                break;
            default:
                d6d d6dVar = (d6d) fh9Var.a;
                d6dVar.d(1, false, false);
                d6dVar.setSize(((z32) callback).K);
                d6dVar.e(((ArrayList) obj).get(i), 1, 0, null);
                break;
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                return i == -1000 ? new of9(new wb((wz0) this.f, context)) : ((dg9) this.e).x(viewGroup, i);
            default:
                y32 y32Var = new y32(this, context);
                y32Var.b = false;
                return new of9(y32Var);
        }
    }

    public uz0(wz0 wz0Var, dg9 dg9Var, Context context) {
        this.c = (byte) 0;
        this.f = wz0Var;
        this.e = dg9Var;
        this.d = context;
    }
}
