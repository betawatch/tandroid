// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class dci {
    public static long a(oud oudVar) {
        return oudVar.balance + (TLObject.hasFlag(oudVar.flags, 4) ? Math.max(0L, oudVar.staked_balance) : 0L);
    }
}
