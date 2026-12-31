// default package

import java.util.Locale;
import java.util.UUID;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class rda {
    public final qye a;
    public final ekf b;

    public rda(qye qyeVar, ekf ekfVar) {
        qyeVar.getClass();
        ekfVar.getClass();
        this.a = qyeVar;
        this.b = ekfVar;
    }

    public final kda a(kda kdaVar) {
        String str;
        this.b.getClass();
        UUID randomUUID = UUID.randomUUID();
        randomUUID.getClass();
        String uuid = randomUUID.toString();
        uuid.getClass();
        String lowerCase = hgb.c(uuid, "-", "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String str2 = (kdaVar == null || (str = kdaVar.b) == null) ? lowerCase : str;
        int i = kdaVar != null ? kdaVar.c + 1 : 0;
        this.a.getClass();
        return new kda(lowerCase, str2, i, qye.a().b);
    }
}
