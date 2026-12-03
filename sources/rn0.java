// default package

import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rn0 implements nd, lw7, c25 {
    public final /* synthetic */ ly0 a;

    public /* synthetic */ rn0(ly0 ly0Var) {
        this.a = ly0Var;
    }

    @Override // c25
    public final int g() {
        return wtb.v0(wtb.h5, this.a.H0);
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        this.a.dismiss();
        l05.a1(false, null);
    }

    @Override // lw7
    public final d9d p0(View view, d9d d9dVar) {
        return this.a.V(d9dVar);
    }
}
