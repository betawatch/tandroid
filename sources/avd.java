// default package

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class avd extends eq4 implements i46 {
    public static final WeakHashMap m0 = new WeakHashMap();
    public final rg8 l0 = new rg8();

    @Override // eq4
    public final void A() {
        this.V = true;
        rg8 rg8Var = this.l0;
        rg8Var.a = (byte) 5;
        Iterator it = ((Map) rg8Var.b).values().iterator();
        while (it.hasNext()) {
            ((e46) it.next()).onDestroy();
        }
    }

    @Override // eq4
    public final void F() {
        this.V = true;
        rg8 rg8Var = this.l0;
        rg8Var.a = (byte) 3;
        Iterator it = ((Map) rg8Var.b).values().iterator();
        while (it.hasNext()) {
            ((e46) it.next()).onResume();
        }
    }

    @Override // eq4
    public final void G(Bundle bundle) {
        this.l0.c(bundle);
    }

    @Override // eq4
    public final void H() {
        this.V = true;
        rg8 rg8Var = this.l0;
        rg8Var.a = (byte) 2;
        Iterator it = ((Map) rg8Var.b).values().iterator();
        while (it.hasNext()) {
            ((e46) it.next()).onStart();
        }
    }

    @Override // eq4
    public final void I() {
        this.V = true;
        rg8 rg8Var = this.l0;
        rg8Var.a = (byte) 4;
        Iterator it = ((Map) rg8Var.b).values().iterator();
        while (it.hasNext()) {
            ((e46) it.next()).onStop();
        }
    }

    @Override // i46
    public final void a(String str, e46 e46Var) {
        this.l0.a(str, e46Var);
    }

    @Override // i46
    public final e46 b(Class cls, String str) {
        return (e46) cls.cast(((Map) this.l0.b).get(str));
    }

    @Override // eq4
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.l0.b).values().iterator();
        while (it.hasNext()) {
            ((e46) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // eq4
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        Iterator it = ((Map) this.l0.b).values().iterator();
        while (it.hasNext()) {
            ((e46) it.next()).onActivityResult(i, i2, intent);
        }
    }

    @Override // eq4
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.l0.b(bundle);
    }
}
