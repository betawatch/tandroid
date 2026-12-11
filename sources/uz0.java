// default package

import android.content.Context;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class uz0 extends xe9 {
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

    @Override // df9
    public final void B(ff9 ff9Var) {
        switch (this.c) {
            case 0:
                ((xe9) this.e).B(new tz0(this, ff9Var));
                break;
            default:
                super.B(ff9Var);
                break;
        }
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        switch (this.c) {
            case 0:
                return ((xe9) this.e).D(zf9Var);
            default:
                return zf9Var.f == 0;
        }
    }

    @Override // df9
    public final int b() {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((xe9) obj).b() + 1;
            default:
                return ((ArrayList) obj).size();
        }
    }

    @Override // df9
    public final int d(int i) {
        switch (this.c) {
            case 0:
                wz0 wz0Var = (wz0) this.f;
                if (i == (wz0Var.F1 ? b() - 1 : 0)) {
                    return -1000;
                }
                return ((xe9) this.e).d(i - (!wz0Var.F1 ? 1 : 0));
            default:
                return 0;
        }
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        byte b = this.c;
        Object obj = this.e;
        KeyEvent.Callback callback = this.f;
        switch (b) {
            case 0:
                wz0 wz0Var = (wz0) callback;
                if (i != (wz0Var.F1 ? b() - 1 : 0)) {
                    ((xe9) obj).t(zf9Var, i - (!wz0Var.F1 ? 1 : 0));
                    break;
                }
                break;
            default:
                y3d y3dVar = (y3d) zf9Var.a;
                y3dVar.d(1, false, false);
                y3dVar.setSize(((z32) callback).K);
                y3dVar.e(((ArrayList) obj).get(i), 1, 0, null);
                break;
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                return i == -1000 ? new ie9(new vb((wz0) this.f, context)) : ((xe9) this.e).x(viewGroup, i);
            default:
                y32 y32Var = new y32(this, context);
                y32Var.b = false;
                return new ie9(y32Var);
        }
    }

    public uz0(wz0 wz0Var, xe9 xe9Var, Context context) {
        this.c = (byte) 0;
        this.f = wz0Var;
        this.e = xe9Var;
        this.d = context;
    }
}
