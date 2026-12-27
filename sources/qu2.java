// default package

import java.util.UUID;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class qu2 implements t05 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qu2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // t05
    public final Object invoke() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((zu2) obj).reportFullyDrawn();
                return null;
            case 1:
                ((zr4) obj).a.await();
                return fce.a;
            default:
                ((kge) obj).getClass();
                UUID randomUUID = UUID.randomUUID();
                randomUUID.getClass();
                String uuid = randomUUID.toString();
                uuid.getClass();
                return uuid;
        }
    }
}
