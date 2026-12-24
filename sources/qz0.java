// default package

import android.content.Context;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class qz0 extends ai9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public final Object e;
    public final /* synthetic */ KeyEvent.Callback f;

    public qz0(t32 t32Var, Context context) {
        this.c = (byte) 1;
        this.f = t32Var;
        this.e = new ArrayList();
        this.d = context;
    }

    @Override // gi9
    public final void B(ii9 ii9Var) {
        switch (this.c) {
            case 0:
                ((ai9) this.e).B(new pz0(this, ii9Var));
                break;
            default:
                super.B(ii9Var);
                break;
        }
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        switch (this.c) {
            case 0:
                return ((ai9) this.e).D(cj9Var);
            default:
                return cj9Var.f == 0;
        }
    }

    @Override // gi9
    public final int b() {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((ai9) obj).b() + 1;
            default:
                return ((ArrayList) obj).size();
        }
    }

    @Override // gi9
    public final int d(int i) {
        switch (this.c) {
            case 0:
                sz0 sz0Var = (sz0) this.f;
                if (i == (sz0Var.F1 ? b() - 1 : 0)) {
                    return -1000;
                }
                return ((ai9) this.e).d(i - (!sz0Var.F1 ? 1 : 0));
            default:
                return 0;
        }
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        byte b = this.c;
        Object obj = this.e;
        KeyEvent.Callback callback = this.f;
        switch (b) {
            case 0:
                sz0 sz0Var = (sz0) callback;
                if (i != (sz0Var.F1 ? b() - 1 : 0)) {
                    ((ai9) obj).t(cj9Var, i - (!sz0Var.F1 ? 1 : 0));
                    break;
                }
                break;
            default:
                m9d m9dVar = (m9d) cj9Var.a;
                m9dVar.d(1, false, false);
                m9dVar.setSize(((t32) callback).K);
                m9dVar.e(((ArrayList) obj).get(i), 1, 0, null);
                break;
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                return i == -1000 ? new lh9(new wb((sz0) this.f, context)) : ((ai9) this.e).x(viewGroup, i);
            default:
                s32 s32Var = new s32(this, context);
                s32Var.b = false;
                return new lh9(s32Var);
        }
    }

    public qz0(sz0 sz0Var, ai9 ai9Var, Context context) {
        this.c = (byte) 0;
        this.f = sz0Var;
        this.e = ai9Var;
        this.d = context;
    }
}
