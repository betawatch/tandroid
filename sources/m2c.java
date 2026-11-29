// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class m2c extends ka {
    public final TLRPC.TL_forumTopic c;

    public m2c(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, true);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && m2c.class == obj.getClass()) {
            m2c m2cVar = (m2c) obj;
            int i = this.a;
            if (i == m2cVar.a && i == 0 && this.c.id == m2cVar.c.id) {
                return true;
            }
        }
        return false;
    }
}
