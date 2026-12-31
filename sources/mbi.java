// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class mbi {
    public static void a(sec secVar, int i) {
        secVar.flags = i;
        secVar.relative = TLObject.hasFlag(i, 1);
        secVar.short_time = TLObject.hasFlag(i, 2);
        secVar.long_time = TLObject.hasFlag(i, 4);
        secVar.short_date = TLObject.hasFlag(i, 8);
        secVar.long_date = TLObject.hasFlag(i, 16);
        secVar.day_of_week = TLObject.hasFlag(i, 32);
    }
}
