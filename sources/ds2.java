// default package

import java.util.UUID;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class ds2 implements vw4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ds2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // vw4
    public final Object invoke() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ms2) obj).reportFullyDrawn();
                return null;
            case 1:
                ((fo4) obj).a.await();
                return a8f.a;
            default:
                ((acf) obj).getClass();
                UUID randomUUID = UUID.randomUUID();
                randomUUID.getClass();
                String uuid = randomUUID.toString();
                uuid.getClass();
                return uuid;
        }
    }
}
