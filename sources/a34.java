// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class a34 extends g4d {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ b44 c;

    public a34(b44 b44Var, boolean z, Context context) {
        this.c = b44Var;
        this.a = z;
        this.b = context;
    }

    @Override // g4d
    public final void b(View view, int i, int i2) {
        l34 l34Var = (l34) view;
        if (this.a) {
            i = 1;
        }
        l34Var.a(i);
    }

    @Override // g4d
    public final View d(int i) {
        Context context = this.b;
        b44 b44Var = this.c;
        return i == 1 ? new k34(b44Var, context) : new q34(b44Var, context);
    }

    @Override // g4d
    public final int e() {
        return this.a ? 1 : 3;
    }

    @Override // g4d
    public final int h(int i) {
        return (i == 0 || i == 1) ? 0 : 1;
    }
}
