// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class a2e extends na {
    public final TLRPC.TL_forumTopic c;

    public a2e(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, true);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a2e.class == obj.getClass()) {
            a2e a2eVar = (a2e) obj;
            int i = this.a;
            if (i == a2eVar.a && i == 0 && this.c.id == a2eVar.c.id) {
                return true;
            }
        }
        return false;
    }
}
