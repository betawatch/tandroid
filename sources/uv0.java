// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class uv0 extends r5d {
    public final vv0[] a = new vv0[3];
    public final /* synthetic */ Context b;
    public final /* synthetic */ xo9 c;
    public final /* synthetic */ wv0 d;

    public uv0(wv0 wv0Var, Context context, xo9 xo9Var) {
        this.d = wv0Var;
        this.b = context;
        this.c = xo9Var;
    }

    @Override // r5d
    public final void b(View view, int i, int i2) {
        this.c.L(view);
    }

    @Override // r5d
    public final View d(int i) {
        vv0[] vv0VarArr = this.a;
        if (vv0VarArr[i] == null) {
            vv0VarArr[i] = new vv0(this.d, this.b, i);
        }
        return vv0VarArr[i];
    }

    @Override // r5d
    public final int e() {
        return this.a.length;
    }

    @Override // r5d
    public final CharSequence g(int i) {
        return xo6.M0(i == 1 ? 2131744369 : i == 2 ? 2131744368 : 2131744370, null);
    }

    @Override // r5d
    public final int h(int i) {
        return i;
    }
}
