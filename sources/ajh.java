// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ajh {
    public Object a;
    public aqh b;
    public yrh c;
    public boolean d;

    public final void a(Object obj) {
        this.d = true;
        aqh aqhVar = this.b;
        if (aqhVar != null) {
            moh mohVar = aqhVar.b;
            mohVar.getClass();
            if (obj == null) {
                obj = sgh.h;
            }
            if (sgh.f.d(mohVar, null, obj)) {
                sgh.d(mohVar);
                this.a = null;
                this.b = null;
                this.c = null;
            }
        }
    }

    public final void finalize() {
        yrh yrhVar;
        aqh aqhVar = this.b;
        if (aqhVar != null) {
            moh mohVar = aqhVar.b;
            if (!mohVar.isDone()) {
                if (sgh.f.d(mohVar, null, new vhg(new i2("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.a)), (byte) 4)))) {
                    sgh.d(mohVar);
                }
            }
        }
        if (this.d || (yrhVar = this.c) == null) {
            return;
        }
        yrhVar.i(null);
    }
}
