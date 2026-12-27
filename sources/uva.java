// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uva implements gz3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ a38 c;
    public final /* synthetic */ View d;

    public /* synthetic */ uva(a38 a38Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = a38Var;
        this.d = view;
        this.b = iArr;
    }

    @Override // gz3
    public final void a(z8b z8bVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        a38 a38Var = this.c;
        switch (b) {
            case 0:
                ((bxa) a38Var).G0((exa) view, iArr, f / 1000.0f);
                break;
            default:
                ((jwa) a38Var).d.G0(view, iArr, f / 1000.0f);
                break;
        }
    }
}
