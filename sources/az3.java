// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class az3 extends gwc {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ b04 c;

    public az3(b04 b04Var, boolean z, Context context) {
        this.c = b04Var;
        this.a = z;
        this.b = context;
    }

    @Override // gwc
    public final void b(View view, int i, int i2) {
        kz3 kz3Var = (kz3) view;
        if (this.a) {
            i = 1;
        }
        kz3Var.a(i);
    }

    @Override // gwc
    public final View d(int i) {
        Context context = this.b;
        b04 b04Var = this.c;
        return i == 1 ? new jz3(b04Var, context) : new qz3(b04Var, context);
    }

    @Override // gwc
    public final int e() {
        return this.a ? 1 : 3;
    }

    @Override // gwc
    public final int h(int i) {
        return (i == 0 || i == 1) ? 0 : 1;
    }
}
