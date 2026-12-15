// default package

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class e3e extends dt4 implements v96 {
    public static final WeakHashMap m0 = new WeakHashMap();
    public final jn8 l0 = new jn8();

    @Override // dt4
    public final void A() {
        this.V = true;
        jn8 jn8Var = this.l0;
        jn8Var.a = (byte) 5;
        Iterator it = ((Map) jn8Var.b).values().iterator();
        while (it.hasNext()) {
            ((r96) it.next()).onDestroy();
        }
    }

    @Override // dt4
    public final void F() {
        this.V = true;
        jn8 jn8Var = this.l0;
        jn8Var.a = (byte) 3;
        Iterator it = ((Map) jn8Var.b).values().iterator();
        while (it.hasNext()) {
            ((r96) it.next()).onResume();
        }
    }

    @Override // dt4
    public final void G(Bundle bundle) {
        this.l0.c(bundle);
    }

    @Override // dt4
    public final void H() {
        this.V = true;
        jn8 jn8Var = this.l0;
        jn8Var.a = (byte) 2;
        Iterator it = ((Map) jn8Var.b).values().iterator();
        while (it.hasNext()) {
            ((r96) it.next()).onStart();
        }
    }

    @Override // dt4
    public final void I() {
        this.V = true;
        jn8 jn8Var = this.l0;
        jn8Var.a = (byte) 4;
        Iterator it = ((Map) jn8Var.b).values().iterator();
        while (it.hasNext()) {
            ((r96) it.next()).onStop();
        }
    }

    @Override // v96
    public final void a(String str, r96 r96Var) {
        this.l0.a(str, r96Var);
    }

    @Override // v96
    public final r96 b(Class cls, String str) {
        return (r96) cls.cast(((Map) this.l0.b).get(str));
    }

    @Override // dt4
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.l0.b).values().iterator();
        while (it.hasNext()) {
            ((r96) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // dt4
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        Iterator it = ((Map) this.l0.b).values().iterator();
        while (it.hasNext()) {
            ((r96) it.next()).onActivityResult(i, i2, intent);
        }
    }

    @Override // dt4
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.l0.b(bundle);
    }
}
