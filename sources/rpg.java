// default package

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class rpg extends zt4 implements ba6 {
    public static final WeakHashMap p0 = new WeakHashMap();
    public final an8 o0 = new an8();

    @Override // zt4
    public final void A() {
        this.Y = true;
        an8 an8Var = this.o0;
        an8Var.a = (byte) 5;
        Iterator it = ((Map) an8Var.b).values().iterator();
        while (it.hasNext()) {
            ((x96) it.next()).onDestroy();
        }
    }

    @Override // zt4
    public final void F() {
        this.Y = true;
        an8 an8Var = this.o0;
        an8Var.a = (byte) 3;
        Iterator it = ((Map) an8Var.b).values().iterator();
        while (it.hasNext()) {
            ((x96) it.next()).onResume();
        }
    }

    @Override // zt4
    public final void G(Bundle bundle) {
        this.o0.c(bundle);
    }

    @Override // zt4
    public final void H() {
        this.Y = true;
        an8 an8Var = this.o0;
        an8Var.a = (byte) 2;
        Iterator it = ((Map) an8Var.b).values().iterator();
        while (it.hasNext()) {
            ((x96) it.next()).onStart();
        }
    }

    @Override // zt4
    public final void I() {
        this.Y = true;
        an8 an8Var = this.o0;
        an8Var.a = (byte) 4;
        Iterator it = ((Map) an8Var.b).values().iterator();
        while (it.hasNext()) {
            ((x96) it.next()).onStop();
        }
    }

    @Override // ba6
    public final void a(String str, x96 x96Var) {
        this.o0.a(str, x96Var);
    }

    @Override // ba6
    public final x96 b(Class cls, String str) {
        return (x96) cls.cast(((Map) this.o0.b).get(str));
    }

    @Override // zt4
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.o0.b).values().iterator();
        while (it.hasNext()) {
            ((x96) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // zt4
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        Iterator it = ((Map) this.o0.b).values().iterator();
        while (it.hasNext()) {
            ((x96) it.next()).onActivityResult(i, i2, intent);
        }
    }

    @Override // zt4
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.o0.b(bundle);
    }
}
