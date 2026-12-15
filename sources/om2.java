// default package

import org.telegram.utils.code.highlight.PrismaHighlighter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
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
