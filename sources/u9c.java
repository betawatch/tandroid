// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class u9c implements m8b {
    public final /* synthetic */ aac a;

    public u9c(aac aacVar) {
        this.a = aacVar;
    }

    @Override // m8b
    public final boolean b() {
        return this.a.b.a();
    }

    @Override // m8b
    public final boolean c() {
        return this.a.b.c();
    }

    @Override // m8b
    public final void e(TLRPC.Document document, String str, Object obj, w67 w67Var, boolean z, boolean z2, int i, int i2) {
        this.a.b.f(i, obj, document, z2);
    }
}
