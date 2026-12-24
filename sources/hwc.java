// default package

import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hwc implements qh9, rh9 {
    public final /* synthetic */ nwc a;

    public /* synthetic */ hwc(nwc nwcVar) {
        this.a = nwcVar;
    }

    @Override // rh9
    public final boolean e(int i, View view) {
        wpc wpcVar = this.a.b;
        if (wpcVar == null) {
            return false;
        }
        return ((Boolean) wpcVar.i(Integer.valueOf(((lwc) view).a.a), view)).booleanValue();
    }

    @Override // qh9
    public final void f(float f, float f2, int i, View view) {
        nwc nwcVar = this.a;
        mwc mwcVar = nwcVar.E;
        if (mwcVar == null || mwcVar.b()) {
            lwc lwcVar = (lwc) view;
            if (i != nwcVar.G || nwcVar.E == null) {
                wpc wpcVar = nwcVar.m0;
                if (wpcVar == null || !((Boolean) wpcVar.i(Integer.valueOf(lwcVar.a.a), Integer.valueOf(i))).booleanValue()) {
                    nwcVar.f(lwcVar.a.a, i);
                }
            }
        }
    }

    @Override // qh9
    public final boolean v(View view) {
        return false;
    }

    @Override // qh9
    public final void s(View view, float f, float f2) {
    }
}
