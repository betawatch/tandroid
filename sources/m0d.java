// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class m0d extends yr7 {
    public final /* synthetic */ ViewGroup S1;
    public final /* synthetic */ View[] T1;
    public final /* synthetic */ Context U1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0d(Context context, ViewGroup viewGroup, ayb aybVar, ViewGroup viewGroup2, View[] viewArr, Context context2) {
        super(context, viewGroup, aybVar);
        this.S1 = viewGroup2;
        this.T1 = viewArr;
        this.U1 = context2;
    }

    @Override // yr7, wz0
    public final void J0(float f) {
        super.J0(f);
        if (this.S1 instanceof ftc) {
            this.q0.setBounds(0, (int) f, this.b.getWidth(), this.b.getHeight());
        }
    }

    @Override // wz0
    public final boolean P0() {
        return !(this.S1 instanceof ftc);
    }

    @Override // yr7
    public final int T0() {
        return eyb.u0(eyb.X5, this.H0);
    }

    @Override // yr7, vy0, android.app.Dialog
    public final void show() {
        super.show();
        if (this.S1 instanceof ftc) {
            View[] viewArr = this.T1;
            if (viewArr[0] == null) {
                mda mdaVar = new mda(this, this.U1);
                viewArr[0] = mdaVar;
                this.b.addView(mdaVar, 0, j3f.e(-1, 50, 80));
            }
            this.b.setBackground(null);
            this.b.setPadding(0, 0, 0, 0);
            this.j1.setPadding(0, 0, 0, 0);
        }
    }
}
