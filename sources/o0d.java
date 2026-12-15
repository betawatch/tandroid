// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class o0d extends as7 {
    public final /* synthetic */ ViewGroup S1;
    public final /* synthetic */ View[] T1;
    public final /* synthetic */ Context U1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0d(Context context, ViewGroup viewGroup, cyb cybVar, ViewGroup viewGroup2, View[] viewArr, Context context2) {
        super(context, viewGroup, cybVar);
        this.S1 = viewGroup2;
        this.T1 = viewArr;
        this.U1 = context2;
    }

    @Override // as7, wz0
    public final void J0(float f) {
        super.J0(f);
        if (this.S1 instanceof htc) {
            this.q0.setBounds(0, (int) f, this.b.getWidth(), this.b.getHeight());
        }
    }

    @Override // wz0
    public final boolean P0() {
        return !(this.S1 instanceof htc);
    }

    @Override // as7
    public final int T0() {
        return gyb.u0(gyb.X5, this.H0);
    }

    @Override // as7, vy0, android.app.Dialog
    public final void show() {
        super.show();
        if (this.S1 instanceof htc) {
            View[] viewArr = this.T1;
            if (viewArr[0] == null) {
                oda odaVar = new oda(this, this.U1);
                viewArr[0] = odaVar;
                this.b.addView(odaVar, 0, l3f.e(-1, 50, 80));
            }
            this.b.setBackground(null);
            this.b.setPadding(0, 0, 0, 0);
            this.j1.setPadding(0, 0, 0, 0);
        }
    }
}
