// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pk3 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;

    public /* synthetic */ pk3(int i, String str, VoIPService voIPService, boolean z) {
        this.a = (byte) 4;
        this.e = voIPService;
        this.b = i;
        this.d = z;
        this.c = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                pm.h3(new qk3((vk3) obj2, this.b, (uee) obj, this.d, tLObject, (byte) 0));
                break;
            case 1:
                pm.h3(new qk3((ww9) obj2, this.b, (uee) obj, this.d, tLObject, (byte) 1));
                break;
            case 2:
                pm.h3(new qk3((u6a) obj2, tLObject, (k6a) obj, this.d, this.b));
                break;
            case 3:
                pm.h3(new qk3((eva) obj2, (int[]) obj, tLObject, this.b, this.d));
                break;
            default:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$57(this.b, this.d, (String) obj, tLObject, bvbVar);
                break;
        }
    }

    public /* synthetic */ pk3(u6a u6aVar, k6a k6aVar, boolean z, int i) {
        this.a = (byte) 2;
        this.e = u6aVar;
        this.c = k6aVar;
        this.d = z;
        this.b = i;
    }

    public /* synthetic */ pk3(eva evaVar, int[] iArr, int i, boolean z) {
        this.a = (byte) 3;
        this.e = evaVar;
        this.c = iArr;
        this.b = i;
        this.d = z;
    }

    public /* synthetic */ pk3(jgf jgfVar, int i, uee ueeVar, boolean z, byte b) {
        this.a = b;
        this.e = jgfVar;
        this.b = i;
        this.c = ueeVar;
        this.d = z;
    }
}
