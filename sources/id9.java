// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class id9 {
    public final TLObject a;
    public final long b;
    public int c;

    public id9(int i, TLObject tLObject) {
        this.a = tLObject;
        this.c = i;
        if (tLObject instanceof k2d) {
            this.b = ((k2d) tLObject).id;
        } else if (tLObject instanceof bxb) {
            this.b = -((bxb) tLObject).id;
        }
    }
}
