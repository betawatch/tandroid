// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class f62 extends ri6 {
    public final /* synthetic */ byte E = 0;
    public final /* synthetic */ nu7 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f62(pi6 pi6Var, Context context, ewb ewbVar, boolean z) {
        super(ewbVar, context, false, z);
        this.F = pi6Var;
    }

    @Override // df9
    public final void f() {
        byte b = this.E;
        nu7 nu7Var = this.F;
        switch (b) {
            case 0:
                i62 i62Var = (i62) nu7Var;
                f62 f62Var = i62Var.i0;
                xta xtaVar = i62Var.N;
                if (xtaVar != null) {
                    xtaVar.setShowSearchProgress(f62Var.w);
                }
                TextView textView = i62Var.M;
                if (textView != null) {
                    textView.setText(jh6.a0(null, null, 2131747827, f62Var.h));
                }
                super.f();
                break;
            default:
                pi6 pi6Var = (pi6) nu7Var;
                xta xtaVar2 = pi6Var.r;
                if (xtaVar2 != null) {
                    xtaVar2.setShowSearchProgress(pi6Var.T.w);
                }
                TextView textView2 = pi6Var.n;
                if (textView2 != null) {
                    textView2.setText(jh6.a0(null, null, 2131747827, pi6Var.T.h));
                }
                super.f();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f62(i62 i62Var, Context context, ewb ewbVar, boolean z) {
        super(ewbVar, context, z, false);
        this.F = i62Var;
    }
}
