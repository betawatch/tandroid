// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class jkc extends na {
    public final TLRPC.TL_forumTopic c;

    public jkc(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, true);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && jkc.class == obj.getClass()) {
            jkc jkcVar = (jkc) obj;
            int i = this.a;
            if (i == jkcVar.a && i == 0 && this.c.id == jkcVar.c.id) {
                return true;
            }
        }
        return false;
    }
}
