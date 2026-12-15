// default package

import android.content.Context;
import android.util.Log;
import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class gb4 {
    public static gb4 e;
    public boolean a = false;
    public boolean b = true;
    public boolean c = false;
    public Object d;

    public gb4(Context context) {
        this.d = context;
    }

    public static gb4 c() {
        gb4 gb4Var = e;
        if (gb4Var != null) {
            return gb4Var;
        }
        gb4 gb4Var2 = new gb4();
        e = gb4Var2;
        return gb4Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final hb4 a() {
        boolean z;
        jee jeeVar = new jee();
        boolean z2 = this.c;
        jeeVar.a = z2 ? 1 : 0;
        boolean z3 = this.a;
        jeeVar.b = z3 ? 1 : 0;
        boolean z4 = false;
        jeeVar.c = 0;
        jeeVar.d = false;
        jeeVar.e = this.b;
        jeeVar.f = -1.0f;
        if (z2 == 2 || z3 != 2) {
            z = true;
        } else {
            Log.e("FaceDetector", "Contour is not supported for non-SELFIE mode.");
            z = false;
        }
        if (jeeVar.b == 2 && jeeVar.c == 1) {
            Log.e("FaceDetector", "Classification is not supported with contour.");
        } else {
            z4 = z;
        }
        if (z4) {
            return new hb4(new drd((Context) this.d, jeeVar));
        }
        gi6.j("Invalid build options");
        return null;
    }

    public final z8d b(String str) {
        d();
        z8d z8dVar = (z8d) ((HashMap) this.d).get(str);
        if (z8dVar == null) {
            return null;
        }
        z8dVar.a = Math.max(z8dVar.a, System.currentTimeMillis());
        e();
        return z8dVar;
    }

    public final void d() {
        if (this.a || this.b) {
            return;
        }
        this.b = true;
        if (((HashMap) this.d) == null) {
            this.d = new HashMap();
        }
        Utilities.e.b(new w8d(this, (byte) 1));
    }

    public final void e() {
        byte b = 0;
        bm.r(new w8d(this, b));
        if (this.c) {
            return;
        }
        w8d w8dVar = new w8d(this, b);
        boolean z = o21.a;
        bm.g3(w8dVar, 1000L);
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
