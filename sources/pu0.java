// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class pu0 extends lff {
    public final qu0[] a = new qu0[3];
    public final /* synthetic */ Context b;
    public final /* synthetic */ mf9 c;
    public final /* synthetic */ ru0 d;

    public pu0(ru0 ru0Var, Context context, mf9 mf9Var) {
        this.d = ru0Var;
        this.b = context;
        this.c = mf9Var;
    }

    @Override // lff
    public final void b(View view, int i, int i2) {
        this.c.L(view);
    }

    @Override // lff
    public final View d(int i) {
        qu0[] qu0VarArr = this.a;
        if (qu0VarArr[i] == null) {
            qu0VarArr[i] = new qu0(this.d, this.b, i);
        }
        return qu0VarArr[i];
    }

    @Override // lff
    public final int e() {
        return this.a.length;
    }

    @Override // lff
    public final CharSequence g(int i) {
        return ki6.M0(i == 1 ? 2131744372 : i == 2 ? 2131744371 : 2131744373, null);
    }

    @Override // lff
    public final int h(int i) {
        return i;
    }
}
