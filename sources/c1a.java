// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class c1a implements e2a {
    public final /* synthetic */ e1a a;

    public c1a(e1a e1aVar) {
        this.a = e1aVar;
    }

    @Override // e2a
    public final void onRejoinRequested() {
        bm.g3(new gx9(this, (byte) 6));
    }

    @Override // e2a
    public final void onStreamChannels(ArrayList arrayList) {
        bm.g3(new ay9(this, arrayList, (byte) 9));
    }
}
