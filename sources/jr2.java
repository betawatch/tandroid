// default package

import java.util.UUID;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class jr2 implements qt4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jr2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // qt4
    public final Object invoke() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((sr2) obj).reportFullyDrawn();
                return null;
            case 1:
                ((kl4) obj).a.await();
                return lec.a;
            default:
                ((bic) obj).getClass();
                UUID randomUUID = UUID.randomUUID();
                randomUUID.getClass();
                String uuid = randomUUID.toString();
                uuid.getClass();
                return uuid;
        }
    }
}
