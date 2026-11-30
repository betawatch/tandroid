// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class flc implements a99, b99 {
    public final /* synthetic */ llc a;

    public /* synthetic */ flc(llc llcVar) {
        this.a = llcVar;
    }

    @Override // a99
    public final boolean C(View view) {
        return false;
    }

    @Override // a99
    public final void d(float f, float f2, int i, View view) {
        llc llcVar = this.a;
        klc klcVar = llcVar.E;
        if (klcVar == null || klcVar.b()) {
            jlc jlcVar = (jlc) view;
            if (i != llcVar.G || llcVar.E == null) {
                afc afcVar = llcVar.m0;
                if (afcVar == null || !((Boolean) afcVar.h(Integer.valueOf(jlcVar.a.a), Integer.valueOf(i))).booleanValue()) {
                    llcVar.e(jlcVar.a.a, i);
                }
            }
        }
    }

    @Override // b99
    public final boolean e(int i, View view) {
        afc afcVar = this.a.b;
        if (afcVar == null) {
            return false;
        }
        return ((Boolean) afcVar.h(Integer.valueOf(((jlc) view).a.a), view)).booleanValue();
    }

    @Override // a99
    public final void u(View view, float f, float f2) {
    }
}
