// default package

import java.util.UUID;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class rp2 implements ls4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rp2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ls4
    public final Object invoke() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((aq2) obj).reportFullyDrawn();
                return null;
            case 1:
                ((zj4) obj).a.await();
                return egf.a;
            default:
                ((dkf) obj).getClass();
                UUID randomUUID = UUID.randomUUID();
                randomUUID.getClass();
                String uuid = randomUUID.toString();
                uuid.getClass();
                return uuid;
        }
    }
}
