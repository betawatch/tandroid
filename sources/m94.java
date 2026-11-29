// default package

import android.content.Context;
import android.util.Log;
import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class m94 {
    public static m94 e;
    public boolean a = false;
    public boolean b = true;
    public boolean c = false;
    public Object d;

    public m94(Context context) {
        this.d = context;
    }

    public static m94 c() {
        m94 m94Var = e;
        if (m94Var != null) {
            return m94Var;
        }
        m94 m94Var2 = new m94();
        e = m94Var2;
        return m94Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final n94 a() {
        boolean z;
        s6e s6eVar = new s6e();
        boolean z2 = this.c;
        s6eVar.a = z2 ? 1 : 0;
        boolean z3 = this.a;
        s6eVar.b = z3 ? 1 : 0;
        boolean z4 = false;
        s6eVar.c = 0;
        s6eVar.d = false;
        s6eVar.e = this.b;
        s6eVar.f = -1.0f;
        if (z2 == 2 || z3 != 2) {
            z = true;
        } else {
            Log.e("FaceDetector", "Contour is not supported for non-SELFIE mode.");
            z = false;
        }
        if (s6eVar.b == 2 && s6eVar.c == 1) {
            Log.e("FaceDetector", "Classification is not supported with contour.");
        } else {
            z4 = z;
        }
        if (z4) {
            return new n94(new ljd((Context) this.d, s6eVar));
        }
        no5.i("Invalid build options");
        return null;
    }

    public final e1d b(String str) {
        d();
        e1d e1dVar = (e1d) ((HashMap) this.d).get(str);
        if (e1dVar == null) {
            return null;
        }
        e1dVar.a = Math.max(e1dVar.a, System.currentTimeMillis());
        e();
        return e1dVar;
    }

    public final void d() {
        if (this.a || this.b) {
            return;
        }
        this.b = true;
        if (((HashMap) this.d) == null) {
            this.d = new HashMap();
        }
        Utilities.e.c(new b1d(this, (byte) 1));
    }

    public final void e() {
        byte b = 0;
        hm.r(new b1d(this, b));
        if (this.c) {
            return;
        }
        b1d b1dVar = new b1d(this, b);
        boolean z = f21.a;
        hm.d3(b1dVar, 1000L);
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
