// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class pp3 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;

    public /* synthetic */ pp3(int i, String str, VoIPService voIPService, boolean z) {
        this.a = (byte) 4;
        this.e = voIPService;
        this.b = i;
        this.d = z;
        this.c = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                cm.f3(new np3((tp3) obj2, this.b, (TLRPC.TL_messages_searchGlobal) obj, this.d, tLObject, (byte) 0));
                break;
            case 1:
                cm.f3(new np3((vp3) obj2, this.b, (TLRPC.TL_messages_searchGlobal) obj, this.d, tLObject, (byte) 1));
                break;
            case 2:
                cm.f3(new np3((noa) obj2, tLObject, (zna) obj, this.d, this.b));
                break;
            case 3:
                cm.f3(new np3((reb) obj2, (int[]) obj, tLObject, this.b, this.d));
                break;
            default:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$57(this.b, this.d, (String) obj, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ pp3(noa noaVar, zna znaVar, boolean z, int i) {
        this.a = (byte) 2;
        this.e = noaVar;
        this.c = znaVar;
        this.d = z;
        this.b = i;
    }

    public /* synthetic */ pp3(reb rebVar, int[] iArr, int i, boolean z) {
        this.a = (byte) 3;
        this.e = rebVar;
        this.c = iArr;
        this.b = i;
        this.d = z;
    }

    public /* synthetic */ pp3(ksc kscVar, int i, TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal, boolean z, byte b) {
        this.a = b;
        this.e = kscVar;
        this.b = i;
        this.c = tL_messages_searchGlobal;
        this.d = z;
    }
}
