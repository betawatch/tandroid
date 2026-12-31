// default package

import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class fu9 implements NativeInstance.PayloadCallback, NativeInstance.VideoSourcesCallback {
    public final /* synthetic */ iu9 a;

    public /* synthetic */ fu9(iu9 iu9Var) {
        this.a = iu9Var;
    }

    @Override // org.telegram.messenger.voip.NativeInstance.VideoSourcesCallback
    public final void run(long j, int[] iArr) {
        iu9 iu9Var = this.a;
        if (iu9Var.S == null) {
            return;
        }
        cke ckeVar = new cke();
        ckeVar.call = iu9Var.f;
        ckeVar.offset = "";
        int i = 0;
        while (i < iArr.length) {
            i = zo6.h(iArr[i], i, 1, ckeVar.sources);
        }
        ConnectionsManager.getInstance(iu9Var.e).sendRequest(ckeVar, new ec7((Object) iu9Var, (Object) iArr, j, (byte) 15));
    }

    @Override // org.telegram.messenger.voip.NativeInstance.PayloadCallback
    public final void run(int i, String str) {
        this.a.s(i, str);
    }
}
