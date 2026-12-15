// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class msf extends qkf {
    public final /* synthetic */ auf n;

    public msf(auf aufVar) {
        this.n = aufVar;
    }

    @Override // qkf
    public final String a() {
        zmf zmfVar = (zmf) this.n.a.get();
        return zmfVar == null ? "Completer object has been garbage collected, future will fail soon" : jo4.x("tag=[", String.valueOf(zmfVar.a), "]");
    }
}
