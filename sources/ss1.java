// default package

import android.content.Context;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ss1 extends iw1 {
    public final /* synthetic */ cw1 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ss1(cw1 cw1Var, Context context, stb stbVar, mr1 mr1Var, jm0 jm0Var) {
        super(context, stbVar, mr1Var, jm0Var);
        this.N = cw1Var;
    }

    @Override // iw1, android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.N.Bd.s(3, i == 0, getMeasuredWidth() > 0);
    }
}
