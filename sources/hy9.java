// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class hy9 implements jz9 {
    public final /* synthetic */ jy9 a;

    public hy9(jy9 jy9Var) {
        this.a = jy9Var;
    }

    @Override // jz9
    public final void onRejoinRequested() {
        bm.f3(new ku9(this, (byte) 5));
    }

    @Override // jz9
    public final void onStreamChannels(ArrayList arrayList) {
        bm.f3(new wx9(this, arrayList, (byte) 3));
    }
}
