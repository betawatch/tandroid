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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class qhd extends Fragment implements s76 {
    public static final WeakHashMap b = new WeakHashMap();
    public final jl8 a = new jl8();

    @Override // s76
    public final void a(String str, o76 o76Var) {
        this.a.a(str, o76Var);
    }

    @Override // s76
    public final o76 b(Class cls, String str) {
        return (o76) cls.cast(((Map) this.a.b).get(str));
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((o76) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // s76
    public final Activity e() {
        return getActivity();
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((o76) it.next()).onActivityResult(i, i2, intent);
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
        jl8 jl8Var = this.a;
        jl8Var.a = (byte) 5;
        Iterator it = ((Map) jl8Var.b).values().iterator();
        while (it.hasNext()) {
            ((o76) it.next()).onDestroy();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        jl8 jl8Var = this.a;
        jl8Var.a = (byte) 3;
        Iterator it = ((Map) jl8Var.b).values().iterator();
        while (it.hasNext()) {
            ((o76) it.next()).onResume();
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
        jl8 jl8Var = this.a;
        jl8Var.a = (byte) 2;
        Iterator it = ((Map) jl8Var.b).values().iterator();
        while (it.hasNext()) {
            ((o76) it.next()).onStart();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        jl8 jl8Var = this.a;
        jl8Var.a = (byte) 4;
        Iterator it = ((Map) jl8Var.b).values().iterator();
        while (it.hasNext()) {
            ((o76) it.next()).onStop();
        }
    }
}
