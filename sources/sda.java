// default package

import java.util.Locale;
import java.util.UUID;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class sda {
    public final pvb a;
    public final tgc b;

    public sda(pvb pvbVar, tgc tgcVar) {
        pvbVar.getClass();
        tgcVar.getClass();
        this.a = pvbVar;
        this.b = tgcVar;
    }

    public final lda a(lda ldaVar) {
        String str;
        this.b.getClass();
        UUID randomUUID = UUID.randomUUID();
        randomUUID.getClass();
        String uuid = randomUUID.toString();
        uuid.getClass();
        String lowerCase = jhb.c(uuid, "-", "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String str2 = (ldaVar == null || (str = ldaVar.b) == null) ? lowerCase : str;
        int i = ldaVar != null ? ldaVar.c + 1 : 0;
        this.a.getClass();
        return new lda(pvb.a().b, lowerCase, str2, i);
    }
}
