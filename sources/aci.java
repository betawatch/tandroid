// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class aci {
    public static void a(kyc kycVar) {
        kycVar.subscription = TLObject.hasFlag(kycVar.flags, TLObject.FLAG_12);
        kycVar.floodskip = TLObject.hasFlag(kycVar.flags, 32768);
        kycVar.paid_message = TLObject.hasFlag(kycVar.flags, TLObject.FLAG_19);
        kycVar.premium_gift = TLObject.hasFlag(kycVar.flags, TLObject.FLAG_20);
    }
}
