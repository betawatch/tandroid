// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class b2c extends ja {
    public final TLRPC.TL_forumTopic c;

    public b2c(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, true);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b2c.class == obj.getClass()) {
            b2c b2cVar = (b2c) obj;
            int i = this.a;
            if (i == b2cVar.a && i == 0 && this.c.id == b2cVar.c.id) {
                return true;
            }
        }
        return false;
    }
}
