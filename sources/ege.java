// default package

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ege extends ey4 implements lg6 {
    public static final WeakHashMap p0 = new WeakHashMap();
    public final ov8 o0 = new ov8();

    @Override // ey4
    public final void A() {
        this.Y = true;
        ov8 ov8Var = this.o0;
        ov8Var.a = (byte) 5;
        Iterator it = ((Map) ov8Var.b).values().iterator();
        while (it.hasNext()) {
            ((hg6) it.next()).onDestroy();
        }
    }

    @Override // ey4
    public final void F() {
        this.Y = true;
        ov8 ov8Var = this.o0;
        ov8Var.a = (byte) 3;
        Iterator it = ((Map) ov8Var.b).values().iterator();
        while (it.hasNext()) {
            ((hg6) it.next()).onResume();
        }
    }

    @Override // ey4
    public final void G(Bundle bundle) {
        this.o0.c(bundle);
    }

    @Override // ey4
    public final void H() {
        this.Y = true;
        ov8 ov8Var = this.o0;
        ov8Var.a = (byte) 2;
        Iterator it = ((Map) ov8Var.b).values().iterator();
        while (it.hasNext()) {
            ((hg6) it.next()).onStart();
        }
    }

    @Override // ey4
    public final void I() {
        this.Y = true;
        ov8 ov8Var = this.o0;
        ov8Var.a = (byte) 4;
        Iterator it = ((Map) ov8Var.b).values().iterator();
        while (it.hasNext()) {
            ((hg6) it.next()).onStop();
        }
    }

    @Override // lg6
    public final void a(String str, hg6 hg6Var) {
        this.o0.a(str, hg6Var);
    }

    @Override // lg6
    public final hg6 b(Class cls, String str) {
        return (hg6) cls.cast(((Map) this.o0.b).get(str));
    }

    @Override // ey4
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.o0.b).values().iterator();
        while (it.hasNext()) {
            ((hg6) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // ey4
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        Iterator it = ((Map) this.o0.b).values().iterator();
        while (it.hasNext()) {
            ((hg6) it.next()).onActivityResult(i, i2, intent);
        }
    }

    @Override // ey4
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.o0.b(bundle);
    }
}
