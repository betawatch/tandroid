// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class p6a implements x7a {
    public final /* synthetic */ q6a a;

    public p6a(q6a q6aVar) {
        this.a = q6aVar;
    }

    @Override // x7a
    public final void onRejoinRequested() {
        cm.f3(new w0a(this, (byte) 7));
    }

    @Override // x7a
    public final void onStreamChannels(ArrayList arrayList) {
        cm.f3(new ay9(this, arrayList, (byte) 15));
    }
}
