// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class kdd extends oz7 {
    public final /* synthetic */ ViewGroup V1;
    public final /* synthetic */ View[] W1;
    public final /* synthetic */ Context X1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kdd(Context context, ViewGroup viewGroup, h8c h8cVar, ViewGroup viewGroup2, View[] viewArr, Context context2) {
        super(context, viewGroup, h8cVar);
        this.V1 = viewGroup2;
        this.W1 = viewArr;
        this.X1 = context2;
    }

    @Override // oz7, k11
    public final void K0(float f) {
        super.K0(f);
        if (this.V1 instanceof z5d) {
            this.t0.setBounds(0, (int) f, this.b.getWidth(), this.b.getHeight());
        }
    }

    @Override // k11
    public final boolean Q0() {
        return !(this.V1 instanceof z5d);
    }

    @Override // oz7
    public final int U0() {
        return l8c.u0(l8c.X5, this.K0);
    }

    @Override // oz7, i01, android.app.Dialog
    public final void show() {
        super.show();
        if (this.V1 instanceof z5d) {
            View[] viewArr = this.W1;
            if (viewArr[0] == null) {
                ana anaVar = new ana(this, this.X1);
                viewArr[0] = anaVar;
                this.b.addView(anaVar, 0, mgf.e(-1, 50, 80));
            }
            this.b.setBackground(null);
            this.b.setPadding(0, 0, 0, 0);
            this.m1.setPadding(0, 0, 0, 0);
        }
    }
}
