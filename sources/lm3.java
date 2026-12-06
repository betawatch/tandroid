// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class lm3 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;

    public /* synthetic */ lm3(int i, String str, VoIPService voIPService, boolean z) {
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
                ul.e3(new jm3((pm3) obj2, this.b, (TLRPC.TL_messages_searchGlobal) obj, this.d, tLObject, (byte) 0));
                break;
            case 1:
                ul.e3(new jm3((rm3) obj2, this.b, (TLRPC.TL_messages_searchGlobal) obj, this.d, tLObject, (byte) 1));
                break;
            case 2:
                ul.e3(new jm3((vea) obj2, tLObject, (hea) obj, this.d, this.b));
                break;
            case 3:
                ul.e3(new jm3((o4b) obj2, (int[]) obj, tLObject, this.b, this.d));
                break;
            default:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$57(this.b, this.d, (String) obj, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ lm3(vea veaVar, hea heaVar, boolean z, int i) {
        this.a = (byte) 2;
        this.e = veaVar;
        this.c = heaVar;
        this.d = z;
        this.b = i;
    }

    public /* synthetic */ lm3(o4b o4bVar, int[] iArr, int i, boolean z) {
        this.a = (byte) 3;
        this.e = o4bVar;
        this.c = iArr;
        this.b = i;
        this.d = z;
    }

    public /* synthetic */ lm3(hhc hhcVar, int i, TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal, boolean z, byte b) {
        this.a = b;
        this.e = hhcVar;
        this.b = i;
        this.c = tL_messages_searchGlobal;
        this.d = z;
    }
}
