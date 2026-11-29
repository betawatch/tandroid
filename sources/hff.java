// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class hff {
    public Object a;
    public hmf b;
    public eof c;
    public boolean d;

    public final void a(Object obj) {
        this.d = true;
        hmf hmfVar = this.b;
        if (hmfVar != null) {
            tkf tkfVar = hmfVar.b;
            tkfVar.getClass();
            if (obj == null) {
                obj = ycf.h;
            }
            if (ycf.f.d(tkfVar, null, obj)) {
                ycf.d(tkfVar);
                this.a = null;
                this.b = null;
                this.c = null;
            }
        }
    }

    public final void finalize() {
        eof eofVar;
        hmf hmfVar = this.b;
        if (hmfVar != null) {
            tkf tkfVar = hmfVar.b;
            if (!tkfVar.isDone()) {
                if (ycf.f.d(tkfVar, null, new aee(new j2("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.a)), (byte) 4)))) {
                    ycf.d(tkfVar);
                }
            }
        }
        if (this.d || (eofVar = this.c) == null) {
            return;
        }
        eofVar.i(null);
    }
}
