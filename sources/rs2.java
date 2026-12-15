// default package

import java.util.UUID;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class rs2 implements qv4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rs2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // qv4
    public final Object invoke() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((at2) obj).reportFullyDrawn();
                return null;
            case 1:
                ((jn4) obj).a.await();
                return mjc.a;
            default:
                ((dnc) obj).getClass();
                UUID randomUUID = UUID.randomUUID();
                randomUUID.getClass();
                String uuid = randomUUID.toString();
                uuid.getClass();
                return uuid;
        }
    }
}
