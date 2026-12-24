// default package

import android.content.Context;
import android.util.Log;
import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class eb4 {
    public static eb4 e;
    public boolean a = false;
    public boolean b = true;
    public boolean c = false;
    public Object d;

    public eb4(Context context) {
        this.d = context;
    }

    public static eb4 c() {
        eb4 eb4Var = e;
        if (eb4Var != null) {
            return eb4Var;
        }
        eb4 eb4Var2 = new eb4();
        e = eb4Var2;
        return eb4Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final fb4 a() {
        boolean z;
        whe wheVar = new whe();
        boolean z2 = this.c;
        wheVar.a = z2 ? 1 : 0;
        boolean z3 = this.a;
        wheVar.b = z3 ? 1 : 0;
        boolean z4 = false;
        wheVar.c = 0;
        wheVar.d = false;
        wheVar.e = this.b;
        wheVar.f = -1.0f;
        if (z2 == 2 || z3 != 2) {
            z = true;
        } else {
            Log.e("FaceDetector", "Contour is not supported for non-SELFIE mode.");
            z = false;
        }
        if (wheVar.b == 2 && wheVar.c == 1) {
            Log.e("FaceDetector", "Classification is not supported with contour.");
        } else {
            z4 = z;
        }
        if (z4) {
            return new fb4(new pud((Context) this.d, wheVar));
        }
        vi6.i("Invalid build options");
        return null;
    }

    public final icd b(String str) {
        d();
        icd icdVar = (icd) ((HashMap) this.d).get(str);
        if (icdVar == null) {
            return null;
        }
        icdVar.a = Math.max(icdVar.a, System.currentTimeMillis());
        e();
        return icdVar;
    }

    public final void d() {
        if (this.a || this.b) {
            return;
        }
        this.b = true;
        if (((HashMap) this.d) == null) {
            this.d = new HashMap();
        }
        Utilities.e.b(new fcd(this, (byte) 1));
    }

    public final void e() {
        byte b = 0;
        bm.r(new fcd(this, b));
        if (this.c) {
            return;
        }
        fcd fcdVar = new fcd(this, b);
        boolean z = l21.a;
        bm.h3(fcdVar, 1000L);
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
