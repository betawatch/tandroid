// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class eb7 {
    public final vj a;
    public final long b;

    public eb7(vj vjVar, long j) {
        this.a = vjVar;
        this.b = j;
    }

    public static eb7 a() {
        return new eb7(vj.h(0L, wj.a), 0L);
    }

    public static eb7 b(TLRPC.SuggestedPost suggestedPost) {
        return suggestedPost == null ? a() : new eb7(vj.m(suggestedPost.price), suggestedPost.schedule_date);
    }

    public final TLRPC.SuggestedPost c() {
        TLRPC.SuggestedPost suggestedPost = new TLRPC.SuggestedPost();
        vj vjVar = this.a;
        if (vjVar != null && !vjVar.l()) {
            suggestedPost.price = vjVar.q();
        }
        long j = this.b;
        if (j > 0) {
            suggestedPost.schedule_date = (int) j;
            suggestedPost.flags |= 1;
        }
        return suggestedPost;
    }
}
