// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class kt0 extends tnc {
    public final lt0[] a = new lt0[3];
    public final /* synthetic */ Context b;
    public final /* synthetic */ zb9 c;
    public final /* synthetic */ mt0 d;

    public kt0(mt0 mt0Var, Context context, zb9 zb9Var) {
        this.d = mt0Var;
        this.b = context;
        this.c = zb9Var;
    }

    @Override // tnc
    public final void b(View view, int i, int i2) {
        this.c.L(view);
    }

    @Override // tnc
    public final View d(int i) {
        lt0[] lt0VarArr = this.a;
        if (lt0VarArr[i] == null) {
            lt0VarArr[i] = new lt0(this.d, this.b, i);
        }
        return lt0VarArr[i];
    }

    @Override // tnc
    public final int e() {
        return this.a.length;
    }

    @Override // tnc
    public final CharSequence g(int i) {
        return ue6.M0(i == 1 ? 2131744563 : i == 2 ? 2131744562 : 2131744564, null);
    }

    @Override // tnc
    public final int h(int i) {
        return i;
    }
}
