// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class c8a implements e9a {
    public final /* synthetic */ e8a a;

    public c8a(e8a e8aVar) {
        this.a = e8aVar;
    }

    @Override // e9a
    public final void onRejoinRequested() {
        an.h3(new ay9(this, (byte) 13));
    }

    @Override // e9a
    public final void onStreamChannels(ArrayList arrayList) {
        an.h3(new wy9(this, arrayList, (byte) 19));
    }
}
