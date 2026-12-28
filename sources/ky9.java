// default package

import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ky9 implements NativeInstance.PayloadCallback, NativeInstance.VideoSourcesCallback {
    public final /* synthetic */ ny9 a;

    public /* synthetic */ ky9(ny9 ny9Var) {
        this.a = ny9Var;
    }

    @Override // org.telegram.messenger.voip.NativeInstance.VideoSourcesCallback
    public final void run(long j, int[] iArr) {
        ny9 ny9Var = this.a;
        if (ny9Var.S == null) {
            return;
        }
        e8e e8eVar = new e8e();
        e8eVar.call = ny9Var.f;
        e8eVar.offset = "";
        int i = 0;
        while (i < iArr.length) {
            i = ss6.g(iArr[i], i, 1, e8eVar.sources);
        }
        ConnectionsManager.getInstance(ny9Var.e).sendRequest(e8eVar, new xe7((Object) ny9Var, (Object) iArr, j, (byte) 15));
    }

    @Override // org.telegram.messenger.voip.NativeInstance.PayloadCallback
    public final void run(int i, String str) {
        this.a.s(i, str);
    }
}
