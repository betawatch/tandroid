// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jne implements en9, fn9 {
    public final /* synthetic */ pne a;

    public /* synthetic */ jne(pne pneVar) {
        this.a = pneVar;
    }

    @Override // en9
    public final void d(float f, float f2, int i, View view) {
        pne pneVar = this.a;
        one oneVar = pneVar.H;
        if (oneVar == null || oneVar.b()) {
            nne nneVar = (nne) view;
            if (i != pneVar.J || pneVar.H == null) {
                yfe yfeVar = pneVar.p0;
                if (yfeVar == null || !((Boolean) yfeVar.h(Integer.valueOf(nneVar.a.a), Integer.valueOf(i))).booleanValue()) {
                    pneVar.f(nneVar.a.a, i);
                }
            }
        }
    }

    @Override // fn9
    public final boolean e(int i, View view) {
        yfe yfeVar = this.a.b;
        if (yfeVar == null) {
            return false;
        }
        return ((Boolean) yfeVar.h(Integer.valueOf(((nne) view).a.a), view)).booleanValue();
    }

    @Override // en9
    public final boolean u(View view) {
        return false;
    }

    @Override // en9
    public final void q(View view, float f, float f2) {
    }
}
