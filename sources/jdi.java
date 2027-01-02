// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class jdi {
    public static void a(nyc nycVar) {
        nycVar.subscription = TLObject.hasFlag(nycVar.flags, TLObject.FLAG_12);
        nycVar.floodskip = TLObject.hasFlag(nycVar.flags, 32768);
        nycVar.paid_message = TLObject.hasFlag(nycVar.flags, TLObject.FLAG_19);
        nycVar.premium_gift = TLObject.hasFlag(nycVar.flags, TLObject.FLAG_20);
    }
}
