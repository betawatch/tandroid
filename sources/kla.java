// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kla implements fw3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ uv7 c;
    public final /* synthetic */ View d;

    public /* synthetic */ kla(uv7 uv7Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = uv7Var;
        this.d = view;
        this.b = iArr;
    }

    @Override // fw3
    public final void a(xxa xxaVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        uv7 uv7Var = this.c;
        switch (b) {
            case 0:
                ((rma) uv7Var).G0((uma) view, iArr, f / 1000.0f);
                break;
            default:
                ((zla) uv7Var).d.G0(view, iArr, f / 1000.0f);
                break;
        }
    }
}
