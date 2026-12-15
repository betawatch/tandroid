// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class rd6 {
    public final od6 a;
    public final knc b = new knc(0.0f);
    public final knc c = new knc(0.0f);
    public final knc d = new knc(0.0f);
    public final knc e = new knc(0.0f);
    public final knc f = new knc(0.0f);
    public final knc g = new knc(0.0f);

    public rd6(sd6 sd6Var, od6 od6Var) {
        this.a = od6Var;
    }

    public final void a(int i, boolean z) {
        knc kncVar = this.c;
        knc kncVar2 = this.b;
        if (z) {
            kncVar2.c = i;
            kncVar.c = i > 0 ? 1.0f : 0.0f;
        } else {
            kncVar2.d(i);
            kncVar.d(i > 0 ? 1.0f : 0.0f);
        }
    }
}
