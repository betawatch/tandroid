// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qia implements su3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ zr7 c;
    public final /* synthetic */ View d;

    public /* synthetic */ qia(zr7 zr7Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = zr7Var;
        this.d = view;
        this.b = iArr;
    }

    @Override // su3
    public final void a(mva mvaVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        zr7 zr7Var = this.c;
        switch (b) {
            case 0:
                ((yja) zr7Var).F0((bka) view, iArr, f / 1000.0f);
                break;
            default:
                ((gja) zr7Var).d.F0(view, iArr, f / 1000.0f);
                break;
        }
    }
}
