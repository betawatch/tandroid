// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class lhh {
    public Object a;
    public loh b;
    public jqh c;
    public boolean d;

    public final void a(Object obj) {
        this.d = true;
        loh lohVar = this.b;
        if (lohVar != null) {
            xmh xmhVar = lohVar.b;
            xmhVar.getClass();
            if (obj == null) {
                obj = dfh.h;
            }
            if (dfh.f.d(xmhVar, null, obj)) {
                dfh.d(xmhVar);
                this.a = null;
                this.b = null;
                this.c = null;
            }
        }
    }

    public final void finalize() {
        jqh jqhVar;
        loh lohVar = this.b;
        if (lohVar != null) {
            xmh xmhVar = lohVar.b;
            if (!xmhVar.isDone()) {
                if (dfh.f.d(xmhVar, null, new ggg(new i2("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.a)), (byte) 4)))) {
                    dfh.d(xmhVar);
                }
            }
        }
        if (this.d || (jqhVar = this.c) == null) {
            return;
        }
        jqhVar.i(null);
    }
}
