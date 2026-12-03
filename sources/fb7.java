// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class fb7 {
    public final wj a;
    public final long b;

    public fb7(wj wjVar, long j) {
        this.a = wjVar;
        this.b = j;
    }

    public static fb7 a() {
        return new fb7(wj.h(0L, xj.a), 0L);
    }

    public static fb7 b(TLRPC.SuggestedPost suggestedPost) {
        return suggestedPost == null ? a() : new fb7(wj.m(suggestedPost.price), suggestedPost.schedule_date);
    }

    public final TLRPC.SuggestedPost c() {
        TLRPC.SuggestedPost suggestedPost = new TLRPC.SuggestedPost();
        wj wjVar = this.a;
        if (wjVar != null && !wjVar.l()) {
            suggestedPost.price = wjVar.q();
        }
        long j = this.b;
        if (j > 0) {
            suggestedPost.schedule_date = (int) j;
            suggestedPost.flags |= 1;
        }
        return suggestedPost;
    }
}
