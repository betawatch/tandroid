// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class i87 {
    public final nj a;
    public final long b;

    public i87(nj njVar, long j) {
        this.a = njVar;
        this.b = j;
    }

    public static i87 a() {
        return new i87(nj.h(0L, oj.a), 0L);
    }

    public static i87 b(TLRPC.SuggestedPost suggestedPost) {
        return suggestedPost == null ? a() : new i87(nj.m(suggestedPost.price), suggestedPost.schedule_date);
    }

    public final TLRPC.SuggestedPost c() {
        TLRPC.SuggestedPost suggestedPost = new TLRPC.SuggestedPost();
        nj njVar = this.a;
        if (njVar != null && !njVar.l()) {
            suggestedPost.price = njVar.q();
        }
        long j = this.b;
        if (j > 0) {
            suggestedPost.schedule_date = (int) j;
            suggestedPost.flags |= 1;
        }
        return suggestedPost;
    }
}
