// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s5d implements jo9, ko9 {
    public final /* synthetic */ y5d a;

    public /* synthetic */ s5d(y5d y5dVar) {
        this.a = y5dVar;
    }

    @Override // jo9
    public final boolean G(View view) {
        return false;
    }

    @Override // ko9
    public final boolean d(int i, View view) {
        eyc eycVar = this.a.b;
        if (eycVar == null) {
            return false;
        }
        return ((Boolean) eycVar.i(Integer.valueOf(((w5d) view).a.a), view)).booleanValue();
    }

    @Override // jo9
    public final void f(float f, float f2, int i, View view) {
        y5d y5dVar = this.a;
        x5d x5dVar = y5dVar.H;
        if (x5dVar == null || x5dVar.b()) {
            w5d w5dVar = (w5d) view;
            if (i != y5dVar.J || y5dVar.H == null) {
                eyc eycVar = y5dVar.p0;
                if (eycVar == null || !((Boolean) eycVar.i(Integer.valueOf(w5dVar.a.a), Integer.valueOf(i))).booleanValue()) {
                    y5dVar.f(w5dVar.a.a, i);
                }
            }
        }
    }

    @Override // jo9
    public final void x(View view, float f, float f2) {
    }
}
