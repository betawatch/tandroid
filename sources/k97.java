// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class k97 {
    public final oj a;
    public final long b;

    public k97(oj ojVar, long j) {
        this.a = ojVar;
        this.b = j;
    }

    public static k97 a() {
        return new k97(oj.h(0L, pj.a), 0L);
    }

    public static k97 b(TLRPC.SuggestedPost suggestedPost) {
        return suggestedPost == null ? a() : new k97(oj.m(suggestedPost.price), suggestedPost.schedule_date);
    }

    public final TLRPC.SuggestedPost c() {
        TLRPC.SuggestedPost suggestedPost = new TLRPC.SuggestedPost();
        oj ojVar = this.a;
        if (ojVar != null && !ojVar.l()) {
            suggestedPost.price = ojVar.q();
        }
        long j = this.b;
        if (j > 0) {
            suggestedPost.schedule_date = (int) j;
            suggestedPost.flags |= 1;
        }
        return suggestedPost;
    }
}
