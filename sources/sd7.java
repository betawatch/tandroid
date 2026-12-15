// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class sd7 {
    public final ik a;
    public final long b;

    public sd7(ik ikVar, long j) {
        this.a = ikVar;
        this.b = j;
    }

    public static sd7 a() {
        return new sd7(ik.h(0L, jk.a), 0L);
    }

    public static sd7 b(TLRPC.SuggestedPost suggestedPost) {
        return suggestedPost == null ? a() : new sd7(ik.m(suggestedPost.price), suggestedPost.schedule_date);
    }

    public final TLRPC.SuggestedPost c() {
        TLRPC.SuggestedPost suggestedPost = new TLRPC.SuggestedPost();
        ik ikVar = this.a;
        if (ikVar != null && !ikVar.l()) {
            suggestedPost.price = ikVar.q();
        }
        long j = this.b;
        if (j > 0) {
            suggestedPost.schedule_date = (int) j;
            suggestedPost.flags |= 1;
        }
        return suggestedPost;
    }
}
