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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class qgf extends Fragment implements dg6 {
    public static final WeakHashMap b = new WeakHashMap();
    public final kv8 a = new kv8();

    @Override // dg6
    public final void a(String str, zf6 zf6Var) {
        this.a.a(str, zf6Var);
    }

    @Override // dg6
    public final zf6 b(Class cls, String str) {
        return (zf6) cls.cast(((Map) this.a.b).get(str));
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((zf6) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // dg6
    public final Activity e() {
        return getActivity();
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((zf6) it.next()).onActivityResult(i, i2, intent);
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
        kv8 kv8Var = this.a;
        kv8Var.a = (byte) 5;
        Iterator it = ((Map) kv8Var.b).values().iterator();
        while (it.hasNext()) {
            ((zf6) it.next()).onDestroy();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        kv8 kv8Var = this.a;
        kv8Var.a = (byte) 3;
        Iterator it = ((Map) kv8Var.b).values().iterator();
        while (it.hasNext()) {
            ((zf6) it.next()).onResume();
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
        kv8 kv8Var = this.a;
        kv8Var.a = (byte) 2;
        Iterator it = ((Map) kv8Var.b).values().iterator();
        while (it.hasNext()) {
            ((zf6) it.next()).onStart();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        kv8 kv8Var = this.a;
        kv8Var.a = (byte) 4;
        Iterator it = ((Map) kv8Var.b).values().iterator();
        while (it.hasNext()) {
            ((zf6) it.next()).onStop();
        }
    }
}
