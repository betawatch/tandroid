// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class cve extends xy7 {
    public final /* synthetic */ ViewGroup V1;
    public final /* synthetic */ View[] W1;
    public final /* synthetic */ Context X1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cve(Context context, ViewGroup viewGroup, bqd bqdVar, ViewGroup viewGroup2, View[] viewArr, Context context2) {
        super(context, viewGroup, bqdVar);
        this.V1 = viewGroup2;
        this.W1 = viewArr;
        this.X1 = context2;
    }

    @Override // xy7, e11
    public final void K0(float f) {
        super.K0(f);
        if (this.V1 instanceof qne) {
            this.t0.setBounds(0, (int) f, this.b.getWidth(), this.b.getHeight());
        }
    }

    @Override // e11
    public final boolean Q0() {
        return !(this.V1 instanceof qne);
    }

    @Override // xy7
    public final int U0() {
        return fqd.u0(fqd.X5, this.K0);
    }

    @Override // xy7, d01, android.app.Dialog
    public final void show() {
        super.show();
        if (this.V1 instanceof qne) {
            View[] viewArr = this.W1;
            if (viewArr[0] == null) {
                sla slaVar = new sla(this, this.X1);
                viewArr[0] = slaVar;
                this.b.addView(slaVar, 0, hyg.e(-1, 50, 80));
            }
            this.b.setBackground(null);
            this.b.setPadding(0, 0, 0, 0);
            this.m1.setPadding(0, 0, 0, 0);
        }
    }
}
