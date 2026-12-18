// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mua implements ey3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ r18 c;
    public final /* synthetic */ View d;

    public /* synthetic */ mua(r18 r18Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = r18Var;
        this.d = view;
        this.b = iArr;
    }

    @Override // ey3
    public final void a(j7b j7bVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        r18 r18Var = this.c;
        switch (b) {
            case 0:
                ((tva) r18Var).F0((xva) view, iArr, f / 1000.0f);
                break;
            default:
                ((bva) r18Var).d.F0(view, iArr, f / 1000.0f);
                break;
        }
    }
}
