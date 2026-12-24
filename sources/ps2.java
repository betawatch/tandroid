// default package

import java.util.UUID;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class ps2 implements yv4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ps2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // yv4
    public final Object invoke() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ys2) obj).reportFullyDrawn();
                return null;
            case 1:
                ((gn4) obj).a.await();
                return emc.a;
            default:
                ((iqc) obj).getClass();
                UUID randomUUID = UUID.randomUUID();
                randomUUID.getClass();
                String uuid = randomUUID.toString();
                uuid.getClass();
                return uuid;
        }
    }
}
