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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ncd extends Fragment implements d56 {
    public static final WeakHashMap b = new WeakHashMap();
    public final ah8 a = new ah8();

    @Override // d56
    public final void a(String str, z46 z46Var) {
        this.a.a(str, z46Var);
    }

    @Override // d56
    public final z46 b(Class cls, String str) {
        return (z46) cls.cast(((Map) this.a.b).get(str));
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((z46) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // d56
    public final Activity e() {
        return getActivity();
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((z46) it.next()).onActivityResult(i, i2, intent);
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
        ah8 ah8Var = this.a;
        ah8Var.a = (byte) 5;
        Iterator it = ((Map) ah8Var.b).values().iterator();
        while (it.hasNext()) {
            ((z46) it.next()).onDestroy();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        ah8 ah8Var = this.a;
        ah8Var.a = (byte) 3;
        Iterator it = ((Map) ah8Var.b).values().iterator();
        while (it.hasNext()) {
            ((z46) it.next()).onResume();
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
        ah8 ah8Var = this.a;
        ah8Var.a = (byte) 2;
        Iterator it = ((Map) ah8Var.b).values().iterator();
        while (it.hasNext()) {
            ((z46) it.next()).onStart();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        ah8 ah8Var = this.a;
        ah8Var.a = (byte) 4;
        Iterator it = ((Map) ah8Var.b).values().iterator();
        while (it.hasNext()) {
            ((z46) it.next()).onStop();
        }
    }
}
