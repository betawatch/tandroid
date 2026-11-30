// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class rad extends h8f {
    public final WeakReference a;

    public rad(sad sadVar) {
        this.a = new WeakReference(sadVar);
    }

    @Override // h8f
    public final void a() {
        sad sadVar = (sad) this.a.get();
        if (sadVar == null) {
            return;
        }
        sadVar.g();
    }
}
