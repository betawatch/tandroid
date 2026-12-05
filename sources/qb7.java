// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class qb7 {
    public final wj a;
    public final long b;

    public qb7(wj wjVar, long j) {
        this.a = wjVar;
        this.b = j;
    }

    public static qb7 a() {
        return new qb7(wj.h(0L, xj.a), 0L);
    }

    public static qb7 b(TLRPC.SuggestedPost suggestedPost) {
        return suggestedPost == null ? a() : new qb7(wj.m(suggestedPost.price), suggestedPost.schedule_date);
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
