// default package

import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mma implements rv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ ov7 c;
    public final /* synthetic */ View d;

    public /* synthetic */ mma(ov7 ov7Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = ov7Var;
        this.d = view;
        this.b = iArr;
    }

    @Override // rv3
    public final void a(nza nzaVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        ov7 ov7Var = this.c;
        switch (b) {
            case 0:
                ((una) ov7Var).F0((xna) view, iArr, f / 1000.0f);
                break;
            default:
                ((bna) ov7Var).d.F0(view, iArr, f / 1000.0f);
                break;
        }
    }
}
