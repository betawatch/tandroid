// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class qyc extends lr7 {
    public final /* synthetic */ ViewGroup S1;
    public final /* synthetic */ View[] T1;
    public final /* synthetic */ Context U1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qyc(Context context, ViewGroup viewGroup, iwb iwbVar, ViewGroup viewGroup2, View[] viewArr, Context context2) {
        super(context, viewGroup, iwbVar);
        this.S1 = viewGroup2;
        this.T1 = viewArr;
        this.U1 = context2;
    }

    @Override // lr7, wz0
    public final void J0(float f) {
        super.J0(f);
        if (this.S1 instanceof mrc) {
            this.q0.setBounds(0, (int) f, this.b.getWidth(), this.b.getHeight());
        }
    }

    @Override // wz0
    public final boolean P0() {
        return !(this.S1 instanceof mrc);
    }

    @Override // lr7
    public final int T0() {
        return nwb.w0(nwb.d6, this.H0);
    }

    @Override // lr7, vy0, android.app.Dialog
    public final void show() {
        super.show();
        if (this.S1 instanceof mrc) {
            View[] viewArr = this.T1;
            if (viewArr[0] == null) {
                lca lcaVar = new lca(this, this.U1);
                viewArr[0] = lcaVar;
                this.b.addView(lcaVar, 0, k1f.e(-1, 50, 80));
            }
            this.b.setBackground(null);
            this.b.setPadding(0, 0, 0, 0);
            this.j1.setPadding(0, 0, 0, 0);
        }
    }
}
