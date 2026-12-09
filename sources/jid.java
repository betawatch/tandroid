// default package

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class jid extends Fragment implements z86 {
    public static final WeakHashMap b = new WeakHashMap();
    public final qm8 a = new qm8();

    @Override // z86
    public final void a(String str, v86 v86Var) {
        this.a.a(str, v86Var);
    }

    @Override // z86
    public final v86 b(Class cls, String str) {
        return (v86) cls.cast(((Map) this.a.b).get(str));
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((v86) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // z86
    public final Activity e() {
        return getActivity();
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((v86) it.next()).onActivityResult(i, i2, intent);
        }
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.a.b(bundle);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        qm8 qm8Var = this.a;
        qm8Var.a = (byte) 5;
        Iterator it = ((Map) qm8Var.b).values().iterator();
        while (it.hasNext()) {
            ((v86) it.next()).onDestroy();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        qm8 qm8Var = this.a;
        qm8Var.a = (byte) 3;
        Iterator it = ((Map) qm8Var.b).values().iterator();
        while (it.hasNext()) {
            ((v86) it.next()).onResume();
        }
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.a.c(bundle);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        qm8 qm8Var = this.a;
        qm8Var.a = (byte) 2;
        Iterator it = ((Map) qm8Var.b).values().iterator();
        while (it.hasNext()) {
            ((v86) it.next()).onStart();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        qm8 qm8Var = this.a;
        qm8Var.a = (byte) 4;
        Iterator it = ((Map) qm8Var.b).values().iterator();
        while (it.hasNext()) {
            ((v86) it.next()).onStop();
        }
    }
}
