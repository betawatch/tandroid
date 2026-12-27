// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class kk7 {
    public final hl a;
    public final long b;

    public kk7(hl hlVar, long j) {
        this.a = hlVar;
        this.b = j;
    }

    public static kk7 a() {
        return new kk7(hl.h(0L, il.a), 0L);
    }

    public static kk7 b(TLRPC.SuggestedPost suggestedPost) {
        return suggestedPost == null ? a() : new kk7(hl.m(suggestedPost.price), suggestedPost.schedule_date);
    }

    public final TLRPC.SuggestedPost c() {
        TLRPC.SuggestedPost suggestedPost = new TLRPC.SuggestedPost();
        hl hlVar = this.a;
        if (hlVar != null && !hlVar.l()) {
            suggestedPost.price = hlVar.q();
        }
        long j = this.b;
        if (j > 0) {
            suggestedPost.schedule_date = (int) j;
            suggestedPost.flags |= 1;
        }
        return suggestedPost;
    }
}
