// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class k0d extends xr7 {
    public final /* synthetic */ ViewGroup S1;
    public final /* synthetic */ View[] T1;
    public final /* synthetic */ Context U1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0d(Context context, ViewGroup viewGroup, yxb yxbVar, ViewGroup viewGroup2, View[] viewArr, Context context2) {
        super(context, viewGroup, yxbVar);
        this.S1 = viewGroup2;
        this.T1 = viewArr;
        this.U1 = context2;
    }

    @Override // xr7, wz0
    public final void J0(float f) {
        super.J0(f);
        if (this.S1 instanceof dtc) {
            this.q0.setBounds(0, (int) f, this.b.getWidth(), this.b.getHeight());
        }
    }

    @Override // wz0
    public final boolean P0() {
        return !(this.S1 instanceof dtc);
    }

    @Override // xr7
    public final int T0() {
        return cyb.u0(cyb.X5, this.H0);
    }

    @Override // xr7, vy0, android.app.Dialog
    public final void show() {
        super.show();
        if (this.S1 instanceof dtc) {
            View[] viewArr = this.T1;
            if (viewArr[0] == null) {
                lda ldaVar = new lda(this, this.U1);
                viewArr[0] = ldaVar;
                this.b.addView(ldaVar, 0, h3f.e(-1, 50, 80));
            }
            this.b.setBackground(null);
            this.b.setPadding(0, 0, 0, 0);
            this.j1.setPadding(0, 0, 0, 0);
        }
    }
}
