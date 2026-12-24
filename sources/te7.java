// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class te7 {
    public final ik a;
    public final long b;

    public te7(ik ikVar, long j) {
        this.a = ikVar;
        this.b = j;
    }

    public static te7 a() {
        return new te7(ik.h(0L, jk.a), 0L);
    }

    public static te7 b(TLRPC.SuggestedPost suggestedPost) {
        return suggestedPost == null ? a() : new te7(ik.m(suggestedPost.price), suggestedPost.schedule_date);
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
