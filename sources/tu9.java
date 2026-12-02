// default package

import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class tu9 implements NativeInstance.PayloadCallback, NativeInstance.VideoSourcesCallback {
    public final /* synthetic */ xu9 a;

    public /* synthetic */ tu9(xu9 xu9Var) {
        this.a = xu9Var;
    }

    @Override // org.telegram.messenger.voip.NativeInstance.VideoSourcesCallback
    public final void run(long j, int[] iArr) {
        xu9 xu9Var = this.a;
        if (xu9Var.P == null) {
            return;
        }
        TL_phone.getGroupParticipants getgroupparticipants = new TL_phone.getGroupParticipants();
        getgroupparticipants.call = xu9Var.f;
        getgroupparticipants.offset = "";
        int i = 0;
        while (i < iArr.length) {
            i = nf4.g(iArr[i], i, 1, getgroupparticipants.sources);
        }
        ConnectionsManager.getInstance(xu9Var.e).sendRequest(getgroupparticipants, new zb7((Object) xu9Var, (Object) iArr, j, (byte) 15));
    }

    @Override // org.telegram.messenger.voip.NativeInstance.PayloadCallback
    public final void run(int i, String str) {
        this.a.s(i, str);
    }
}
