// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qfa implements at3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ ap7 c;
    public final /* synthetic */ View d;

    public /* synthetic */ qfa(ap7 ap7Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = ap7Var;
        this.d = view;
        this.b = iArr;
    }

    @Override // at3
    public final void a(hsa hsaVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        ap7 ap7Var = this.c;
        switch (b) {
            case 0:
                ((xga) ap7Var).L0((aha) view, iArr, f / 1000.0f);
                break;
            default:
                ((fga) ap7Var).d.L0(view, iArr, f / 1000.0f);
                break;
        }
    }
}
