// default package

import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class m0e extends is4 implements n76 {
    public static final WeakHashMap m0 = new WeakHashMap();
    public final cl8 l0 = new cl8();

    @Override // is4
    public final void A() {
        this.V = true;
        cl8 cl8Var = this.l0;
        cl8Var.a = (byte) 5;
        Iterator it = ((Map) cl8Var.b).values().iterator();
        while (it.hasNext()) {
            ((j76) it.next()).onDestroy();
        }
    }

    @Override // is4
    public final void F() {
        this.V = true;
        cl8 cl8Var = this.l0;
        cl8Var.a = (byte) 3;
        Iterator it = ((Map) cl8Var.b).values().iterator();
        while (it.hasNext()) {
            ((j76) it.next()).onResume();
        }
    }

    @Override // is4
    public final void G(Bundle bundle) {
        this.l0.c(bundle);
    }

    @Override // is4
    public final void H() {
        this.V = true;
        cl8 cl8Var = this.l0;
        cl8Var.a = (byte) 2;
        Iterator it = ((Map) cl8Var.b).values().iterator();
        while (it.hasNext()) {
            ((j76) it.next()).onStart();
        }
    }

    @Override // is4
    public final void I() {
        this.V = true;
        cl8 cl8Var = this.l0;
        cl8Var.a = (byte) 4;
        Iterator it = ((Map) cl8Var.b).values().iterator();
        while (it.hasNext()) {
            ((j76) it.next()).onStop();
        }
    }

    @Override // n76
    public final void a(String str, j76 j76Var) {
        this.l0.a(str, j76Var);
    }

    @Override // n76
    public final j76 b(Class cls, String str) {
        return (j76) cls.cast(((Map) this.l0.b).get(str));
    }

    @Override // is4
    public final void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.i(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.l0.b).values().iterator();
        while (it.hasNext()) {
            ((j76) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // is4
    public final void x(int i, int i2, Intent intent) {
        super.x(i, i2, intent);
        Iterator it = ((Map) this.l0.b).values().iterator();
        while (it.hasNext()) {
            ((j76) it.next()).onActivityResult(i, i2, intent);
        }
    }

    @Override // is4
    public final void z(Bundle bundle) {
        super.z(bundle);
        this.l0.b(bundle);
    }
}
