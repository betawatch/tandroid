// default package

import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class u6a implements NativeInstance.PayloadCallback, NativeInstance.VideoSourcesCallback {
    public final /* synthetic */ y6a a;

    public /* synthetic */ u6a(y6a y6aVar) {
        this.a = y6aVar;
    }

    @Override // org.telegram.messenger.voip.NativeInstance.VideoSourcesCallback
    public final void run(long j, int[] iArr) {
        y6a y6aVar = this.a;
        if (y6aVar.S == null) {
            return;
        }
        wed wedVar = new wed();
        wedVar.call = y6aVar.f;
        wedVar.offset = "";
        int i = 0;
        while (i < iArr.length) {
            i = cz6.f(iArr[i], i, 1, wedVar.sources);
        }
        ConnectionsManager.getInstance(y6aVar.e).sendRequest(wedVar, new kl7((Object) y6aVar, (Object) iArr, j, (byte) 15));
    }

    @Override // org.telegram.messenger.voip.NativeInstance.PayloadCallback
    public final void run(int i, String str) {
        this.a.s(i, str);
    }
}
