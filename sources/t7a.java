// default package

import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class t7a implements NativeInstance.PayloadCallback, NativeInstance.VideoSourcesCallback {
    public final /* synthetic */ x7a a;

    public /* synthetic */ t7a(x7a x7aVar) {
        this.a = x7aVar;
    }

    @Override // org.telegram.messenger.voip.NativeInstance.VideoSourcesCallback
    public final void run(long j, int[] iArr) {
        x7a x7aVar = this.a;
        if (x7aVar.S == null) {
            return;
        }
        ggd ggdVar = new ggd();
        ggdVar.call = x7aVar.f;
        ggdVar.offset = "";
        int i = 0;
        while (i < iArr.length) {
            i = qz6.f(iArr[i], i, 1, ggdVar.sources);
        }
        ConnectionsManager.getInstance(x7aVar.e).sendRequest(ggdVar, new zl7((Object) x7aVar, (Object) iArr, j, (byte) 15));
    }

    @Override // org.telegram.messenger.voip.NativeInstance.PayloadCallback
    public final void run(int i, String str) {
        this.a.s(i, str);
    }
}
