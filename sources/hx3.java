// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class hx3 extends tnc {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ iy3 c;

    public hx3(iy3 iy3Var, boolean z, Context context) {
        this.c = iy3Var;
        this.a = z;
        this.b = context;
    }

    @Override // tnc
    public final void b(View view, int i, int i2) {
        sx3 sx3Var = (sx3) view;
        if (this.a) {
            i = 1;
        }
        sx3Var.a(i);
    }

    @Override // tnc
    public final View d(int i) {
        Context context = this.b;
        iy3 iy3Var = this.c;
        return i == 1 ? new rx3(iy3Var, context) : new xx3(iy3Var, context);
    }

    @Override // tnc
    public final int e() {
        return this.a ? 1 : 3;
    }

    @Override // tnc
    public final int h(int i) {
        return (i == 0 || i == 1) ? 0 : 1;
    }
}
