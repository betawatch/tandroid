// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qnc implements ib9, jb9 {
    public final /* synthetic */ wnc a;

    public /* synthetic */ qnc(wnc wncVar) {
        this.a = wncVar;
    }

    @Override // jb9
    public final boolean c(int i, View view) {
        mhc mhcVar = this.a.b;
        if (mhcVar == null) {
            return false;
        }
        return ((Boolean) mhcVar.g(Integer.valueOf(((unc) view).a.a), view)).booleanValue();
    }

    @Override // ib9
    public final boolean f0(View view) {
        return false;
    }

    @Override // ib9
    public final void h(float f, float f2, int i, View view) {
        wnc wncVar = this.a;
        vnc vncVar = wncVar.E;
        if (vncVar == null || vncVar.b()) {
            unc uncVar = (unc) view;
            if (i != wncVar.G || wncVar.E == null) {
                mhc mhcVar = wncVar.m0;
                if (mhcVar == null || !((Boolean) mhcVar.g(Integer.valueOf(uncVar.a.a), Integer.valueOf(i))).booleanValue()) {
                    wncVar.e(uncVar.a.a, i);
                }
            }
        }
    }

    @Override // ib9
    public final void H(View view, float f, float f2) {
    }
}
