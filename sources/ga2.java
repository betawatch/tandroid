// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ga2 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kyc b;

    public /* synthetic */ ga2(kyc kycVar, byte b) {
        this.a = b;
        this.b = kycVar;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        kyc kycVar = this.b;
        switch (b) {
            case 0:
                kycVar.a(new fy8((String) obj));
                break;
            case 1:
                xid xidVar = (xid) obj;
                if (xidVar != null) {
                    kycVar.a(xidVar);
                    break;
                }
                break;
            case 2:
                String str = (String) obj;
                fh5.m("disconnect session", str);
                kycVar.a(str);
                break;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                kycVar.a(Boolean.valueOf(z));
                break;
            case 4:
                kycVar.a((TL_stars.StarGift) obj);
                break;
            default:
                kycVar.a((Boolean) obj);
                break;
        }
    }
}
