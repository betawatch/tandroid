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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class gkd extends Fragment implements w96 {
    public static final WeakHashMap b = new WeakHashMap();
    public final kn8 a = new kn8();

    @Override // w96
    public final void a(String str, s96 s96Var) {
        this.a.a(str, s96Var);
    }

    @Override // w96
    public final s96 b(Class cls, String str) {
        return (s96) cls.cast(((Map) this.a.b).get(str));
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((s96) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // w96
    public final Activity e() {
        return getActivity();
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((s96) it.next()).onActivityResult(i, i2, intent);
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
        kn8 kn8Var = this.a;
        kn8Var.a = (byte) 5;
        Iterator it = ((Map) kn8Var.b).values().iterator();
        while (it.hasNext()) {
            ((s96) it.next()).onDestroy();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        kn8 kn8Var = this.a;
        kn8Var.a = (byte) 3;
        Iterator it = ((Map) kn8Var.b).values().iterator();
        while (it.hasNext()) {
            ((s96) it.next()).onResume();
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
        kn8 kn8Var = this.a;
        kn8Var.a = (byte) 2;
        Iterator it = ((Map) kn8Var.b).values().iterator();
        while (it.hasNext()) {
            ((s96) it.next()).onStart();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        kn8 kn8Var = this.a;
        kn8Var.a = (byte) 4;
        Iterator it = ((Map) kn8Var.b).values().iterator();
        while (it.hasNext()) {
            ((s96) it.next()).onStop();
        }
    }
}
