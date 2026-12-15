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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ekd extends Fragment implements v96 {
    public static final WeakHashMap b = new WeakHashMap();
    public final jn8 a = new jn8();

    @Override // v96
    public final void a(String str, r96 r96Var) {
        this.a.a(str, r96Var);
    }

    @Override // v96
    public final r96 b(Class cls, String str) {
        return (r96) cls.cast(((Map) this.a.b).get(str));
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((r96) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // v96
    public final Activity e() {
        return getActivity();
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((r96) it.next()).onActivityResult(i, i2, intent);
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
        jn8 jn8Var = this.a;
        jn8Var.a = (byte) 5;
        Iterator it = ((Map) jn8Var.b).values().iterator();
        while (it.hasNext()) {
            ((r96) it.next()).onDestroy();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        jn8 jn8Var = this.a;
        jn8Var.a = (byte) 3;
        Iterator it = ((Map) jn8Var.b).values().iterator();
        while (it.hasNext()) {
            ((r96) it.next()).onResume();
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
        jn8 jn8Var = this.a;
        jn8Var.a = (byte) 2;
        Iterator it = ((Map) jn8Var.b).values().iterator();
        while (it.hasNext()) {
            ((r96) it.next()).onStart();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        jn8 jn8Var = this.a;
        jn8Var.a = (byte) 4;
        Iterator it = ((Map) jn8Var.b).values().iterator();
        while (it.hasNext()) {
            ((r96) it.next()).onStop();
        }
    }
}
