// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class jjf implements rg9, sg9 {
    public final /* synthetic */ pjf a;

    public /* synthetic */ jjf(pjf pjfVar) {
        this.a = pjfVar;
    }

    @Override // rg9
    public final void e(float f, float f2, int i, View view) {
        pjf pjfVar = this.a;
        ojf ojfVar = pjfVar.H;
        if (ojfVar == null || ojfVar.c()) {
            njf njfVar = (njf) view;
            if (i != pjfVar.J || pjfVar.H == null) {
                obf obfVar = pjfVar.p0;
                if (obfVar == null || !((Boolean) obfVar.h(Integer.valueOf(njfVar.a.a), Integer.valueOf(i))).booleanValue()) {
                    pjfVar.f(njfVar.a.a, i);
                }
            }
        }
    }

    @Override // sg9
    public final boolean f(int i, View view) {
        obf obfVar = this.a.b;
        if (obfVar == null) {
            return false;
        }
        return ((Boolean) obfVar.h(Integer.valueOf(((njf) view).a.a), view)).booleanValue();
    }

    @Override // rg9
    public final boolean z(View view) {
        return false;
    }

    @Override // rg9
    public final void r(View view, float f, float f2) {
    }
}
