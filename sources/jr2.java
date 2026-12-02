// default package

import java.util.UUID;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
