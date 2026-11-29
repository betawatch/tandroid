// default package

import java.util.UUID;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class mr2 implements us4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mr2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // us4
    public final Object invoke() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((vr2) obj).reportFullyDrawn();
                return null;
            case 1:
                ((qk4) obj).a.await();
                return icc.a;
            default:
                ((xfc) obj).getClass();
                UUID randomUUID = UUID.randomUUID();
                randomUUID.getClass();
                String uuid = randomUUID.toString();
                uuid.getClass();
                return uuid;
        }
    }
}
