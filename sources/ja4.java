// default package

import android.content.Context;
import android.util.Log;
import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class ja4 {
    public static ja4 e;
    public boolean a = false;
    public boolean b = true;
    public boolean c = false;
    public Object d;

    public ja4(Context context) {
        this.d = context;
    }

    public static ja4 c() {
        ja4 ja4Var = e;
        if (ja4Var != null) {
            return ja4Var;
        }
        ja4 ja4Var2 = new ja4();
        e = ja4Var2;
        return ja4Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ka4 a() {
        boolean z;
        aae aaeVar = new aae();
        boolean z2 = this.c;
        aaeVar.a = z2 ? 1 : 0;
        boolean z3 = this.a;
        aaeVar.b = z3 ? 1 : 0;
        boolean z4 = false;
        aaeVar.c = 0;
        aaeVar.d = false;
        aaeVar.e = this.b;
        aaeVar.f = -1.0f;
        if (z2 == 2 || z3 != 2) {
            z = true;
        } else {
            Log.e("FaceDetector", "Contour is not supported for non-SELFIE mode.");
            z = false;
        }
        if (aaeVar.b == 2 && aaeVar.c == 1) {
            Log.e("FaceDetector", "Classification is not supported with contour.");
        } else {
            z4 = z;
        }
        if (z4) {
            return new ka4(new umd((Context) this.d, aaeVar));
        }
        nf6.i("Invalid build options");
        return null;
    }

    public final n4d b(String str) {
        d();
        n4d n4dVar = (n4d) ((HashMap) this.d).get(str);
        if (n4dVar == null) {
            return null;
        }
        n4dVar.a = Math.max(n4dVar.a, System.currentTimeMillis());
        e();
        return n4dVar;
    }

    public final void d() {
        if (this.a || this.b) {
            return;
        }
        this.b = true;
        if (((HashMap) this.d) == null) {
            this.d = new HashMap();
        }
        Utilities.e.c(new k4d(this, (byte) 1));
    }

    public final void e() {
        byte b = 0;
        ol.r(new k4d(this, b));
        if (this.c) {
            return;
        }
        k4d k4dVar = new k4d(this, b);
        boolean z = d21.a;
        ol.e3(k4dVar, 1000L);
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
