// default package

import android.content.Context;
import android.util.Log;
import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class qa4 {
    public static qa4 e;
    public boolean a = false;
    public boolean b = true;
    public boolean c = false;
    public Object d;

    public qa4(Context context) {
        this.d = context;
    }

    public static qa4 c() {
        qa4 qa4Var = e;
        if (qa4Var != null) {
            return qa4Var;
        }
        qa4 qa4Var2 = new qa4();
        e = qa4Var2;
        return qa4Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ra4 a() {
        boolean z;
        hce hceVar = new hce();
        boolean z2 = this.c;
        hceVar.a = z2 ? 1 : 0;
        boolean z3 = this.a;
        hceVar.b = z3 ? 1 : 0;
        boolean z4 = false;
        hceVar.c = 0;
        hceVar.d = false;
        hceVar.e = this.b;
        hceVar.f = -1.0f;
        if (z2 == 2 || z3 != 2) {
            z = true;
        } else {
            Log.e("FaceDetector", "Contour is not supported for non-SELFIE mode.");
            z = false;
        }
        if (hceVar.b == 2 && hceVar.c == 1) {
            Log.e("FaceDetector", "Classification is not supported with contour.");
        } else {
            z4 = z;
        }
        if (z4) {
            return new ra4(new bpd((Context) this.d, hceVar));
        }
        ih6.i("Invalid build options");
        return null;
    }

    public final v6d b(String str) {
        d();
        v6d v6dVar = (v6d) ((HashMap) this.d).get(str);
        if (v6dVar == null) {
            return null;
        }
        v6dVar.a = Math.max(v6dVar.a, System.currentTimeMillis());
        e();
        return v6dVar;
    }

    public final void d() {
        if (this.a || this.b) {
            return;
        }
        this.b = true;
        if (((HashMap) this.d) == null) {
            this.d = new HashMap();
        }
        Utilities.e.b(new s6d(this, (byte) 1));
    }

    public final void e() {
        byte b = 0;
        am.r(new s6d(this, b));
        if (this.c) {
            return;
        }
        s6d s6dVar = new s6d(this, b);
        boolean z = o21.a;
        am.g3(s6dVar, 1000L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(int i) {
        if (i == 0 || i == 1 || i == 2) {
            this.a = i;
            return;
        }
        StringBuilder sb = new StringBuilder(34);
        sb.append("Invalid landmark type: ");
        sb.append(i);
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(int i) {
        if (i == 0 || i == 1 || i == 2) {
            this.c = i;
            return;
        }
        StringBuilder sb = new StringBuilder(25);
        sb.append("Invalid mode: ");
        sb.append(i);
        throw new IllegalArgumentException(sb.toString());
    }
}
