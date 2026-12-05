// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class dy3 extends dqc {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ ez3 c;

    public dy3(ez3 ez3Var, boolean z, Context context) {
        this.c = ez3Var;
        this.a = z;
        this.b = context;
    }

    @Override // dqc
    public final void b(View view, int i, int i2) {
        oy3 oy3Var = (oy3) view;
        if (this.a) {
            i = 1;
        }
        oy3Var.a(i);
    }

    @Override // dqc
    public final View d(int i) {
        Context context = this.b;
        ez3 ez3Var = this.c;
        return i == 1 ? new ny3(ez3Var, context) : new ty3(ez3Var, context);
    }

    @Override // dqc
    public final int e() {
        return this.a ? 1 : 3;
    }

    @Override // dqc
    public final int h(int i) {
        return (i == 0 || i == 1) ? 0 : 1;
    }
}
