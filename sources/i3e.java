// default package

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class i3e extends et4 implements y96 {
    public static final WeakHashMap m0 = new WeakHashMap();
    public final mn8 l0 = new mn8();

    @Override // et4
    public final void A() {
        this.V = true;
        mn8 mn8Var = this.l0;
        mn8Var.a = (byte) 5;
        Iterator it = ((Map) mn8Var.b).values().iterator();
        while (it.hasNext()) {
            ((u96) it.next()).onDestroy();
        }
    }

    @Override // et4
    public final void F() {
        this.V = true;
        mn8 mn8Var = this.l0;
        mn8Var.a = (byte) 3;
        Iterator it = ((Map) mn8Var.b).values().iterator();
        while (it.hasNext()) {
            ((u96) it.next()).onResume();
        }
    }

    @Override // et4
    public final void G(Bundle bundle) {
        this.l0.c(bundle);
    }

    @Override // et4
    public final void H() {
        this.V = true;
        mn8 mn8Var = this.l0;
        mn8Var.a = (byte) 2;
        Iterator it = ((Map) mn8Var.b).values().iterator();
        while (it.hasNext()) {
            ((u96) it.next()).onStart();
        }
    }

    @Override // et4
    public final void I() {
        this.V = true;
        mn8 mn8Var = this.l0;
        mn8Var.a = (byte) 4;
        Iterator it = ((Map) mn8Var.b).values().iterator();
        while (it.hasNext()) {
            ((u96) it.next()).onStop();
        }
    }

    @Override // y96
    public final void a(String str, u96 u96Var) {
        this.l0.a(str, u96Var);
    }

    @Override // y96
    public final u96 b(Class cls, String str) {
        return (u96) cls.cast(((Map) this.l0.b).get(str));
    }

    @Override // et4
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.l0.b).values().iterator();
        while (it.hasNext()) {
            ((u96) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // et4
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        Iterator it = ((Map) this.l0.b).values().iterator();
        while (it.hasNext()) {
            ((u96) it.next()).onActivityResult(i, i2, intent);
        }
    }

    @Override // et4
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.l0.b(bundle);
    }
}
