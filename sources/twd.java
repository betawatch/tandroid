// default package

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class twd extends jq4 implements l56 {
    public static final WeakHashMap m0 = new WeakHashMap();
    public final zh8 l0 = new zh8();

    @Override // jq4
    public final void A() {
        this.V = true;
        zh8 zh8Var = this.l0;
        zh8Var.a = (byte) 5;
        Iterator it = ((Map) zh8Var.b).values().iterator();
        while (it.hasNext()) {
            ((h56) it.next()).onDestroy();
        }
    }

    @Override // jq4
    public final void F() {
        this.V = true;
        zh8 zh8Var = this.l0;
        zh8Var.a = (byte) 3;
        Iterator it = ((Map) zh8Var.b).values().iterator();
        while (it.hasNext()) {
            ((h56) it.next()).onResume();
        }
    }

    @Override // jq4
    public final void G(Bundle bundle) {
        this.l0.c(bundle);
    }

    @Override // jq4
    public final void H() {
        this.V = true;
        zh8 zh8Var = this.l0;
        zh8Var.a = (byte) 2;
        Iterator it = ((Map) zh8Var.b).values().iterator();
        while (it.hasNext()) {
            ((h56) it.next()).onStart();
        }
    }

    @Override // jq4
    public final void I() {
        this.V = true;
        zh8 zh8Var = this.l0;
        zh8Var.a = (byte) 4;
        Iterator it = ((Map) zh8Var.b).values().iterator();
        while (it.hasNext()) {
            ((h56) it.next()).onStop();
        }
    }

    @Override // l56
    public final void a(String str, h56 h56Var) {
        this.l0.a(str, h56Var);
    }

    @Override // l56
    public final h56 b(Class cls, String str) {
        return (h56) cls.cast(((Map) this.l0.b).get(str));
    }

    @Override // jq4
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.l0.b).values().iterator();
        while (it.hasNext()) {
            ((h56) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // jq4
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        Iterator it = ((Map) this.l0.b).values().iterator();
        while (it.hasNext()) {
            ((h56) it.next()).onActivityResult(i, i2, intent);
        }
    }

    @Override // jq4
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.l0.b(bundle);
    }
}
