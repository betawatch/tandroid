// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
