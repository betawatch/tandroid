// default package

import java.util.UUID;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class rs2 implements tv4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rs2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // tv4
    public final Object invoke() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((at2) obj).reportFullyDrawn();
                return null;
            case 1:
                ((kn4) obj).a.await();
                return qjc.a;
            default:
                ((inc) obj).getClass();
                UUID randomUUID = UUID.randomUUID();
                randomUUID.getClass();
                String uuid = randomUUID.toString();
                uuid.getClass();
                return uuid;
        }
    }
}
