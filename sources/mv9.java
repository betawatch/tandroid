// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class mv9 implements vw9 {
    public final /* synthetic */ nv9 a;

    public mv9(nv9 nv9Var) {
        this.a = nv9Var;
    }

    @Override // vw9
    public final void onRejoinRequested() {
        pl.e3(new n99(this, (byte) 24));
    }

    @Override // vw9
    public final void onStreamChannels(ArrayList arrayList) {
        pl.e3(new zo9(this, arrayList, (byte) 13));
    }
}
