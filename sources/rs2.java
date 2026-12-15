// default package

import java.util.UUID;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class rs2 implements ov4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rs2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ov4
    public final Object invoke() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((at2) obj).reportFullyDrawn();
                return null;
            case 1:
                ((hn4) obj).a.await();
                return fjc.a;
            default:
                ((wmc) obj).getClass();
                UUID randomUUID = UUID.randomUUID();
                randomUUID.getClass();
                String uuid = randomUUID.toString();
                uuid.getClass();
                return uuid;
        }
    }
}
