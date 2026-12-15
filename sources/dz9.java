// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class dz9 implements l0a {
    public final /* synthetic */ ez9 a;

    public dz9(ez9 ez9Var) {
        this.a = ez9Var;
    }

    @Override // l0a
    public final void onRejoinRequested() {
        bm.f3(new du9(this, (byte) 6));
    }

    @Override // l0a
    public final void onStreamChannels(ArrayList arrayList) {
        bm.f3(new wy9(this, arrayList, (byte) 2));
    }
}
