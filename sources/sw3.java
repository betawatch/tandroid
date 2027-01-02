// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class sw3 extends krf {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ sx3 c;

    public sw3(sx3 sx3Var, boolean z, Context context) {
        this.c = sx3Var;
        this.a = z;
        this.b = context;
    }

    @Override // krf
    public final void b(View view, int i, int i2) {
        cx3 cx3Var = (cx3) view;
        if (this.a) {
            i = 1;
        }
        cx3Var.a(i);
    }

    @Override // krf
    public final View d(int i) {
        Context context = this.b;
        sx3 sx3Var = this.c;
        return i == 1 ? new bx3(sx3Var, context) : new hx3(sx3Var, context);
    }

    @Override // krf
    public final int e() {
        return this.a ? 1 : 3;
    }

    @Override // krf
    public final int h(int i) {
        return (i == 0 || i == 1) ? 0 : 1;
    }
}
