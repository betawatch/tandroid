// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
