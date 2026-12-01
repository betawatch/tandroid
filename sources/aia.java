// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aia implements zt3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ jr7 c;
    public final /* synthetic */ View d;

    public /* synthetic */ aia(jr7 jr7Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = jr7Var;
        this.d = view;
        this.b = iArr;
    }

    @Override // zt3
    public final void a(tua tuaVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        jr7 jr7Var = this.c;
        switch (b) {
            case 0:
                ((ija) jr7Var).F0((lja) view, iArr, f / 1000.0f);
                break;
            default:
                ((qia) jr7Var).d.F0(view, iArr, f / 1000.0f);
                break;
        }
    }
}
