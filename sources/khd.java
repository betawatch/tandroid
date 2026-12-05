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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class khd extends Fragment implements n76 {
    public static final WeakHashMap b = new WeakHashMap();
    public final cl8 a = new cl8();

    @Override // n76
    public final void a(String str, j76 j76Var) {
        this.a.a(str, j76Var);
    }

    @Override // n76
    public final j76 b(Class cls, String str) {
        return (j76) cls.cast(((Map) this.a.b).get(str));
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((j76) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // n76
    public final Activity e() {
        return getActivity();
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((j76) it.next()).onActivityResult(i, i2, intent);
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
        cl8 cl8Var = this.a;
        cl8Var.a = (byte) 5;
        Iterator it = ((Map) cl8Var.b).values().iterator();
        while (it.hasNext()) {
            ((j76) it.next()).onDestroy();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        cl8 cl8Var = this.a;
        cl8Var.a = (byte) 3;
        Iterator it = ((Map) cl8Var.b).values().iterator();
        while (it.hasNext()) {
            ((j76) it.next()).onResume();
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
        cl8 cl8Var = this.a;
        cl8Var.a = (byte) 2;
        Iterator it = ((Map) cl8Var.b).values().iterator();
        while (it.hasNext()) {
            ((j76) it.next()).onStart();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        cl8 cl8Var = this.a;
        cl8Var.a = (byte) 4;
        Iterator it = ((Map) cl8Var.b).values().iterator();
        while (it.hasNext()) {
            ((j76) it.next()).onStop();
        }
    }
}
