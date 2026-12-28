// default package

import java.util.UUID;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class cs2 implements uw4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cs2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // uw4
    public final Object invoke() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ls2) obj).reportFullyDrawn();
                return null;
            case 1:
                ((eo4) obj).a.await();
                return j4f.a;
            default:
                ((j8f) obj).getClass();
                UUID randomUUID = UUID.randomUUID();
                randomUUID.getClass();
                String uuid = randomUUID.toString();
                uuid.getClass();
                return uuid;
        }
    }
}
