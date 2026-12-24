// default package

import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_phone_getGroupParticipants;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class a8a implements NativeInstance.PayloadCallback, NativeInstance.VideoSourcesCallback {
    public final /* synthetic */ e8a a;

    public /* synthetic */ a8a(e8a e8aVar) {
        this.a = e8aVar;
    }

    @Override // org.telegram.messenger.voip.NativeInstance.VideoSourcesCallback
    public final void run(long j, int[] iArr) {
        e8a e8aVar = this.a;
        if (e8aVar.S == null) {
            return;
        }
        TLMethod_phone_getGroupParticipants tLMethod_phone_getGroupParticipants = new TLMethod_phone_getGroupParticipants();
        tLMethod_phone_getGroupParticipants.call = e8aVar.f;
        tLMethod_phone_getGroupParticipants.offset = "";
        int i = 0;
        while (i < iArr.length) {
            i = yz6.e(iArr[i], i, 1, tLMethod_phone_getGroupParticipants.sources);
        }
        ConnectionsManager.getInstance(e8aVar.e).sendRequest(tLMethod_phone_getGroupParticipants, new im7((Object) e8aVar, (Object) iArr, j, (byte) 15));
    }

    @Override // org.telegram.messenger.voip.NativeInstance.PayloadCallback
    public final void run(int i, String str) {
        this.a.s(i, str);
    }
}
