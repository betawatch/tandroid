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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class kxd extends Fragment implements lg6 {
    public static final WeakHashMap b = new WeakHashMap();
    public final ov8 a = new ov8();

    @Override // lg6
    public final void a(String str, hg6 hg6Var) {
        this.a.a(str, hg6Var);
    }

    @Override // lg6
    public final hg6 b(Class cls, String str) {
        return (hg6) cls.cast(((Map) this.a.b).get(str));
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((hg6) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // lg6
    public final Activity e() {
        return getActivity();
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((hg6) it.next()).onActivityResult(i, i2, intent);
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
        ov8 ov8Var = this.a;
        ov8Var.a = (byte) 5;
        Iterator it = ((Map) ov8Var.b).values().iterator();
        while (it.hasNext()) {
            ((hg6) it.next()).onDestroy();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        ov8 ov8Var = this.a;
        ov8Var.a = (byte) 3;
        Iterator it = ((Map) ov8Var.b).values().iterator();
        while (it.hasNext()) {
            ((hg6) it.next()).onResume();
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
        ov8 ov8Var = this.a;
        ov8Var.a = (byte) 2;
        Iterator it = ((Map) ov8Var.b).values().iterator();
        while (it.hasNext()) {
            ((hg6) it.next()).onStart();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        ov8 ov8Var = this.a;
        ov8Var.a = (byte) 4;
        Iterator it = ((Map) ov8Var.b).values().iterator();
        while (it.hasNext()) {
            ((hg6) it.next()).onStop();
        }
    }
}
