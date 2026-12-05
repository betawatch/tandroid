// default package

import java.util.Locale;
import java.util.UUID;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class tga {
    public final fzb a;
    public final lkc b;

    public tga(fzb fzbVar, lkc lkcVar) {
        fzbVar.getClass();
        lkcVar.getClass();
        this.a = fzbVar;
        this.b = lkcVar;
    }

    public final mga a(mga mgaVar) {
        String str;
        this.b.getClass();
        UUID randomUUID = UUID.randomUUID();
        randomUUID.getClass();
        String uuid = randomUUID.toString();
        uuid.getClass();
        String lowerCase = vkb.c(uuid, "-", "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String str2 = (mgaVar == null || (str = mgaVar.b) == null) ? lowerCase : str;
        int i = mgaVar != null ? mgaVar.c + 1 : 0;
        this.a.getClass();
        return new mga(lowerCase, str2, i, fzb.a().b);
    }
}
