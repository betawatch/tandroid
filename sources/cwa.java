// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cwa implements mz3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ f38 c;
    public final /* synthetic */ View d;

    public /* synthetic */ cwa(f38 f38Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = f38Var;
        this.d = view;
        this.b = iArr;
    }

    @Override // mz3
    public final void a(g9b g9bVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        f38 f38Var = this.c;
        switch (b) {
            case 0:
                ((jxa) f38Var).G0((mxa) view, iArr, f / 1000.0f);
                break;
            default:
                ((rwa) f38Var).d.G0(view, iArr, f / 1000.0f);
                break;
        }
    }
}
