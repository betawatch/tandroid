// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class dx3 extends plc {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ fy3 c;

    public dx3(fy3 fy3Var, boolean z, Context context) {
        this.c = fy3Var;
        this.a = z;
        this.b = context;
    }

    @Override // plc
    public final void b(View view, int i, int i2) {
        px3 px3Var = (px3) view;
        if (this.a) {
            i = 1;
        }
        px3Var.a(i);
    }

    @Override // plc
    public final View d(int i) {
        Context context = this.b;
        fy3 fy3Var = this.c;
        return i == 1 ? new ox3(fy3Var, context) : new ux3(fy3Var, context);
    }

    @Override // plc
    public final int e() {
        return this.a ? 1 : 3;
    }

    @Override // plc
    public final int h(int i) {
        return (i == 0 || i == 1) ? 0 : 1;
    }
}
