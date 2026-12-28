// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class dnf extends fs7 {
    public final /* synthetic */ ViewGroup V1;
    public final /* synthetic */ View[] W1;
    public final /* synthetic */ Context X1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dnf(Context context, ViewGroup viewGroup, wie wieVar, ViewGroup viewGroup2, View[] viewArr, Context context2) {
        super(context, viewGroup, wieVar);
        this.V1 = viewGroup2;
        this.W1 = viewArr;
        this.X1 = context2;
    }

    @Override // fs7, d01
    public final void K0(float f) {
        super.K0(f);
        if (this.V1 instanceof tff) {
            this.t0.setBounds(0, (int) f, this.b.getWidth(), this.b.getHeight());
        }
    }

    @Override // d01
    public final boolean Q0() {
        return !(this.V1 instanceof tff);
    }

    @Override // fs7
    public final int U0() {
        return aje.u0(aje.X5, this.K0);
    }

    @Override // fs7, dz0, android.app.Dialog
    public final void show() {
        super.show();
        if (this.V1 instanceof tff) {
            View[] viewArr = this.W1;
            if (viewArr[0] == null) {
                qca qcaVar = new qca(this, this.X1);
                viewArr[0] = qcaVar;
                this.b.addView(qcaVar, 0, nqh.e(-1, 50, 80));
            }
            this.b.setBackground(null);
            this.b.setPadding(0, 0, 0, 0);
            this.m1.setPadding(0, 0, 0, 0);
        }
    }
}
