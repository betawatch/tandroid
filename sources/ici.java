// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class ici {
    public static void a(kdc kdcVar, int i) {
        kdcVar.flags = i;
        kdcVar.relative = TLObject.hasFlag(i, 1);
        kdcVar.short_time = TLObject.hasFlag(i, 2);
        kdcVar.long_time = TLObject.hasFlag(i, 4);
        kdcVar.short_date = TLObject.hasFlag(i, 8);
        kdcVar.long_date = TLObject.hasFlag(i, 16);
        kdcVar.day_of_week = TLObject.hasFlag(i, 32);
    }
}
