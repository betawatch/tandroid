// default package

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class q0e extends ks4 implements s76 {
    public static final WeakHashMap m0 = new WeakHashMap();
    public final jl8 l0 = new jl8();

    @Override // ks4
    public final void A() {
        this.V = true;
        jl8 jl8Var = this.l0;
        jl8Var.a = (byte) 5;
        Iterator it = ((Map) jl8Var.b).values().iterator();
        while (it.hasNext()) {
            ((o76) it.next()).onDestroy();
        }
    }

    @Override // ks4
    public final void F() {
        this.V = true;
        jl8 jl8Var = this.l0;
        jl8Var.a = (byte) 3;
        Iterator it = ((Map) jl8Var.b).values().iterator();
        while (it.hasNext()) {
            ((o76) it.next()).onResume();
        }
    }

    @Override // ks4
    public final void G(Bundle bundle) {
        this.l0.c(bundle);
    }

    @Override // ks4
    public final void H() {
        this.V = true;
        jl8 jl8Var = this.l0;
        jl8Var.a = (byte) 2;
        Iterator it = ((Map) jl8Var.b).values().iterator();
        while (it.hasNext()) {
            ((o76) it.next()).onStart();
        }
    }

    @Override // ks4
    public final void I() {
        this.V = true;
        jl8 jl8Var = this.l0;
        jl8Var.a = (byte) 4;
        Iterator it = ((Map) jl8Var.b).values().iterator();
        while (it.hasNext()) {
            ((o76) it.next()).onStop();
        }
    }

    @Override // s76
    public final void a(String str, o76 o76Var) {
        this.l0.a(str, o76Var);
    }

    @Override // s76
    public final o76 b(Class cls, String str) {
        return (o76) cls.cast(((Map) this.l0.b).get(str));
    }

    @Override // ks4
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.l0.b).values().iterator();
        while (it.hasNext()) {
            ((o76) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // ks4
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        Iterator it = ((Map) this.l0.b).values().iterator();
        while (it.hasNext()) {
            ((o76) it.next()).onActivityResult(i, i2, intent);
        }
    }

    @Override // ks4
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.l0.b(bundle);
    }
}
