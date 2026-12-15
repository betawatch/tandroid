// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class jz9 implements l0a {
    public final /* synthetic */ lz9 a;

    public jz9(lz9 lz9Var) {
        this.a = lz9Var;
    }

    @Override // l0a
    public final void onRejoinRequested() {
        bm.f3(new du9(this, (byte) 7));
    }

    @Override // l0a
    public final void onStreamChannels(ArrayList arrayList) {
        bm.f3(new wy9(this, arrayList, (byte) 4));
    }
}
