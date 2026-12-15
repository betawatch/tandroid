// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class s9c extends na {
    public final TLRPC.TL_forumTopic c;

    public s9c(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, true);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && s9c.class == obj.getClass()) {
            s9c s9cVar = (s9c) obj;
            int i = this.a;
            if (i == s9cVar.a && i == 0 && this.c.id == s9cVar.c.id) {
                return true;
            }
        }
        return false;
    }
}
