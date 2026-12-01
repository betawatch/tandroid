// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class evc extends wo7 {
    public final /* synthetic */ ViewGroup S1;
    public final /* synthetic */ View[] T1;
    public final /* synthetic */ Context U1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public evc(Context context, ViewGroup viewGroup, ysb ysbVar, ViewGroup viewGroup2, View[] viewArr, Context context2) {
        super(context, viewGroup, ysbVar);
        this.S1 = viewGroup2;
        this.T1 = viewArr;
        this.U1 = context2;
    }

    @Override // wo7, zy0
    public final void J0(float f) {
        super.J0(f);
        if (this.S1 instanceof xnc) {
            this.q0.setBounds(0, (int) f, this.b.getWidth(), this.b.getHeight());
        }
    }

    @Override // zy0
    public final boolean P0() {
        return !(this.S1 instanceof xnc);
    }

    @Override // wo7
    public final int T0() {
        return ctb.v0(ctb.d6, this.H0);
    }

    @Override // wo7, yx0, android.app.Dialog
    public final void show() {
        super.show();
        if (this.S1 instanceof xnc) {
            View[] viewArr = this.T1;
            if (viewArr[0] == null) {
                i9a i9aVar = new i9a(this, this.U1);
                viewArr[0] = i9aVar;
                this.b.addView(i9aVar, 0, uxe.e(-1, 50, 80));
            }
            this.b.setBackground(null);
            this.b.setPadding(0, 0, 0, 0);
            this.j1.setPadding(0, 0, 0, 0);
        }
    }
}
