// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qlc implements j99, k99 {
    public final /* synthetic */ wlc a;

    public /* synthetic */ qlc(wlc wlcVar) {
        this.a = wlcVar;
    }

    @Override // k99
    public final boolean d(int i, View view) {
        lfc lfcVar = this.a.b;
        if (lfcVar == null) {
            return false;
        }
        return ((Boolean) lfcVar.i(Integer.valueOf(((ulc) view).a.a), view)).booleanValue();
    }

    @Override // j99
    public final void h(float f, float f2, int i, View view) {
        wlc wlcVar = this.a;
        vlc vlcVar = wlcVar.E;
        if (vlcVar == null || vlcVar.b()) {
            ulc ulcVar = (ulc) view;
            if (i != wlcVar.G || wlcVar.E == null) {
                lfc lfcVar = wlcVar.m0;
                if (lfcVar == null || !((Boolean) lfcVar.i(Integer.valueOf(ulcVar.a.a), Integer.valueOf(i))).booleanValue()) {
                    wlcVar.e(ulcVar.a.a, i);
                }
            }
        }
    }

    @Override // j99
    public final boolean u(View view) {
        return false;
    }

    @Override // j99
    public final void r(View view, float f, float f2) {
    }
}
