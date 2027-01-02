// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class odi {
    public static long a(tud tudVar) {
        return tudVar.balance + (TLObject.hasFlag(tudVar.flags, 4) ? Math.max(0L, tudVar.staked_balance) : 0L);
    }
}
