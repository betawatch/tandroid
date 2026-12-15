// default package

import android.content.Context;
import android.util.Log;
import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
        lee leeVar = new lee();
        boolean z2 = this.c;
        leeVar.a = z2 ? 1 : 0;
        boolean z3 = this.a;
        leeVar.b = z3 ? 1 : 0;
        boolean z4 = false;
        leeVar.c = 0;
        leeVar.d = false;
        leeVar.e = this.b;
        leeVar.f = -1.0f;
        if (z2 == 2 || z3 != 2) {
            z = true;
        } else {
            Log.e("FaceDetector", "Contour is not supported for non-SELFIE mode.");
            z = false;
        }
        if (leeVar.b == 2 && leeVar.c == 1) {
            Log.e("FaceDetector", "Classification is not supported with contour.");
        } else {
            z4 = z;
        }
        if (z4) {
            return new ib4(new frd((Context) this.d, leeVar));
        }
        hi6.j("Invalid build options");
        return null;
    }

    public final b9d b(String str) {
        d();
        b9d b9dVar = (b9d) ((HashMap) this.d).get(str);
        if (b9dVar == null) {
            return null;
        }
        b9dVar.a = Math.max(b9dVar.a, System.currentTimeMillis());
        e();
        return b9dVar;
    }

    public final void d() {
        if (this.a || this.b) {
            return;
        }
        this.b = true;
        if (((HashMap) this.d) == null) {
            this.d = new HashMap();
        }
        Utilities.e.b(new y8d(this, (byte) 1));
    }

    public final void e() {
        byte b = 0;
        bm.r(new y8d(this, b));
        if (this.c) {
            return;
        }
        y8d y8dVar = new y8d(this, b);
        boolean z = o21.a;
        bm.g3(y8dVar, 1000L);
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
