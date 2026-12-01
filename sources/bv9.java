// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class bv9 implements fw9 {
    public final /* synthetic */ dv9 a;

    public bv9(dv9 dv9Var) {
        this.a = dv9Var;
    }

    @Override // fw9
    public final void onRejoinRequested() {
        gl.d3(new ba9(this, (byte) 23));
    }

    @Override // fw9
    public final void onStreamChannels(ArrayList arrayList) {
        gl.d3(new iq9(this, arrayList, (byte) 14));
    }
}
