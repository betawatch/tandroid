// default package

import java.util.Locale;
import java.util.UUID;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class mca {
    public final iub a;
    public final mfc b;

    public mca(iub iubVar, mfc mfcVar) {
        iubVar.getClass();
        mfcVar.getClass();
        this.a = iubVar;
        this.b = mfcVar;
    }

    public final fca a(fca fcaVar) {
        String str;
        this.b.getClass();
        UUID randomUUID = UUID.randomUUID();
        randomUUID.getClass();
        String uuid = randomUUID.toString();
        uuid.getClass();
        String lowerCase = cgb.c(uuid, "-", "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String str2 = (fcaVar == null || (str = fcaVar.b) == null) ? lowerCase : str;
        int i = fcaVar != null ? fcaVar.c + 1 : 0;
        this.a.getClass();
        return new fca(iub.a().b, lowerCase, str2, i);
    }
}
