// default package

import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class d0a implements NativeInstance.PayloadCallback, NativeInstance.VideoSourcesCallback {
    public final /* synthetic */ g0a a;

    public /* synthetic */ d0a(g0a g0aVar) {
        this.a = g0aVar;
    }

    @Override // org.telegram.messenger.voip.NativeInstance.VideoSourcesCallback
    public final void run(long j, int[] iArr) {
        g0a g0aVar = this.a;
        if (g0aVar.S == null) {
            return;
        }
        bbe bbeVar = new bbe();
        bbeVar.call = g0aVar.f;
        bbeVar.offset = "";
        int i = 0;
        while (i < iArr.length) {
            i = zt6.g(iArr[i], i, 1, bbeVar.sources);
        }
        ConnectionsManager.getInstance(g0aVar.e).sendRequest(bbeVar, new eg7((Object) g0aVar, (Object) iArr, j, (byte) 15));
    }

    @Override // org.telegram.messenger.voip.NativeInstance.PayloadCallback
    public final void run(int i, String str) {
        this.a.s(i, str);
    }
}
