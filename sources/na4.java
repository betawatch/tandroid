// default package

import android.content.Context;
import android.util.Log;
import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class na4 {
    public static na4 e;
    public boolean a = false;
    public boolean b = true;
    public boolean c = false;
    public Object d;

    public na4(Context context) {
        this.d = context;
    }

    public static na4 c() {
        na4 na4Var = e;
        if (na4Var != null) {
            return na4Var;
        }
        na4 na4Var2 = new na4();
        e = na4Var2;
        return na4Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final oa4 a() {
        boolean z;
        vbe vbeVar = new vbe();
        boolean z2 = this.c;
        vbeVar.a = z2 ? 1 : 0;
        boolean z3 = this.a;
        vbeVar.b = z3 ? 1 : 0;
        boolean z4 = false;
        vbeVar.c = 0;
        vbeVar.d = false;
        vbeVar.e = this.b;
        vbeVar.f = -1.0f;
        if (z2 == 2 || z3 != 2) {
            z = true;
        } else {
            Log.e("FaceDetector", "Contour is not supported for non-SELFIE mode.");
            z = false;
        }
        if (vbeVar.b == 2 && vbeVar.c == 1) {
            Log.e("FaceDetector", "Classification is not supported with contour.");
        } else {
            z4 = z;
        }
        if (z4) {
            return new oa4(new pod((Context) this.d, vbeVar));
        }
        eg6.i("Invalid build options");
        return null;
    }

    public final k6d b(String str) {
        d();
        k6d k6dVar = (k6d) ((HashMap) this.d).get(str);
        if (k6dVar == null) {
            return null;
        }
        k6dVar.a = Math.max(k6dVar.a, System.currentTimeMillis());
        e();
        return k6dVar;
    }

    public final void d() {
        if (this.a || this.b) {
            return;
        }
        this.b = true;
        if (((HashMap) this.d) == null) {
            this.d = new HashMap();
        }
        Utilities.e.b(new h6d(this, (byte) 1));
    }

    public final void e() {
        byte b = 0;
        ul.r(new h6d(this, b));
        if (this.c) {
            return;
        }
        h6d h6dVar = new h6d(this, b);
        boolean z = j21.a;
        ul.f3(h6dVar, 1000L);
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
