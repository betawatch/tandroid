// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oma implements rv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ qv7 c;
    public final /* synthetic */ View d;

    public /* synthetic */ oma(qv7 qv7Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = qv7Var;
        this.d = view;
        this.b = iArr;
    }

    @Override // rv3
    public final void a(pza pzaVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        qv7 qv7Var = this.c;
        switch (b) {
            case 0:
                ((wna) qv7Var).F0((zna) view, iArr, f / 1000.0f);
                break;
            default:
                ((dna) qv7Var).d.F0(view, iArr, f / 1000.0f);
                break;
        }
    }
}
