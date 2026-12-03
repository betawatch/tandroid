// default package

import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class poc implements bc9, cc9 {
    public final /* synthetic */ voc a;

    public /* synthetic */ poc(voc vocVar) {
        this.a = vocVar;
    }

    @Override // cc9
    public final boolean c(int i, View view) {
        kic kicVar = this.a.b;
        if (kicVar == null) {
            return false;
        }
        return ((Boolean) kicVar.g(Integer.valueOf(((toc) view).a.a), view)).booleanValue();
    }

    @Override // bc9
    public final boolean f0(View view) {
        return false;
    }

    @Override // bc9
    public final void h(float f, float f2, int i, View view) {
        voc vocVar = this.a;
        uoc uocVar = vocVar.E;
        if (uocVar == null || uocVar.b()) {
            toc tocVar = (toc) view;
            if (i != vocVar.G || vocVar.E == null) {
                kic kicVar = vocVar.m0;
                if (kicVar == null || !((Boolean) kicVar.g(Integer.valueOf(tocVar.a.a), Integer.valueOf(i))).booleanValue()) {
                    vocVar.e(tocVar.a.a, i);
                }
            }
        }
    }

    @Override // bc9
    public final void J(View view, float f, float f2) {
    }
}
