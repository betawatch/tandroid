// default package

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class mtg extends au4 implements fa6 {
    public static final WeakHashMap p0 = new WeakHashMap();
    public final so8 o0 = new so8();

    @Override // au4
    public final void A() {
        this.Y = true;
        so8 so8Var = this.o0;
        so8Var.a = (byte) 5;
        Iterator it = ((Map) so8Var.b).values().iterator();
        while (it.hasNext()) {
            ((ba6) it.next()).onDestroy();
        }
    }

    @Override // au4
    public final void F() {
        this.Y = true;
        so8 so8Var = this.o0;
        so8Var.a = (byte) 3;
        Iterator it = ((Map) so8Var.b).values().iterator();
        while (it.hasNext()) {
            ((ba6) it.next()).onResume();
        }
    }

    @Override // au4
    public final void G(Bundle bundle) {
        this.o0.c(bundle);
    }

    @Override // au4
    public final void H() {
        this.Y = true;
        so8 so8Var = this.o0;
        so8Var.a = (byte) 2;
        Iterator it = ((Map) so8Var.b).values().iterator();
        while (it.hasNext()) {
            ((ba6) it.next()).onStart();
        }
    }

    @Override // au4
    public final void I() {
        this.Y = true;
        so8 so8Var = this.o0;
        so8Var.a = (byte) 4;
        Iterator it = ((Map) so8Var.b).values().iterator();
        while (it.hasNext()) {
            ((ba6) it.next()).onStop();
        }
    }

    @Override // fa6
    public final void a(String str, ba6 ba6Var) {
        this.o0.a(str, ba6Var);
    }

    @Override // fa6
    public final ba6 b(Class cls, String str) {
        return (ba6) cls.cast(((Map) this.o0.b).get(str));
    }

    @Override // au4
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.o0.b).values().iterator();
        while (it.hasNext()) {
            ((ba6) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // au4
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        Iterator it = ((Map) this.o0.b).values().iterator();
        while (it.hasNext()) {
            ((ba6) it.next()).onActivityResult(i, i2, intent);
        }
    }

    @Override // au4
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.o0.b(bundle);
    }
}
