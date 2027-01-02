// default package

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class t0h extends sp4 implements p46 {
    public static final WeakHashMap p0 = new WeakHashMap();
    public final eh8 o0 = new eh8();

    @Override // sp4
    public final void A() {
        this.Y = true;
        eh8 eh8Var = this.o0;
        eh8Var.a = (byte) 5;
        Iterator it = ((Map) eh8Var.b).values().iterator();
        while (it.hasNext()) {
            ((l46) it.next()).onDestroy();
        }
    }

    @Override // sp4
    public final void F() {
        this.Y = true;
        eh8 eh8Var = this.o0;
        eh8Var.a = (byte) 3;
        Iterator it = ((Map) eh8Var.b).values().iterator();
        while (it.hasNext()) {
            ((l46) it.next()).onResume();
        }
    }

    @Override // sp4
    public final void G(Bundle bundle) {
        this.o0.c(bundle);
    }

    @Override // sp4
    public final void H() {
        this.Y = true;
        eh8 eh8Var = this.o0;
        eh8Var.a = (byte) 2;
        Iterator it = ((Map) eh8Var.b).values().iterator();
        while (it.hasNext()) {
            ((l46) it.next()).onStart();
        }
    }

    @Override // sp4
    public final void I() {
        this.Y = true;
        eh8 eh8Var = this.o0;
        eh8Var.a = (byte) 4;
        Iterator it = ((Map) eh8Var.b).values().iterator();
        while (it.hasNext()) {
            ((l46) it.next()).onStop();
        }
    }

    @Override // p46
    public final void a(String str, l46 l46Var) {
        this.o0.a(str, l46Var);
    }

    @Override // p46
    public final l46 b(Class cls, String str) {
        return (l46) cls.cast(((Map) this.o0.b).get(str));
    }

    @Override // sp4
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.o0.b).values().iterator();
        while (it.hasNext()) {
            ((l46) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // sp4
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        Iterator it = ((Map) this.o0.b).values().iterator();
        while (it.hasNext()) {
            ((l46) it.next()).onActivityResult(i, i2, intent);
        }
    }

    @Override // sp4
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.o0.b(bundle);
    }
}
