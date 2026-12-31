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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class hig extends Fragment implements u66 {
    public static final WeakHashMap b = new WeakHashMap();
    public final yj8 a = new yj8();

    @Override // u66
    public final void a(String str, q66 q66Var) {
        this.a.a(str, q66Var);
    }

    @Override // u66
    public final q66 b(Class cls, String str) {
        return (q66) cls.cast(((Map) this.a.b).get(str));
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((q66) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // u66
    public final Activity e() {
        return getActivity();
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((q66) it.next()).onActivityResult(i, i2, intent);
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
        yj8 yj8Var = this.a;
        yj8Var.a = (byte) 5;
        Iterator it = ((Map) yj8Var.b).values().iterator();
        while (it.hasNext()) {
            ((q66) it.next()).onDestroy();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        yj8 yj8Var = this.a;
        yj8Var.a = (byte) 3;
        Iterator it = ((Map) yj8Var.b).values().iterator();
        while (it.hasNext()) {
            ((q66) it.next()).onResume();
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
        yj8 yj8Var = this.a;
        yj8Var.a = (byte) 2;
        Iterator it = ((Map) yj8Var.b).values().iterator();
        while (it.hasNext()) {
            ((q66) it.next()).onStart();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        yj8 yj8Var = this.a;
        yj8Var.a = (byte) 4;
        Iterator it = ((Map) yj8Var.b).values().iterator();
        while (it.hasNext()) {
            ((q66) it.next()).onStop();
        }
    }
}
