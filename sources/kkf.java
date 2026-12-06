// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class kkf {
    public Object a;
    public krf b;
    public htf c;
    public boolean d;

    public final void a(Object obj) {
        this.d = true;
        krf krfVar = this.b;
        if (krfVar != null) {
            wpf wpfVar = krfVar.b;
            wpfVar.getClass();
            if (obj == null) {
                obj = bif.h;
            }
            if (bif.f.d(wpfVar, null, obj)) {
                bif.d(wpfVar);
                this.a = null;
                this.b = null;
                this.c = null;
            }
        }
    }

    public final void finalize() {
        htf htfVar;
        krf krfVar = this.b;
        if (krfVar != null) {
            wpf wpfVar = krfVar.b;
            if (!wpfVar.isDone()) {
                if (bif.f.d(wpfVar, null, new cje(new j2("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.a)), (byte) 4)))) {
                    bif.d(wpfVar);
                }
            }
        }
        if (this.d || (htfVar = this.c) == null) {
            return;
        }
        htfVar.i(null);
    }
}
