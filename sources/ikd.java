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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ikd extends Fragment implements y96 {
    public static final WeakHashMap b = new WeakHashMap();
    public final mn8 a = new mn8();

    @Override // y96
    public final void a(String str, u96 u96Var) {
        this.a.a(str, u96Var);
    }

    @Override // y96
    public final u96 b(Class cls, String str) {
        return (u96) cls.cast(((Map) this.a.b).get(str));
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((u96) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // y96
    public final Activity e() {
        return getActivity();
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((u96) it.next()).onActivityResult(i, i2, intent);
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
        mn8 mn8Var = this.a;
        mn8Var.a = (byte) 5;
        Iterator it = ((Map) mn8Var.b).values().iterator();
        while (it.hasNext()) {
            ((u96) it.next()).onDestroy();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        mn8 mn8Var = this.a;
        mn8Var.a = (byte) 3;
        Iterator it = ((Map) mn8Var.b).values().iterator();
        while (it.hasNext()) {
            ((u96) it.next()).onResume();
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
        mn8 mn8Var = this.a;
        mn8Var.a = (byte) 2;
        Iterator it = ((Map) mn8Var.b).values().iterator();
        while (it.hasNext()) {
            ((u96) it.next()).onStart();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        mn8 mn8Var = this.a;
        mn8Var.a = (byte) 4;
        Iterator it = ((Map) mn8Var.b).values().iterator();
        while (it.hasNext()) {
            ((u96) it.next()).onStop();
        }
    }
}
