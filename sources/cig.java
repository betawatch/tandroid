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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class cig extends Fragment implements p46 {
    public static final WeakHashMap b = new WeakHashMap();
    public final eh8 a = new eh8();

    @Override // p46
    public final void a(String str, l46 l46Var) {
        this.a.a(str, l46Var);
    }

    @Override // p46
    public final l46 b(Class cls, String str) {
        return (l46) cls.cast(((Map) this.a.b).get(str));
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((l46) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // p46
    public final Activity e() {
        return getActivity();
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((l46) it.next()).onActivityResult(i, i2, intent);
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
        eh8 eh8Var = this.a;
        eh8Var.a = (byte) 5;
        Iterator it = ((Map) eh8Var.b).values().iterator();
        while (it.hasNext()) {
            ((l46) it.next()).onDestroy();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        eh8 eh8Var = this.a;
        eh8Var.a = (byte) 3;
        Iterator it = ((Map) eh8Var.b).values().iterator();
        while (it.hasNext()) {
            ((l46) it.next()).onResume();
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
        eh8 eh8Var = this.a;
        eh8Var.a = (byte) 2;
        Iterator it = ((Map) eh8Var.b).values().iterator();
        while (it.hasNext()) {
            ((l46) it.next()).onStart();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        eh8 eh8Var = this.a;
        eh8Var.a = (byte) 4;
        Iterator it = ((Map) eh8Var.b).values().iterator();
        while (it.hasNext()) {
            ((l46) it.next()).onStop();
        }
    }
}
