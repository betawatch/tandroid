// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class kt0 extends pnc {
    public final lt0[] a = new lt0[3];
    public final /* synthetic */ Context b;
    public final /* synthetic */ yb9 c;
    public final /* synthetic */ mt0 d;

    public kt0(mt0 mt0Var, Context context, yb9 yb9Var) {
        this.d = mt0Var;
        this.b = context;
        this.c = yb9Var;
    }

    @Override // pnc
    public final void b(View view, int i, int i2) {
        this.c.L(view);
    }

    @Override // pnc
    public final View d(int i) {
        lt0[] lt0VarArr = this.a;
        if (lt0VarArr[i] == null) {
            lt0VarArr[i] = new lt0(this.d, this.b, i);
        }
        return lt0VarArr[i];
    }

    @Override // pnc
    public final int e() {
        return this.a.length;
    }

    @Override // pnc
    public final CharSequence g(int i) {
        return ve6.M0(i == 1 ? 2131744568 : i == 2 ? 2131744567 : 2131744569, null);
    }

    @Override // pnc
    public final int h(int i) {
        return i;
    }
}
