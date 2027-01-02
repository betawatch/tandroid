// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class iki {
    public Object a;
    public gri b;
    public dti c;
    public boolean d;

    public final void a(Object obj) {
        this.d = true;
        gri griVar = this.b;
        if (griVar != null) {
            spi spiVar = griVar.b;
            spiVar.getClass();
            if (obj == null) {
                obj = aii.h;
            }
            if (aii.f.d(spiVar, null, obj)) {
                aii.d(spiVar);
                this.a = null;
                this.b = null;
                this.c = null;
            }
        }
    }

    public final void finalize() {
        dti dtiVar;
        gri griVar = this.b;
        if (griVar != null) {
            spi spiVar = griVar.b;
            if (!spiVar.isDone()) {
                if (aii.f.d(spiVar, null, new ejh(new w3("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.a)), (byte) 3)))) {
                    aii.d(spiVar);
                }
            }
        }
        if (this.d || (dtiVar = this.c) == null) {
            return;
        }
        dtiVar.i(null);
    }
}
