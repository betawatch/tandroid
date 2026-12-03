// default package

import android.content.Context;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class kz0 extends lc9 {
    public final /* synthetic */ byte c;
    public final Context d;
    public final Object e;
    public final /* synthetic */ KeyEvent.Callback f;

    public kz0(v32 v32Var, Context context) {
        this.c = (byte) 1;
        this.f = v32Var;
        this.e = new ArrayList();
        this.d = context;
    }

    @Override // sc9
    public final void B(uc9 uc9Var) {
        switch (this.c) {
            case 0:
                ((lc9) this.e).B(new jz0(this, uc9Var));
                break;
            default:
                super.B(uc9Var);
                break;
        }
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        switch (this.c) {
            case 0:
                return ((lc9) this.e).D(pd9Var);
            default:
                return pd9Var.f == 0;
        }
    }

    @Override // sc9
    public final int b() {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((lc9) obj).b() + 1;
            default:
                return ((ArrayList) obj).size();
        }
    }

    @Override // sc9
    public final int d(int i) {
        switch (this.c) {
            case 0:
                mz0 mz0Var = (mz0) this.f;
                if (i == (mz0Var.F1 ? b() - 1 : 0)) {
                    return -1000;
                }
                return ((lc9) this.e).d(i - (!mz0Var.F1 ? 1 : 0));
            default:
                return 0;
        }
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        byte b = this.c;
        Object obj = this.e;
        KeyEvent.Callback callback = this.f;
        switch (b) {
            case 0:
                mz0 mz0Var = (mz0) callback;
                if (i != (mz0Var.F1 ? b() - 1 : 0)) {
                    ((lc9) obj).t(pd9Var, i - (!mz0Var.F1 ? 1 : 0));
                    break;
                }
                break;
            default:
                q1d q1dVar = (q1d) pd9Var.a;
                q1dVar.d(1, false, false);
                q1dVar.setSize(((v32) callback).K);
                q1dVar.e(((ArrayList) obj).get(i), 1, 0, null);
                break;
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                return i == -1000 ? new wb9(new tb((mz0) this.f, context)) : ((lc9) this.e).x(viewGroup, i);
            default:
                u32 u32Var = new u32(this, context);
                u32Var.b = false;
                return new wb9(u32Var);
        }
    }

    public kz0(mz0 mz0Var, lc9 lc9Var, Context context) {
        this.c = (byte) 0;
        this.f = mz0Var;
        this.e = lc9Var;
        this.d = context;
    }
}
