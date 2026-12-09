// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fla implements cv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ zu7 c;
    public final /* synthetic */ View d;

    public /* synthetic */ fla(zu7 zu7Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = zu7Var;
        this.d = view;
        this.b = iArr;
    }

    @Override // cv3
    public final void a(fya fyaVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        zu7 zu7Var = this.c;
        switch (b) {
            case 0:
                ((nma) zu7Var).F0((qma) view, iArr, f / 1000.0f);
                break;
            default:
                ((ula) zu7Var).d.F0(view, iArr, f / 1000.0f);
                break;
        }
    }
}
