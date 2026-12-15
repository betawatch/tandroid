// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class hz9 implements j0a {
    public final /* synthetic */ jz9 a;

    public hz9(jz9 jz9Var) {
        this.a = jz9Var;
    }

    @Override // j0a
    public final void onRejoinRequested() {
        bm.f3(new jv9(this, (byte) 6));
    }

    @Override // j0a
    public final void onStreamChannels(ArrayList arrayList) {
        bm.f3(new uy9(this, arrayList, (byte) 4));
    }
}
