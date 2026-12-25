// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ea2 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cxc b;

    public /* synthetic */ ea2(cxc cxcVar, byte b) {
        this.a = b;
        this.b = cxcVar;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        cxc cxcVar = this.b;
        switch (b) {
            case 0:
                cxcVar.a(new fx8((String) obj));
                break;
            case 1:
                ohd ohdVar = (ohd) obj;
                if (ohdVar != null) {
                    cxcVar.a(ohdVar);
                    break;
                }
                break;
            case 2:
                String str = (String) obj;
                bh5.m("disconnect session", str);
                cxcVar.a(str);
                break;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                cxcVar.a(Boolean.valueOf(z));
                break;
            case 4:
                cxcVar.a((TL_stars.StarGift) obj);
                break;
            default:
                cxcVar.a((Boolean) obj);
                break;
        }
    }
}
