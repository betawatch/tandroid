// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class m2e extends na {
    public final TLRPC.TL_forumTopic c;

    public m2e(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, false);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        TLRPC.TL_forumTopic tL_forumTopic;
        if (this == obj) {
            return true;
        }
        if (obj == null || m2e.class != obj.getClass()) {
            return false;
        }
        m2e m2eVar = (m2e) obj;
        if (this.a != m2eVar.a) {
            return false;
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = this.c;
        return tL_forumTopic2 == null || (tL_forumTopic = m2eVar.c) == null || tL_forumTopic2.id == tL_forumTopic.id;
    }
}
