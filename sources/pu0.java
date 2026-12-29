// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class pu0 extends ijf {
    public final qu0[] a = new qu0[3];
    public final /* synthetic */ Context b;
    public final /* synthetic */ eh9 c;
    public final /* synthetic */ ru0 d;

    public pu0(ru0 ru0Var, Context context, eh9 eh9Var) {
        this.d = ru0Var;
        this.b = context;
        this.c = eh9Var;
    }

    @Override // ijf
    public final void b(View view, int i, int i2) {
        this.c.L(view);
    }

    @Override // ijf
    public final View d(int i) {
        qu0[] qu0VarArr = this.a;
        if (qu0VarArr[i] == null) {
            qu0VarArr[i] = new qu0(this.d, this.b, i);
        }
        return qu0VarArr[i];
    }

    @Override // ijf
    public final int e() {
        return this.a.length;
    }

    @Override // ijf
    public final CharSequence g(int i) {
        return fj6.M0(i == 1 ? 2131744339 : i == 2 ? 2131744338 : 2131744340, null);
    }

    @Override // ijf
    public final int h(int i) {
        return i;
    }
}
