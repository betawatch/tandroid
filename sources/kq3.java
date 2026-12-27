// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kq3 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;

    public /* synthetic */ kq3(int i, String str, VoIPService voIPService, boolean z) {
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
                an.h3(new lq3((qq3) obj2, this.b, (i9d) obj, this.d, tLObject, (byte) 0));
                break;
            case 1:
                an.h3(new lq3((sq3) obj2, this.b, (i9d) obj, this.d, tLObject, (byte) 1));
                break;
            case 2:
                an.h3(new lq3((xoa) obj2, tLObject, (joa) obj, this.d, this.b));
                break;
            case 3:
                an.h3(new lq3((kfb) obj2, (int[]) obj, tLObject, this.b, this.d));
                break;
            default:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$57(this.b, this.d, (String) obj, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ kq3(xoa xoaVar, joa joaVar, boolean z, int i) {
        this.a = (byte) 2;
        this.e = xoaVar;
        this.c = joaVar;
        this.d = z;
        this.b = i;
    }

    public /* synthetic */ kq3(kfb kfbVar, int[] iArr, int i, boolean z) {
        this.a = (byte) 3;
        this.e = kfbVar;
        this.c = iArr;
        this.b = i;
        this.d = z;
    }

    public /* synthetic */ kq3(kce kceVar, int i, i9d i9dVar, boolean z, byte b) {
        this.a = b;
        this.e = kceVar;
        this.b = i;
        this.c = i9dVar;
        this.d = z;
    }
}
