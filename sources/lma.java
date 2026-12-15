// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lma implements qv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ nv7 c;
    public final /* synthetic */ View d;

    public /* synthetic */ lma(nv7 nv7Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = nv7Var;
        this.d = view;
        this.b = iArr;
    }

    @Override // qv3
    public final void a(mza mzaVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        nv7 nv7Var = this.c;
        switch (b) {
            case 0:
                ((tna) nv7Var).F0((wna) view, iArr, f / 1000.0f);
                break;
            default:
                ((ana) nv7Var).d.F0(view, iArr, f / 1000.0f);
                break;
        }
    }
}
