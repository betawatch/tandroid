// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class fk7 {
    public final jl a;
    public final long b;

    public fk7(jl jlVar, long j) {
        this.a = jlVar;
        this.b = j;
    }

    public static fk7 a() {
        return new fk7(jl.h(0L, kl.a), 0L);
    }

    public static fk7 b(TLRPC.SuggestedPost suggestedPost) {
        return suggestedPost == null ? a() : new fk7(jl.m(suggestedPost.price), suggestedPost.schedule_date);
    }

    public final TLRPC.SuggestedPost c() {
        TLRPC.SuggestedPost suggestedPost = new TLRPC.SuggestedPost();
        jl jlVar = this.a;
        if (jlVar != null && !jlVar.l()) {
            suggestedPost.price = jlVar.q();
        }
        long j = this.b;
        if (j > 0) {
            suggestedPost.schedule_date = (int) j;
            suggestedPost.flags |= 1;
        }
        return suggestedPost;
    }
}
