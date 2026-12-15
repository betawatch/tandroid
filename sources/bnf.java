// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class bnf {
    public Object a;
    public cuf b;
    public zvf c;
    public boolean d;

    public final void a(Object obj) {
        this.d = true;
        cuf cufVar = this.b;
        if (cufVar != null) {
            osf osfVar = cufVar.b;
            osfVar.getClass();
            if (obj == null) {
                obj = skf.h;
            }
            if (skf.f.d(osfVar, null, obj)) {
                skf.d(osfVar);
                this.a = null;
                this.b = null;
                this.c = null;
            }
        }
    }

    public final void finalize() {
        zvf zvfVar;
        cuf cufVar = this.b;
        if (cufVar != null) {
            osf osfVar = cufVar.b;
            if (!osfVar.isDone()) {
                if (skf.f.d(osfVar, null, new ule(new j2("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.a)), (byte) 4)))) {
                    skf.d(osfVar);
                }
            }
        }
        if (this.d || (zvfVar = this.c) == null) {
            return;
        }
        zvfVar.i(null);
    }
}
