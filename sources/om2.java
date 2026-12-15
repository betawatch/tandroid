// default package

import org.telegram.utils.code.highlight.PrismaHighlighter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class om2 implements AutoCloseable {
    public final /* synthetic */ PrismaHighlighter a;

    public om2(PrismaHighlighter prismaHighlighter) {
        this.a = prismaHighlighter;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }
}
