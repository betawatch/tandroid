// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class bz9 implements j0a {
    public final /* synthetic */ cz9 a;

    public bz9(cz9 cz9Var) {
        this.a = cz9Var;
    }

    @Override // j0a
    public final void onRejoinRequested() {
        bm.f3(new jv9(this, (byte) 5));
    }

    @Override // j0a
    public final void onStreamChannels(ArrayList arrayList) {
        bm.f3(new uy9(this, arrayList, (byte) 2));
    }
}
