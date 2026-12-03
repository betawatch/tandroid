// default package

import android.content.Context;
import android.util.Log;
import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class ka4 {
    public static ka4 e;
    public boolean a = false;
    public boolean b = true;
    public boolean c = false;
    public Object d;

    public ka4(Context context) {
        this.d = context;
    }

    public static ka4 c() {
        ka4 ka4Var = e;
        if (ka4Var != null) {
            return ka4Var;
        }
        ka4 ka4Var2 = new ka4();
        e = ka4Var2;
        return ka4Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final la4 a() {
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
            return new la4(new umd((Context) this.d, aaeVar));
        }
        pf6.i("Invalid build options");
        return null;
    }

    public final o4d b(String str) {
        d();
        o4d o4dVar = (o4d) ((HashMap) this.d).get(str);
        if (o4dVar == null) {
            return null;
        }
        o4dVar.a = Math.max(o4dVar.a, System.currentTimeMillis());
        e();
        return o4dVar;
    }

    public final void d() {
        if (this.a || this.b) {
            return;
        }
        this.b = true;
        if (((HashMap) this.d) == null) {
            this.d = new HashMap();
        }
        Utilities.e.b(new l4d(this, (byte) 1));
    }

    public final void e() {
        byte b = 0;
        pl.r(new l4d(this, b));
        if (this.c) {
            return;
        }
        l4d l4dVar = new l4d(this, b);
        boolean z = e21.a;
        pl.f3(l4dVar, 1000L);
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
