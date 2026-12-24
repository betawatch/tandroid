// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class du0 extends gwc {
    public final eu0[] a = new eu0[3];
    public final /* synthetic */ Context b;
    public final /* synthetic */ ei9 c;
    public final /* synthetic */ fu0 d;

    public du0(fu0 fu0Var, Context context, ei9 ei9Var) {
        this.d = fu0Var;
        this.b = context;
        this.c = ei9Var;
    }

    @Override // gwc
    public final void b(View view, int i, int i2) {
        this.c.L(view);
    }

    @Override // gwc
    public final View d(int i) {
        eu0[] eu0VarArr = this.a;
        if (eu0VarArr[i] == null) {
            eu0VarArr[i] = new eu0(this.d, this.b, i);
        }
        return eu0VarArr[i];
    }

    @Override // gwc
    public final int e() {
        return this.a.length;
    }

    @Override // gwc
    public final CharSequence g(int i) {
        return wi6.M0(i == 1 ? 2131744400 : i == 2 ? 2131744399 : 2131744401, null);
    }

    @Override // gwc
    public final int h(int i) {
        return i;
    }
}
