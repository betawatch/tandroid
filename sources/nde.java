// default package

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class nde extends ax4 implements cf6 {
    public static final WeakHashMap p0 = new WeakHashMap();
    public final cu8 o0 = new cu8();

    @Override // ax4
    public final void A() {
        this.Y = true;
        cu8 cu8Var = this.o0;
        cu8Var.a = (byte) 5;
        Iterator it = ((Map) cu8Var.b).values().iterator();
        while (it.hasNext()) {
            ((ye6) it.next()).onDestroy();
        }
    }

    @Override // ax4
    public final void F() {
        this.Y = true;
        cu8 cu8Var = this.o0;
        cu8Var.a = (byte) 3;
        Iterator it = ((Map) cu8Var.b).values().iterator();
        while (it.hasNext()) {
            ((ye6) it.next()).onResume();
        }
    }

    @Override // ax4
    public final void G(Bundle bundle) {
        this.o0.c(bundle);
    }

    @Override // ax4
    public final void H() {
        this.Y = true;
        cu8 cu8Var = this.o0;
        cu8Var.a = (byte) 2;
        Iterator it = ((Map) cu8Var.b).values().iterator();
        while (it.hasNext()) {
            ((ye6) it.next()).onStart();
        }
    }

    @Override // ax4
    public final void I() {
        this.Y = true;
        cu8 cu8Var = this.o0;
        cu8Var.a = (byte) 4;
        Iterator it = ((Map) cu8Var.b).values().iterator();
        while (it.hasNext()) {
            ((ye6) it.next()).onStop();
        }
    }

    @Override // cf6
    public final void a(String str, ye6 ye6Var) {
        this.o0.a(str, ye6Var);
    }

    @Override // cf6
    public final ye6 b(Class cls, String str) {
        return (ye6) cls.cast(((Map) this.o0.b).get(str));
    }

    @Override // ax4
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.o0.b).values().iterator();
        while (it.hasNext()) {
            ((ye6) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // ax4
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        Iterator it = ((Map) this.o0.b).values().iterator();
        while (it.hasNext()) {
            ((ye6) it.next()).onActivityResult(i, i2, intent);
        }
    }

    @Override // ax4
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.o0.b(bundle);
    }
}
