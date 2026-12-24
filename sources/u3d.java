// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class u3d extends ct7 {
    public final /* synthetic */ ViewGroup S1;
    public final /* synthetic */ View[] T1;
    public final /* synthetic */ Context U1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u3d(Context context, ViewGroup viewGroup, k0c k0cVar, ViewGroup viewGroup2, View[] viewArr, Context context2) {
        super(context, viewGroup, k0cVar);
        this.S1 = viewGroup2;
        this.T1 = viewArr;
        this.U1 = context2;
    }

    @Override // ct7, sz0
    public final void K0(float f) {
        super.K0(f);
        if (this.S1 instanceof owc) {
            this.q0.setBounds(0, (int) f, this.b.getWidth(), this.b.getHeight());
        }
    }

    @Override // sz0
    public final boolean Q0() {
        return !(this.S1 instanceof owc);
    }

    @Override // ct7
    public final int U0() {
        return p0c.u0(p0c.X5, this.H0);
    }

    @Override // ct7, ry0, android.app.Dialog
    public final void show() {
        super.show();
        if (this.S1 instanceof owc) {
            View[] viewArr = this.T1;
            if (viewArr[0] == null) {
                kfa kfaVar = new kfa(this, this.U1);
                viewArr[0] = kfaVar;
                this.b.addView(kfaVar, 0, n6f.e(-1, 50, 80));
            }
            this.b.setBackground(null);
            this.b.setPadding(0, 0, 0, 0);
            this.j1.setPadding(0, 0, 0, 0);
        }
    }
}
