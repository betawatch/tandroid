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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class qnd extends Fragment implements ka6 {
    public static final WeakHashMap b = new WeakHashMap();
    public final cp8 a = new cp8();

    @Override // ka6
    public final void a(String str, ga6 ga6Var) {
        this.a.a(str, ga6Var);
    }

    @Override // ka6
    public final ga6 b(Class cls, String str) {
        return (ga6) cls.cast(((Map) this.a.b).get(str));
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((ga6) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // ka6
    public final Activity e() {
        return getActivity();
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((ga6) it.next()).onActivityResult(i, i2, intent);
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
        cp8 cp8Var = this.a;
        cp8Var.a = (byte) 5;
        Iterator it = ((Map) cp8Var.b).values().iterator();
        while (it.hasNext()) {
            ((ga6) it.next()).onDestroy();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        cp8 cp8Var = this.a;
        cp8Var.a = (byte) 3;
        Iterator it = ((Map) cp8Var.b).values().iterator();
        while (it.hasNext()) {
            ((ga6) it.next()).onResume();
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
        cp8 cp8Var = this.a;
        cp8Var.a = (byte) 2;
        Iterator it = ((Map) cp8Var.b).values().iterator();
        while (it.hasNext()) {
            ((ga6) it.next()).onStart();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        cp8 cp8Var = this.a;
        cp8Var.a = (byte) 4;
        Iterator it = ((Map) cp8Var.b).values().iterator();
        while (it.hasNext()) {
            ((ga6) it.next()).onStop();
        }
    }
}
