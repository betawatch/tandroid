// default package

import android.content.Context;
import android.util.Log;
import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class ra4 {
    public static ra4 e;
    public boolean a = false;
    public boolean b = true;
    public boolean c = false;
    public Object d;

    public ra4(Context context) {
        this.d = context;
    }

    public static ra4 c() {
        ra4 ra4Var = e;
        if (ra4Var != null) {
            return ra4Var;
        }
        ra4 ra4Var2 = new ra4();
        e = ra4Var2;
        return ra4Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final sa4 a() {
        boolean z;
        oce oceVar = new oce();
        boolean z2 = this.c;
        oceVar.a = z2 ? 1 : 0;
        boolean z3 = this.a;
        oceVar.b = z3 ? 1 : 0;
        boolean z4 = false;
        oceVar.c = 0;
        oceVar.d = false;
        oceVar.e = this.b;
        oceVar.f = -1.0f;
        if (z2 == 2 || z3 != 2) {
            z = true;
        } else {
            Log.e("FaceDetector", "Contour is not supported for non-SELFIE mode.");
            z = false;
        }
        if (oceVar.b == 2 && oceVar.c == 1) {
            Log.e("FaceDetector", "Classification is not supported with contour.");
        } else {
            z4 = z;
        }
        if (z4) {
            return new sa4(new ipd((Context) this.d, oceVar));
        }
        jh6.j("Invalid build options");
        return null;
    }

    public final e7d b(String str) {
        d();
        e7d e7dVar = (e7d) ((HashMap) this.d).get(str);
        if (e7dVar == null) {
            return null;
        }
        e7dVar.a = Math.max(e7dVar.a, System.currentTimeMillis());
        e();
        return e7dVar;
    }

    public final void d() {
        if (this.a || this.b) {
            return;
        }
        this.b = true;
        if (((HashMap) this.d) == null) {
            this.d = new HashMap();
        }
        Utilities.e.b(new b7d(this, (byte) 1));
    }

    public final void e() {
        byte b = 0;
        bm.r(new b7d(this, b));
        if (this.c) {
            return;
        }
        b7d b7dVar = new b7d(this, b);
        boolean z = o21.a;
        bm.g3(b7dVar, 1000L);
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
