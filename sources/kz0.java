// default package

import android.content.Context;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class kz0 extends sd9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public final Object e;
    public final /* synthetic */ KeyEvent.Callback f;

    public kz0(u32 u32Var, Context context) {
        this.c = (byte) 1;
        this.f = u32Var;
        this.e = new ArrayList();
        this.d = context;
    }

    @Override // yd9
    public final void B(ae9 ae9Var) {
        switch (this.c) {
            case 0:
                ((sd9) this.e).B(new jz0(this, ae9Var));
                break;
            default:
                super.B(ae9Var);
                break;
        }
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        switch (this.c) {
            case 0:
                return ((sd9) this.e).D(ue9Var);
            default:
                return ue9Var.f == 0;
        }
    }

    @Override // yd9
    public final int b() {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((sd9) obj).b() + 1;
            default:
                return ((ArrayList) obj).size();
        }
    }

    @Override // yd9
    public final int d(int i) {
        switch (this.c) {
            case 0:
                mz0 mz0Var = (mz0) this.f;
                if (i == (mz0Var.F1 ? b() - 1 : 0)) {
                    return -1000;
                }
                return ((sd9) this.e).d(i - (!mz0Var.F1 ? 1 : 0));
            default:
                return 0;
        }
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        byte b = this.c;
        Object obj = this.e;
        KeyEvent.Callback callback = this.f;
        switch (b) {
            case 0:
                mz0 mz0Var = (mz0) callback;
                if (i != (mz0Var.F1 ? b() - 1 : 0)) {
                    ((sd9) obj).t(ue9Var, i - (!mz0Var.F1 ? 1 : 0));
                    break;
                }
                break;
            default:
                g3d g3dVar = (g3d) ue9Var.a;
                g3dVar.d(1, false, false);
                g3dVar.setSize(((u32) callback).K);
                g3dVar.e(((ArrayList) obj).get(i), 1, 0, null);
                break;
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                return i == -1000 ? new dd9(new tb((mz0) this.f, context)) : ((sd9) this.e).x(viewGroup, i);
            default:
                t32 t32Var = new t32(this, context);
                t32Var.b = false;
                return new dd9(t32Var);
        }
    }

    public kz0(mz0 mz0Var, sd9 sd9Var, Context context) {
        this.c = (byte) 0;
        this.f = mz0Var;
        this.e = sd9Var;
        this.d = context;
    }
}
