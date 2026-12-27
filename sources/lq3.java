// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lq3 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;

    public /* synthetic */ lq3(int i, String str, VoIPService voIPService, boolean z) {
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
                an.h3(new mq3((rq3) obj2, this.b, (sad) obj, this.d, tLObject, (byte) 0));
                break;
            case 1:
                an.h3(new mq3((tq3) obj2, this.b, (sad) obj, this.d, tLObject, (byte) 1));
                break;
            case 2:
                an.h3(new mq3((wpa) obj2, tLObject, (ipa) obj, this.d, this.b));
                break;
            case 3:
                an.h3(new mq3((jgb) obj2, (int[]) obj, tLObject, this.b, this.d));
                break;
            default:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$57(this.b, this.d, (String) obj, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ lq3(wpa wpaVar, ipa ipaVar, boolean z, int i) {
        this.a = (byte) 2;
        this.e = wpaVar;
        this.c = ipaVar;
        this.d = z;
        this.b = i;
    }

    public /* synthetic */ lq3(jgb jgbVar, int[] iArr, int i, boolean z) {
        this.a = (byte) 3;
        this.e = jgbVar;
        this.c = iArr;
        this.b = i;
        this.d = z;
    }

    public /* synthetic */ lq3(wde wdeVar, int i, sad sadVar, boolean z, byte b) {
        this.a = b;
        this.e = wdeVar;
        this.b = i;
        this.c = sadVar;
        this.d = z;
    }
}
