// default package

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class r6e extends et4 implements ka6 {
    public static final WeakHashMap m0 = new WeakHashMap();
    public final cp8 l0 = new cp8();

    @Override // et4
    public final void A() {
        this.V = true;
        cp8 cp8Var = this.l0;
        cp8Var.a = (byte) 5;
        Iterator it = ((Map) cp8Var.b).values().iterator();
        while (it.hasNext()) {
            ((ga6) it.next()).onDestroy();
        }
    }

    @Override // et4
    public final void F() {
        this.V = true;
        cp8 cp8Var = this.l0;
        cp8Var.a = (byte) 3;
        Iterator it = ((Map) cp8Var.b).values().iterator();
        while (it.hasNext()) {
            ((ga6) it.next()).onResume();
        }
    }

    @Override // et4
    public final void G(Bundle bundle) {
        this.l0.c(bundle);
    }

    @Override // et4
    public final void H() {
        this.V = true;
        cp8 cp8Var = this.l0;
        cp8Var.a = (byte) 2;
        Iterator it = ((Map) cp8Var.b).values().iterator();
        while (it.hasNext()) {
            ((ga6) it.next()).onStart();
        }
    }

    @Override // et4
    public final void I() {
        this.V = true;
        cp8 cp8Var = this.l0;
        cp8Var.a = (byte) 4;
        Iterator it = ((Map) cp8Var.b).values().iterator();
        while (it.hasNext()) {
            ((ga6) it.next()).onStop();
        }
    }

    @Override // ka6
    public final void a(String str, ga6 ga6Var) {
        this.l0.a(str, ga6Var);
    }

    @Override // ka6
    public final ga6 b(Class cls, String str) {
        return (ga6) cls.cast(((Map) this.l0.b).get(str));
    }

    @Override // et4
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.l0.b).values().iterator();
        while (it.hasNext()) {
            ((ga6) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // et4
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        Iterator it = ((Map) this.l0.b).values().iterator();
        while (it.hasNext()) {
            ((ga6) it.next()).onActivityResult(i, i2, intent);
        }
    }

    @Override // et4
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.l0.b(bundle);
    }
}
