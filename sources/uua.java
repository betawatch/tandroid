// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uua implements fz3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ m28 c;
    public final /* synthetic */ View d;

    public /* synthetic */ uua(m28 m28Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = m28Var;
        this.d = view;
        this.b = iArr;
    }

    @Override // fz3
    public final void a(a8b a8bVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        m28 m28Var = this.c;
        switch (b) {
            case 0:
                ((bwa) m28Var).G0((ewa) view, iArr, f / 1000.0f);
                break;
            default:
                ((jva) m28Var).d.G0(view, iArr, f / 1000.0f);
                break;
        }
    }
}
