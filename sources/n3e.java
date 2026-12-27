// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class n3e extends na {
    public final TLRPC.TL_forumTopic c;

    public n3e(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, true);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && n3e.class == obj.getClass()) {
            n3e n3eVar = (n3e) obj;
            int i = this.a;
            if (i == n3eVar.a && i == 0 && this.c.id == n3eVar.c.id) {
                return true;
            }
        }
        return false;
    }
}
