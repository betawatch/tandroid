// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class nmf {
    public Object a;
    public otf b;
    public lvf c;
    public boolean d;

    public final void a(Object obj) {
        this.d = true;
        otf otfVar = this.b;
        if (otfVar != null) {
            asf asfVar = otfVar.b;
            asfVar.getClass();
            if (obj == null) {
                obj = ekf.h;
            }
            if (ekf.f.d(asfVar, null, obj)) {
                ekf.d(asfVar);
                this.a = null;
                this.b = null;
                this.c = null;
            }
        }
    }

    public final void finalize() {
        lvf lvfVar;
        otf otfVar = this.b;
        if (otfVar != null) {
            asf asfVar = otfVar.b;
            if (!asfVar.isDone()) {
                if (ekf.f.d(asfVar, null, new gle(new j2("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.a)), (byte) 4)))) {
                    ekf.d(asfVar);
                }
            }
        }
        if (this.d || (lvfVar = this.c) == null) {
            return;
        }
        lvfVar.i(null);
    }
}
