// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class nue extends la {
    public final TLRPC.TL_forumTopic c;

    public nue(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, true);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && nue.class == obj.getClass()) {
            nue nueVar = (nue) obj;
            int i = this.a;
            if (i == nueVar.a && i == 0 && this.c.id == nueVar.c.id) {
                return true;
            }
        }
        return false;
    }
}
