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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class bff extends Fragment implements bg6 {
    public static final WeakHashMap b = new WeakHashMap();
    public final ku8 a = new ku8();

    @Override // bg6
    public final void a(String str, xf6 xf6Var) {
        this.a.a(str, xf6Var);
    }

    @Override // bg6
    public final xf6 b(Class cls, String str) {
        return (xf6) cls.cast(((Map) this.a.b).get(str));
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((xf6) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // bg6
    public final Activity e() {
        return getActivity();
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((xf6) it.next()).onActivityResult(i, i2, intent);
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
        ku8 ku8Var = this.a;
        ku8Var.a = (byte) 5;
        Iterator it = ((Map) ku8Var.b).values().iterator();
        while (it.hasNext()) {
            ((xf6) it.next()).onDestroy();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        ku8 ku8Var = this.a;
        ku8Var.a = (byte) 3;
        Iterator it = ((Map) ku8Var.b).values().iterator();
        while (it.hasNext()) {
            ((xf6) it.next()).onResume();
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
        ku8 ku8Var = this.a;
        ku8Var.a = (byte) 2;
        Iterator it = ((Map) ku8Var.b).values().iterator();
        while (it.hasNext()) {
            ((xf6) it.next()).onStart();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        ku8 ku8Var = this.a;
        ku8Var.a = (byte) 4;
        Iterator it = ((Map) ku8Var.b).values().iterator();
        while (it.hasNext()) {
            ((xf6) it.next()).onStop();
        }
    }
}
