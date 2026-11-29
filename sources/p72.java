// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p72 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rfc b;

    public /* synthetic */ p72(rfc rfcVar, byte b) {
        this.a = b;
        this.b = rfcVar;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        rfc rfcVar = this.b;
        switch (b) {
            case 0:
                rfcVar.a(new qj8((String) obj));
                break;
            case 1:
                fyc fycVar = (fyc) obj;
                if (fycVar != null) {
                    rfcVar.a(fycVar);
                    break;
                }
                break;
            case 2:
                String str = (String) obj;
                s65.m("disconnect session", str);
                rfcVar.a(str);
                break;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                rfcVar.a(Boolean.valueOf(z));
                break;
            case 4:
                rfcVar.a((TL_stars.StarGift) obj);
                break;
            default:
                rfcVar.a((Boolean) obj);
                break;
        }
    }
}
