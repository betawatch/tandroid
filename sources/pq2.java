// default package

import java.util.UUID;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class pq2 implements ps4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pq2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ps4
    public final Object invoke() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((yq2) obj).reportFullyDrawn();
                return null;
            case 1:
                ((ik4) obj).a.await();
                return xbc.a;
            default:
                ((mfc) obj).getClass();
                UUID randomUUID = UUID.randomUUID();
                randomUUID.getClass();
                String uuid = randomUUID.toString();
                uuid.getClass();
                return uuid;
        }
    }
}
