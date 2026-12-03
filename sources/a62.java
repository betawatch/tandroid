// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class a62 extends yg6 {
    public final /* synthetic */ byte E = 0;
    public final /* synthetic */ as7 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a62(wg6 wg6Var, Context context, stb stbVar, boolean z) {
        super(stbVar, context, false, z);
        this.F = wg6Var;
    }

    @Override // sc9
    public final void f() {
        byte b = this.E;
        as7 as7Var = this.F;
        switch (b) {
            case 0:
                d62 d62Var = (d62) as7Var;
                a62 a62Var = d62Var.i0;
                ira iraVar = d62Var.N;
                if (iraVar != null) {
                    iraVar.setShowSearchProgress(a62Var.w);
                }
                TextView textView = d62Var.M;
                if (textView != null) {
                    textView.setText(qf6.a0(null, null, 2131747883, a62Var.h));
                }
                super.f();
                break;
            default:
                wg6 wg6Var = (wg6) as7Var;
                ira iraVar2 = wg6Var.r;
                if (iraVar2 != null) {
                    iraVar2.setShowSearchProgress(wg6Var.T.w);
                }
                TextView textView2 = wg6Var.n;
                if (textView2 != null) {
                    textView2.setText(qf6.a0(null, null, 2131747883, wg6Var.T.h));
                }
                super.f();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a62(d62 d62Var, Context context, stb stbVar, boolean z) {
        super(stbVar, context, z, false);
        this.F = d62Var;
    }
}
