// default package

import android.content.Context;
import android.util.Log;
import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class s84 {
    public static s84 e;
    public boolean a = false;
    public boolean b = true;
    public boolean c = false;
    public Object d;

    public s84(Context context) {
        this.d = context;
    }

    public static s84 c() {
        s84 s84Var = e;
        if (s84Var != null) {
            return s84Var;
        }
        s84 s84Var2 = new s84();
        e = s84Var2;
        return s84Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final t84 a() {
        boolean z;
        f6e f6eVar = new f6e();
        boolean z2 = this.c;
        f6eVar.a = z2 ? 1 : 0;
        boolean z3 = this.a;
        f6eVar.b = z3 ? 1 : 0;
        boolean z4 = false;
        f6eVar.c = 0;
        f6eVar.d = false;
        f6eVar.e = this.b;
        f6eVar.f = -1.0f;
        if (z2 == 2 || z3 != 2) {
            z = true;
        } else {
            Log.e("FaceDetector", "Contour is not supported for non-SELFIE mode.");
            z = false;
        }
        if (f6eVar.b == 2 && f6eVar.c == 1) {
            Log.e("FaceDetector", "Classification is not supported with contour.");
        } else {
            z4 = z;
        }
        if (z4) {
            return new t84(new zid((Context) this.d, f6eVar));
        }
        kr5.i("Invalid build options");
        return null;
    }

    public final t0d b(String str) {
        d();
        t0d t0dVar = (t0d) ((HashMap) this.d).get(str);
        if (t0dVar == null) {
            return null;
        }
        t0dVar.a = Math.max(t0dVar.a, System.currentTimeMillis());
        e();
        return t0dVar;
    }

    public final void d() {
        if (this.a || this.b) {
            return;
        }
        this.b = true;
        if (((HashMap) this.d) == null) {
            this.d = new HashMap();
        }
        Utilities.e.c(new q0d(this, (byte) 1));
    }

    public final void e() {
        byte b = 0;
        gl.r(new q0d(this, b));
        if (this.c) {
            return;
        }
        q0d q0dVar = new q0d(this, b);
        boolean z = g11.a;
        gl.e3(q0dVar, 1000L);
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
