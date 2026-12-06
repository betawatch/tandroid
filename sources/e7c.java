// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class e7c extends ma {
    public final TLRPC.TL_forumTopic c;

    public e7c(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, true);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e7c.class == obj.getClass()) {
            e7c e7cVar = (e7c) obj;
            int i = this.a;
            if (i == e7cVar.a && i == 0 && this.c.id == e7cVar.c.id) {
                return true;
            }
        }
        return false;
    }
}
