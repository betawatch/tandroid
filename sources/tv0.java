// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class tv0 extends g4d {
    public final uv0[] a = new uv0[3];
    public final /* synthetic */ Context b;
    public final /* synthetic */ xn9 c;
    public final /* synthetic */ vv0 d;

    public tv0(vv0 vv0Var, Context context, xn9 xn9Var) {
        this.d = vv0Var;
        this.b = context;
        this.c = xn9Var;
    }

    @Override // g4d
    public final void b(View view, int i, int i2) {
        this.c.L(view);
    }

    @Override // g4d
    public final View d(int i) {
        uv0[] uv0VarArr = this.a;
        if (uv0VarArr[i] == null) {
            uv0VarArr[i] = new uv0(this.d, this.b, i);
        }
        return uv0VarArr[i];
    }

    @Override // g4d
    public final int e() {
        return this.a.length;
    }

    @Override // g4d
    public final CharSequence g(int i) {
        return uo6.M0(i == 1 ? 2131744372 : i == 2 ? 2131744371 : 2131744373, null);
    }

    @Override // g4d
    public final int h(int i) {
        return i;
    }
}
