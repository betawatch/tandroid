// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class j5c extends ka {
    public final TLRPC.TL_forumTopic c;

    public j5c(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, true);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && j5c.class == obj.getClass()) {
            j5c j5cVar = (j5c) obj;
            int i = this.a;
            if (i == j5cVar.a && i == 0 && this.c.id == j5cVar.c.id) {
                return true;
            }
        }
        return false;
    }
}
