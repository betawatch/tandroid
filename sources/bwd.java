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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class bwd extends Fragment implements ig6 {
    public static final WeakHashMap b = new WeakHashMap();
    public final ou8 a = new ou8();

    @Override // ig6
    public final void a(String str, eg6 eg6Var) {
        this.a.a(str, eg6Var);
    }

    @Override // ig6
    public final eg6 b(Class cls, String str) {
        return (eg6) cls.cast(((Map) this.a.b).get(str));
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((eg6) it.next()).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // ig6
    public final Activity e() {
        return getActivity();
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Iterator it = ((Map) this.a.b).values().iterator();
        while (it.hasNext()) {
            ((eg6) it.next()).onActivityResult(i, i2, intent);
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
        ou8 ou8Var = this.a;
        ou8Var.a = (byte) 5;
        Iterator it = ((Map) ou8Var.b).values().iterator();
        while (it.hasNext()) {
            ((eg6) it.next()).onDestroy();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        ou8 ou8Var = this.a;
        ou8Var.a = (byte) 3;
        Iterator it = ((Map) ou8Var.b).values().iterator();
        while (it.hasNext()) {
            ((eg6) it.next()).onResume();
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
        ou8 ou8Var = this.a;
        ou8Var.a = (byte) 2;
        Iterator it = ((Map) ou8Var.b).values().iterator();
        while (it.hasNext()) {
            ((eg6) it.next()).onStart();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        ou8 ou8Var = this.a;
        ou8Var.a = (byte) 4;
        Iterator it = ((Map) ou8Var.b).values().iterator();
        while (it.hasNext()) {
            ((eg6) it.next()).onStop();
        }
    }
}
