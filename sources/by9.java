// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class by9 implements jz9 {
    public final /* synthetic */ cy9 a;

    public by9(cy9 cy9Var) {
        this.a = cy9Var;
    }

    @Override // jz9
    public final void onRejoinRequested() {
        bm.f3(new ku9(this, (byte) 4));
    }

    @Override // jz9
    public final void onStreamChannels(ArrayList arrayList) {
        bm.f3(new wx9(this, arrayList, (byte) 1));
    }
}
