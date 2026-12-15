// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class qac {
    public TLRPC.TL_forumTopic a;
    public k2a b;
    public final /* synthetic */ uac c;

    public qac(uac uacVar) {
        this.c = uacVar;
    }

    public final long a() {
        k2a k2aVar = this.b;
        if (k2aVar != null) {
            return k2aVar.a;
        }
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        if (tL_forumTopic == null) {
            return 0L;
        }
        int i = uac.r0;
        return this.c.c ? si3.n(tL_forumTopic.from_id) : tL_forumTopic.id;
    }
}
