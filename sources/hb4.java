// default package

import android.content.Context;
import android.util.Log;
import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class hb4 {
    public static hb4 e;
    public boolean a = false;
    public boolean b = true;
    public boolean c = false;
    public Object d;

    public hb4(Context context) {
        this.d = context;
    }

    public static hb4 c() {
        hb4 hb4Var = e;
        if (hb4Var != null) {
            return hb4Var;
        }
        hb4 hb4Var2 = new hb4();
        e = hb4Var2;
        return hb4Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ib4 a() {
        boolean z;
        nee neeVar = new nee();
        boolean z2 = this.c;
        neeVar.a = z2 ? 1 : 0;
        boolean z3 = this.a;
        neeVar.b = z3 ? 1 : 0;
        boolean z4 = false;
        neeVar.c = 0;
        neeVar.d = false;
        neeVar.e = this.b;
        neeVar.f = -1.0f;
        if (z2 == 2 || z3 != 2) {
            z = true;
        } else {
            Log.e("FaceDetector", "Contour is not supported for non-SELFIE mode.");
            z = false;
        }
        if (neeVar.b == 2 && neeVar.c == 1) {
            Log.e("FaceDetector", "Classification is not supported with contour.");
        } else {
            z4 = z;
        }
        if (z4) {
            return new ib4(new hrd((Context) this.d, neeVar));
        }
        ji6.j("Invalid build options");
        return null;
    }

    public final d9d b(String str) {
        d();
        d9d d9dVar = (d9d) ((HashMap) this.d).get(str);
        if (d9dVar == null) {
            return null;
        }
        d9dVar.a = Math.max(d9dVar.a, System.currentTimeMillis());
        e();
        return d9dVar;
    }

    public final void d() {
        if (this.a || this.b) {
            return;
        }
        this.b = true;
        if (((HashMap) this.d) == null) {
            this.d = new HashMap();
        }
        Utilities.e.b(new a9d(this, (byte) 1));
    }

    public final void e() {
        byte b = 0;
        bm.r(new a9d(this, b));
        if (this.c) {
            return;
        }
        a9d a9dVar = new a9d(this, b);
        boolean z = o21.a;
        bm.g3(a9dVar, 1000L);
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
