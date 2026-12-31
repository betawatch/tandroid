// default package

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class a1h extends mr4 implements u66 {
    public static final WeakHashMap p0 = new WeakHashMap();
    public final yj8 o0 = new yj8();

    @Override // mr4
    public final void A() {
        this.Y = true;
        yj8 yj8Var = this.o0;
        yj8Var.a = (byte) 5;
        Iterator it = ((Map) yj8Var.b).values().iterator();
        while (it.hasNext()) {
            ((q66) it.next()).onDestroy();
        }
    }

    @Override // mr4
    public final void F() {
        this.Y = true;
        yj8 yj8Var = this.o0;
        yj8Var.a = (byte) 3;
        Iterator it = ((Map) yj8Var.b).values().iterator();
        while (it.hasNext()) {
            ((q66) it.next()).onResume();
        }
    }

    @Override // mr4
    public final void G(Bundle bundle) {
        this.o0.c(bundle);
    }

    @Override // mr4
    public final void H() {
        this.Y = true;
        yj8 yj8Var = this.o0;
        yj8Var.a = (byte) 2;
        Iterator it = ((Map) yj8Var.b).values().iterator();
        while (it.hasNext()) {
            ((q66) it.next()).onStart();
        }
    }

    @Override // mr4
    public final void I() {
        this.Y = true;
        yj8 yj8Var = this.o0;
        yj8Var.a = (byte) 4;
        Iterator it = ((Map) yj8Var.b).values().iterator();
        while (it.hasNext()) {
            ((q66) it.next()).onStop();
        }
    }

    @Override // u66
    public final void a(String str, q66 q66Var) {
        this.o0.a(str, q66Var);
    }

    @Override // u66
    public final q66 b(Class cls, String str) {
        return (q66) cls.cast(((Map) this.o0.b).get(str));
    }

    @Override // mr4
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.o0.b).values().iterator();
        while (it.hasNext()) {
            ((q66) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // mr4
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        Iterator it = ((Map) this.o0.b).values().iterator();
        while (it.hasNext()) {
            ((q66) it.next()).onActivityResult(i, i2, intent);
        }
    }

    @Override // mr4
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.o0.b(bundle);
    }
}
