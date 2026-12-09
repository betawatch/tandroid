// default package

import java.util.UUID;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class gs2 implements dv4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gs2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // dv4
    public final Object invoke() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ps2) obj).reportFullyDrawn();
                return null;
            case 1:
                ((um4) obj).a.await();
                return whc.a;
            default:
                ((mlc) obj).getClass();
                UUID randomUUID = UUID.randomUUID();
                randomUUID.getClass();
                String uuid = randomUUID.toString();
                uuid.getClass();
                return uuid;
        }
    }
}
