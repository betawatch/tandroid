// default package

import java.util.Locale;
import java.util.UUID;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class bja {
    public final s1c a;
    public final wmc b;

    public bja(s1c s1cVar, wmc wmcVar) {
        s1cVar.getClass();
        wmcVar.getClass();
        this.a = s1cVar;
        this.b = wmcVar;
    }

    public final uia a(uia uiaVar) {
        String str;
        this.b.getClass();
        UUID randomUUID = UUID.randomUUID();
        randomUUID.getClass();
        String uuid = randomUUID.toString();
        uuid.getClass();
        String lowerCase = gnb.c(uuid, "-", "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String str2 = (uiaVar == null || (str = uiaVar.b) == null) ? lowerCase : str;
        int i = uiaVar != null ? uiaVar.c + 1 : 0;
        this.a.getClass();
        return new uia(lowerCase, str2, i, s1c.a().b);
    }
}
