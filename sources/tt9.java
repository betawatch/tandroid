// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class tt9 implements dv9 {
    public final /* synthetic */ ut9 a;

    public tt9(ut9 ut9Var) {
        this.a = ut9Var;
    }

    @Override // dv9
    public final void onRejoinRequested() {
        hl.d3(new j99(this, (byte) 20));
    }

    @Override // dv9
    public final void onStreamChannels(ArrayList arrayList) {
        hl.d3(new fp9(this, arrayList, (byte) 12));
    }
}
