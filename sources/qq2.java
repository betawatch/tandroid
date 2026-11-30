// default package

import java.util.UUID;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class qq2 implements us4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qq2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // us4
    public final Object invoke() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((zq2) obj).reportFullyDrawn();
                return null;
            case 1:
                ((nk4) obj).a.await();
                return edc.a;
            default:
                ((tgc) obj).getClass();
                UUID randomUUID = UUID.randomUUID();
                randomUUID.getClass();
                String uuid = randomUUID.toString();
                uuid.getClass();
                return uuid;
        }
    }
}
