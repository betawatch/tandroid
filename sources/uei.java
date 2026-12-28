// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class uei extends a7i {
    public final /* synthetic */ igi n;

    public uei(igi igiVar) {
        this.n = igiVar;
    }

    @Override // a7i
    public final String a() {
        i9i i9iVar = (i9i) this.n.a.get();
        return i9iVar == null ? "Completer object has been garbage collected, future will fail soon" : ss6.o("tag=[", String.valueOf(i9iVar.a), "]");
    }
}
