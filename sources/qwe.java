// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class qwe extends lz7 {
    public final /* synthetic */ ViewGroup V1;
    public final /* synthetic */ View[] W1;
    public final /* synthetic */ Context X1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qwe(Context context, ViewGroup viewGroup, krd krdVar, ViewGroup viewGroup2, View[] viewArr, Context context2) {
        super(context, viewGroup, krdVar);
        this.V1 = viewGroup2;
        this.W1 = viewArr;
        this.X1 = context2;
    }

    @Override // lz7, e11
    public final void K0(float f) {
        super.K0(f);
        if (this.V1 instanceof fpe) {
            this.t0.setBounds(0, (int) f, this.b.getWidth(), this.b.getHeight());
        }
    }

    @Override // e11
    public final boolean Q0() {
        return !(this.V1 instanceof fpe);
    }

    @Override // lz7
    public final int U0() {
        return ord.u0(ord.X5, this.K0);
    }

    @Override // lz7, d01, android.app.Dialog
    public final void show() {
        super.show();
        if (this.V1 instanceof fpe) {
            View[] viewArr = this.W1;
            if (viewArr[0] == null) {
                sma smaVar = new sma(this, this.X1);
                viewArr[0] = smaVar;
                this.b.addView(smaVar, 0, tzg.e(-1, 50, 80));
            }
            this.b.setBackground(null);
            this.b.setPadding(0, 0, 0, 0);
            this.m1.setPadding(0, 0, 0, 0);
        }
    }
}
