// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tn0 implements fe, st7, l05 {
    public final /* synthetic */ my0 a;

    public /* synthetic */ tn0(my0 my0Var) {
        this.a = my0Var;
    }

    @Override // st7
    public final t5d R(View view, t5d t5dVar) {
        return this.a.Z(t5dVar);
    }

    @Override // l05
    public final int i() {
        return brb.v0(brb.h5, this.a.J0);
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        this.a.dismiss();
        uy4.g1(false, null);
    }
}
