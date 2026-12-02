// default package

import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bia implements yt3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ kr7 c;
    public final /* synthetic */ View d;

    public /* synthetic */ bia(kr7 kr7Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = kr7Var;
        this.d = view;
        this.b = iArr;
    }

    @Override // yt3
    public final void a(uua uuaVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        kr7 kr7Var = this.c;
        switch (b) {
            case 0:
                ((jja) kr7Var).F0((mja) view, iArr, f / 1000.0f);
                break;
            default:
                ((ria) kr7Var).d.F0(view, iArr, f / 1000.0f);
                break;
        }
    }
}
