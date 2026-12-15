// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class pd7 {
    public final ik a;
    public final long b;

    public pd7(ik ikVar, long j) {
        this.a = ikVar;
        this.b = j;
    }

    public static pd7 a() {
        return new pd7(ik.h(0L, jk.a), 0L);
    }

    public static pd7 b(TLRPC.SuggestedPost suggestedPost) {
        return suggestedPost == null ? a() : new pd7(ik.m(suggestedPost.price), suggestedPost.schedule_date);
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
