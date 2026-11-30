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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class acd extends Fragment implements i46 {
    public static final WeakHashMap b = new WeakHashMap();
    public final rg8 a = new rg8();

    @Override // i46
    public final void a(String str, e46 e46Var) {
        this.a.a(str, e46Var);
    }

    @Override // i46
    public final e46 b(Class cls, String str) {
        return (e46) cls.cast(((Map) this.a.b).get(str));
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((e46) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // i46
    public final Activity e() {
        return getActivity();
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((e46) it.next()).onActivityResult(i, i2, intent);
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
        rg8 rg8Var = this.a;
        rg8Var.a = (byte) 5;
        Iterator it = ((Map) rg8Var.b).values().iterator();
        while (it.hasNext()) {
            ((e46) it.next()).onDestroy();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        rg8 rg8Var = this.a;
        rg8Var.a = (byte) 3;
        Iterator it = ((Map) rg8Var.b).values().iterator();
        while (it.hasNext()) {
            ((e46) it.next()).onResume();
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
        rg8 rg8Var = this.a;
        rg8Var.a = (byte) 2;
        Iterator it = ((Map) rg8Var.b).values().iterator();
        while (it.hasNext()) {
            ((e46) it.next()).onStart();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        rg8 rg8Var = this.a;
        rg8Var.a = (byte) 4;
        Iterator it = ((Map) rg8Var.b).values().iterator();
        while (it.hasNext()) {
            ((e46) it.next()).onStop();
        }
    }
}
