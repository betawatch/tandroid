// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pm3 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;

    public /* synthetic */ pm3(int i, String str, VoIPService voIPService, boolean z) {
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
                bm.f3(new nm3((tm3) obj2, this.b, (TLRPC.TL_messages_searchGlobal) obj, this.d, tLObject, (byte) 0));
                break;
            case 1:
                bm.f3(new nm3((vm3) obj2, this.b, (TLRPC.TL_messages_searchGlobal) obj, this.d, tLObject, (byte) 1));
                break;
            case 2:
                bm.f3(new nm3((qfa) obj2, tLObject, (cfa) obj, this.d, this.b));
                break;
            case 3:
                bm.f3(new nm3((j5b) obj2, (int[]) obj, tLObject, this.b, this.d));
                break;
            default:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$57(this.b, this.d, (String) obj, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ pm3(qfa qfaVar, cfa cfaVar, boolean z, int i) {
        this.a = (byte) 2;
        this.e = qfaVar;
        this.c = cfaVar;
        this.d = z;
        this.b = i;
    }

    public /* synthetic */ pm3(j5b j5bVar, int[] iArr, int i, boolean z) {
        this.a = (byte) 3;
        this.e = j5bVar;
        this.c = iArr;
        this.b = i;
        this.d = z;
    }

    public /* synthetic */ pm3(bic bicVar, int i, TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal, boolean z, byte b) {
        this.a = b;
        this.e = bicVar;
        this.b = i;
        this.c = tL_messages_searchGlobal;
        this.d = z;
    }
}
