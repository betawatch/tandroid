// default package

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class nvd extends jq4 implements d56 {
    public static final WeakHashMap m0 = new WeakHashMap();
    public final ah8 l0 = new ah8();

    @Override // jq4
    public final void A() {
        this.V = true;
        ah8 ah8Var = this.l0;
        ah8Var.a = (byte) 5;
        Iterator it = ((Map) ah8Var.b).values().iterator();
        while (it.hasNext()) {
            ((z46) it.next()).onDestroy();
        }
    }

    @Override // jq4
    public final void F() {
        this.V = true;
        ah8 ah8Var = this.l0;
        ah8Var.a = (byte) 3;
        Iterator it = ((Map) ah8Var.b).values().iterator();
        while (it.hasNext()) {
            ((z46) it.next()).onResume();
        }
    }

    @Override // jq4
    public final void G(Bundle bundle) {
        this.l0.c(bundle);
    }

    @Override // jq4
    public final void H() {
        this.V = true;
        ah8 ah8Var = this.l0;
        ah8Var.a = (byte) 2;
        Iterator it = ((Map) ah8Var.b).values().iterator();
        while (it.hasNext()) {
            ((z46) it.next()).onStart();
        }
    }

    @Override // jq4
    public final void I() {
        this.V = true;
        ah8 ah8Var = this.l0;
        ah8Var.a = (byte) 4;
        Iterator it = ((Map) ah8Var.b).values().iterator();
        while (it.hasNext()) {
            ((z46) it.next()).onStop();
        }
    }

    @Override // d56
    public final void a(String str, z46 z46Var) {
        this.l0.a(str, z46Var);
    }

    @Override // d56
    public final z46 b(Class cls, String str) {
        return (z46) cls.cast(((Map) this.l0.b).get(str));
    }

    @Override // jq4
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.l0.b).values().iterator();
        while (it.hasNext()) {
            ((z46) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // jq4
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        Iterator it = ((Map) this.l0.b).values().iterator();
        while (it.hasNext()) {
            ((z46) it.next()).onActivityResult(i, i2, intent);
        }
    }

    @Override // jq4
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.l0.b(bundle);
    }
}
