// default package

import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_phone_getGroupParticipants;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class t0a implements NativeInstance.PayloadCallback, NativeInstance.VideoSourcesCallback {
    public final /* synthetic */ x0a a;

    public /* synthetic */ t0a(x0a x0aVar) {
        this.a = x0aVar;
    }

    @Override // org.telegram.messenger.voip.NativeInstance.VideoSourcesCallback
    public final void run(long j, int[] iArr) {
        x0a x0aVar = this.a;
        if (x0aVar.P == null) {
            return;
        }
        TLMethod_phone_getGroupParticipants tLMethod_phone_getGroupParticipants = new TLMethod_phone_getGroupParticipants();
        tLMethod_phone_getGroupParticipants.call = x0aVar.f;
        tLMethod_phone_getGroupParticipants.offset = "";
        int i = 0;
        while (i < iArr.length) {
            i = ho4.g(iArr[i], i, 1, tLMethod_phone_getGroupParticipants.sources);
        }
        ConnectionsManager.getInstance(x0aVar.e).sendRequest(tLMethod_phone_getGroupParticipants, new ig7((Object) x0aVar, (Object) iArr, j, (byte) 15));
    }

    @Override // org.telegram.messenger.voip.NativeInstance.PayloadCallback
    public final void run(int i, String str) {
        this.a.s(i, str);
    }
}
