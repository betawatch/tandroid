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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class tdd extends Fragment implements l56 {
    public static final WeakHashMap b = new WeakHashMap();
    public final zh8 a = new zh8();

    @Override // l56
    public final void a(String str, h56 h56Var) {
        this.a.a(str, h56Var);
    }

    @Override // l56
    public final h56 b(Class cls, String str) {
        return (h56) cls.cast(((Map) this.a.b).get(str));
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((h56) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // l56
    public final Activity e() {
        return getActivity();
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((h56) it.next()).onActivityResult(i, i2, intent);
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
        zh8 zh8Var = this.a;
        zh8Var.a = (byte) 5;
        Iterator it = ((Map) zh8Var.b).values().iterator();
        while (it.hasNext()) {
            ((h56) it.next()).onDestroy();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        zh8 zh8Var = this.a;
        zh8Var.a = (byte) 3;
        Iterator it = ((Map) zh8Var.b).values().iterator();
        while (it.hasNext()) {
            ((h56) it.next()).onResume();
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
        zh8 zh8Var = this.a;
        zh8Var.a = (byte) 2;
        Iterator it = ((Map) zh8Var.b).values().iterator();
        while (it.hasNext()) {
            ((h56) it.next()).onStart();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        zh8 zh8Var = this.a;
        zh8Var.a = (byte) 4;
        Iterator it = ((Map) zh8Var.b).values().iterator();
        while (it.hasNext()) {
            ((h56) it.next()).onStop();
        }
    }
}
