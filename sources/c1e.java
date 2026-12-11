// default package

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class c1e extends os4 implements x86 {
    public static final WeakHashMap m0 = new WeakHashMap();
    public final gm8 l0 = new gm8();

    @Override // os4
    public final void A() {
        this.V = true;
        gm8 gm8Var = this.l0;
        gm8Var.a = (byte) 5;
        Iterator it = ((Map) gm8Var.b).values().iterator();
        while (it.hasNext()) {
            ((t86) it.next()).onDestroy();
        }
    }

    @Override // os4
    public final void F() {
        this.V = true;
        gm8 gm8Var = this.l0;
        gm8Var.a = (byte) 3;
        Iterator it = ((Map) gm8Var.b).values().iterator();
        while (it.hasNext()) {
            ((t86) it.next()).onResume();
        }
    }

    @Override // os4
    public final void G(Bundle bundle) {
        this.l0.c(bundle);
    }

    @Override // os4
    public final void H() {
        this.V = true;
        gm8 gm8Var = this.l0;
        gm8Var.a = (byte) 2;
        Iterator it = ((Map) gm8Var.b).values().iterator();
        while (it.hasNext()) {
            ((t86) it.next()).onStart();
        }
    }

    @Override // os4
    public final void I() {
        this.V = true;
        gm8 gm8Var = this.l0;
        gm8Var.a = (byte) 4;
        Iterator it = ((Map) gm8Var.b).values().iterator();
        while (it.hasNext()) {
            ((t86) it.next()).onStop();
        }
    }

    @Override // x86
    public final void a(String str, t86 t86Var) {
        this.l0.a(str, t86Var);
    }

    @Override // x86
    public final t86 b(Class cls, String str) {
        return (t86) cls.cast(((Map) this.l0.b).get(str));
    }

    @Override // os4
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.l0.b).values().iterator();
        while (it.hasNext()) {
            ((t86) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // os4
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        Iterator it = ((Map) this.l0.b).values().iterator();
        while (it.hasNext()) {
            ((t86) it.next()).onActivityResult(i, i2, intent);
        }
    }

    @Override // os4
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.l0.b(bundle);
    }
}
