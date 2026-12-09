// default package

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class j1e extends qs4 implements z86 {
    public static final WeakHashMap m0 = new WeakHashMap();
    public final qm8 l0 = new qm8();

    @Override // qs4
    public final void A() {
        this.V = true;
        qm8 qm8Var = this.l0;
        qm8Var.a = (byte) 5;
        Iterator it = ((Map) qm8Var.b).values().iterator();
        while (it.hasNext()) {
            ((v86) it.next()).onDestroy();
        }
    }

    @Override // qs4
    public final void F() {
        this.V = true;
        qm8 qm8Var = this.l0;
        qm8Var.a = (byte) 3;
        Iterator it = ((Map) qm8Var.b).values().iterator();
        while (it.hasNext()) {
            ((v86) it.next()).onResume();
        }
    }

    @Override // qs4
    public final void G(Bundle bundle) {
        this.l0.c(bundle);
    }

    @Override // qs4
    public final void H() {
        this.V = true;
        qm8 qm8Var = this.l0;
        qm8Var.a = (byte) 2;
        Iterator it = ((Map) qm8Var.b).values().iterator();
        while (it.hasNext()) {
            ((v86) it.next()).onStart();
        }
    }

    @Override // qs4
    public final void I() {
        this.V = true;
        qm8 qm8Var = this.l0;
        qm8Var.a = (byte) 4;
        Iterator it = ((Map) qm8Var.b).values().iterator();
        while (it.hasNext()) {
            ((v86) it.next()).onStop();
        }
    }

    @Override // z86
    public final void a(String str, v86 v86Var) {
        this.l0.a(str, v86Var);
    }

    @Override // z86
    public final v86 b(Class cls, String str) {
        return (v86) cls.cast(((Map) this.l0.b).get(str));
    }

    @Override // qs4
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.l0.b).values().iterator();
        while (it.hasNext()) {
            ((v86) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // qs4
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        Iterator it = ((Map) this.l0.b).values().iterator();
        while (it.hasNext()) {
            ((v86) it.next()).onActivityResult(i, i2, intent);
        }
    }

    @Override // qs4
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.l0.b(bundle);
    }
}
