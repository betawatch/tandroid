// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class e97 {
    public final ok a;
    public final long b;

    public e97(ok okVar, long j) {
        this.a = okVar;
        this.b = j;
    }

    public static e97 a() {
        return new e97(ok.h(0L, pk.a), 0L);
    }

    public static e97 b(TLRPC.SuggestedPost suggestedPost) {
        return suggestedPost == null ? a() : new e97(ok.m(suggestedPost.price), suggestedPost.schedule_date);
    }

    public final TLRPC.SuggestedPost c() {
        TLRPC.SuggestedPost suggestedPost = new TLRPC.SuggestedPost();
        ok okVar = this.a;
        if (okVar != null && !okVar.l()) {
            suggestedPost.price = okVar.q();
        }
        long j = this.b;
        if (j > 0) {
            suggestedPost.schedule_date = (int) j;
            suggestedPost.flags |= 1;
        }
        return suggestedPost;
    }
}
