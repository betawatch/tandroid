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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class bid extends Fragment implements x86 {
    public static final WeakHashMap b = new WeakHashMap();
    public final gm8 a = new gm8();

    @Override // x86
    public final void a(String str, t86 t86Var) {
        this.a.a(str, t86Var);
    }

    @Override // x86
    public final t86 b(Class cls, String str) {
        return (t86) cls.cast(((Map) this.a.b).get(str));
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((t86) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // x86
    public final Activity e() {
        return getActivity();
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((t86) it.next()).onActivityResult(i, i2, intent);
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
        gm8 gm8Var = this.a;
        gm8Var.a = (byte) 5;
        Iterator it = ((Map) gm8Var.b).values().iterator();
        while (it.hasNext()) {
            ((t86) it.next()).onDestroy();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        gm8 gm8Var = this.a;
        gm8Var.a = (byte) 3;
        Iterator it = ((Map) gm8Var.b).values().iterator();
        while (it.hasNext()) {
            ((t86) it.next()).onResume();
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
        gm8 gm8Var = this.a;
        gm8Var.a = (byte) 2;
        Iterator it = ((Map) gm8Var.b).values().iterator();
        while (it.hasNext()) {
            ((t86) it.next()).onStart();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        gm8 gm8Var = this.a;
        gm8Var.a = (byte) 4;
        Iterator it = ((Map) gm8Var.b).values().iterator();
        while (it.hasNext()) {
            ((t86) it.next()).onStop();
        }
    }
}
