// default package

import org.telegram.utils.code.highlight.PrismaHighlighter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class tl2 implements AutoCloseable {
    public final /* synthetic */ PrismaHighlighter a;

    public tl2(PrismaHighlighter prismaHighlighter) {
        this.a = prismaHighlighter;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }
}
