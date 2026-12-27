// default package

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class kzf extends yx4 implements dg6 {
    public static final WeakHashMap p0 = new WeakHashMap();
    public final kv8 o0 = new kv8();

    @Override // yx4
    public final void A() {
        this.Y = true;
        kv8 kv8Var = this.o0;
        kv8Var.a = (byte) 5;
        Iterator it = ((Map) kv8Var.b).values().iterator();
        while (it.hasNext()) {
            ((zf6) it.next()).onDestroy();
        }
    }

    @Override // yx4
    public final void F() {
        this.Y = true;
        kv8 kv8Var = this.o0;
        kv8Var.a = (byte) 3;
        Iterator it = ((Map) kv8Var.b).values().iterator();
        while (it.hasNext()) {
            ((zf6) it.next()).onResume();
        }
    }

    @Override // yx4
    public final void G(Bundle bundle) {
        this.o0.c(bundle);
    }

    @Override // yx4
    public final void H() {
        this.Y = true;
        kv8 kv8Var = this.o0;
        kv8Var.a = (byte) 2;
        Iterator it = ((Map) kv8Var.b).values().iterator();
        while (it.hasNext()) {
            ((zf6) it.next()).onStart();
        }
    }

    @Override // yx4
    public final void I() {
        this.Y = true;
        kv8 kv8Var = this.o0;
        kv8Var.a = (byte) 4;
        Iterator it = ((Map) kv8Var.b).values().iterator();
        while (it.hasNext()) {
            ((zf6) it.next()).onStop();
        }
    }

    @Override // dg6
    public final void a(String str, zf6 zf6Var) {
        this.o0.a(str, zf6Var);
    }

    @Override // dg6
    public final zf6 b(Class cls, String str) {
        return (zf6) cls.cast(((Map) this.o0.b).get(str));
    }

    @Override // yx4
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.o0.b).values().iterator();
        while (it.hasNext()) {
            ((zf6) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // yx4
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        Iterator it = ((Map) this.o0.b).values().iterator();
        while (it.hasNext()) {
            ((zf6) it.next()).onActivityResult(i, i2, intent);
        }
    }

    @Override // yx4
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.o0.b(bundle);
    }
}
