// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class qhf {
    public Object a;
    public qof b;
    public nqf c;
    public boolean d;

    public final void a(Object obj) {
        this.d = true;
        qof qofVar = this.b;
        if (qofVar != null) {
            cnf cnfVar = qofVar.b;
            cnfVar.getClass();
            if (obj == null) {
                obj = hff.h;
            }
            if (hff.f.d(cnfVar, null, obj)) {
                hff.d(cnfVar);
                this.a = null;
                this.b = null;
                this.c = null;
            }
        }
    }

    public final void finalize() {
        nqf nqfVar;
        qof qofVar = this.b;
        if (qofVar != null) {
            cnf cnfVar = qofVar.b;
            if (!cnfVar.isDone()) {
                if (hff.f.d(cnfVar, null, new jge(new j2("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.a)), (byte) 4)))) {
                    hff.d(cnfVar);
                }
            }
        }
        if (this.d || (nqfVar = this.c) == null) {
            return;
        }
        nqfVar.i(null);
    }
}
