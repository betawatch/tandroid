// default package

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class g3e extends et4 implements w96 {
    public static final WeakHashMap m0 = new WeakHashMap();
    public final kn8 l0 = new kn8();

    @Override // et4
    public final void A() {
        this.V = true;
        kn8 kn8Var = this.l0;
        kn8Var.a = (byte) 5;
        Iterator it = ((Map) kn8Var.b).values().iterator();
        while (it.hasNext()) {
            ((s96) it.next()).onDestroy();
        }
    }

    @Override // et4
    public final void F() {
        this.V = true;
        kn8 kn8Var = this.l0;
        kn8Var.a = (byte) 3;
        Iterator it = ((Map) kn8Var.b).values().iterator();
        while (it.hasNext()) {
            ((s96) it.next()).onResume();
        }
    }

    @Override // et4
    public final void G(Bundle bundle) {
        this.l0.c(bundle);
    }

    @Override // et4
    public final void H() {
        this.V = true;
        kn8 kn8Var = this.l0;
        kn8Var.a = (byte) 2;
        Iterator it = ((Map) kn8Var.b).values().iterator();
        while (it.hasNext()) {
            ((s96) it.next()).onStart();
        }
    }

    @Override // et4
    public final void I() {
        this.V = true;
        kn8 kn8Var = this.l0;
        kn8Var.a = (byte) 4;
        Iterator it = ((Map) kn8Var.b).values().iterator();
        while (it.hasNext()) {
            ((s96) it.next()).onStop();
        }
    }

    @Override // w96
    public final void a(String str, s96 s96Var) {
        this.l0.a(str, s96Var);
    }

    @Override // w96
    public final s96 b(Class cls, String str) {
        return (s96) cls.cast(((Map) this.l0.b).get(str));
    }

    @Override // et4
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.l0.b).values().iterator();
        while (it.hasNext()) {
            ((s96) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // et4
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        Iterator it = ((Map) this.l0.b).values().iterator();
        while (it.hasNext()) {
            ((s96) it.next()).onActivityResult(i, i2, intent);
        }
    }

    @Override // et4
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.l0.b(bundle);
    }
}
