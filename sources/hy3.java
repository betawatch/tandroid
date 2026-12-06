// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class hy3 extends kqc {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ iz3 c;

    public hy3(iz3 iz3Var, boolean z, Context context) {
        this.c = iz3Var;
        this.a = z;
        this.b = context;
    }

    @Override // kqc
    public final void b(View view, int i, int i2) {
        sy3 sy3Var = (sy3) view;
        if (this.a) {
            i = 1;
        }
        sy3Var.a(i);
    }

    @Override // kqc
    public final View d(int i) {
        Context context = this.b;
        iz3 iz3Var = this.c;
        return i == 1 ? new ry3(iz3Var, context) : new xy3(iz3Var, context);
    }

    @Override // kqc
    public final int e() {
        return this.a ? 1 : 3;
    }

    @Override // kqc
    public final int h(int i) {
        return (i == 0 || i == 1) ? 0 : 1;
    }
}
