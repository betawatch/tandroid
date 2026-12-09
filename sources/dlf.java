// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class dlf {
    public Object a;
    public dsf b;
    public auf c;
    public boolean d;

    public final void a(Object obj) {
        this.d = true;
        dsf dsfVar = this.b;
        if (dsfVar != null) {
            pqf pqfVar = dsfVar.b;
            pqfVar.getClass();
            if (obj == null) {
                obj = uif.h;
            }
            if (uif.f.d(pqfVar, null, obj)) {
                uif.d(pqfVar);
                this.a = null;
                this.b = null;
                this.c = null;
            }
        }
    }

    public final void finalize() {
        auf aufVar;
        dsf dsfVar = this.b;
        if (dsfVar != null) {
            pqf pqfVar = dsfVar.b;
            if (!pqfVar.isDone()) {
                if (uif.f.d(pqfVar, null, new vje(new j2("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.a)), (byte) 4)))) {
                    uif.d(pqfVar);
                }
            }
        }
        if (this.d || (aufVar = this.c) == null) {
            return;
        }
        aufVar.i(null);
    }
}
