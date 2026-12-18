// default package

import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class m6a implements NativeInstance.PayloadCallback, NativeInstance.VideoSourcesCallback {
    public final /* synthetic */ q6a a;

    public /* synthetic */ m6a(q6a q6aVar) {
        this.a = q6aVar;
    }

    @Override // org.telegram.messenger.voip.NativeInstance.VideoSourcesCallback
    public final void run(long j, int[] iArr) {
        q6a q6aVar = this.a;
        if (q6aVar.S == null) {
            return;
        }
        TL_phone.getGroupParticipants getgroupparticipants = new TL_phone.getGroupParticipants();
        getgroupparticipants.call = q6aVar.f;
        getgroupparticipants.offset = "";
        int i = 0;
        while (i < iArr.length) {
            i = ny6.e(iArr[i], i, 1, getgroupparticipants.sources);
        }
        ConnectionsManager.getInstance(q6aVar.e).sendRequest(getgroupparticipants, new vk7((Object) q6aVar, (Object) iArr, j, (byte) 15));
    }

    @Override // org.telegram.messenger.voip.NativeInstance.PayloadCallback
    public final void run(int i, String str) {
        this.a.s(i, str);
    }
}
