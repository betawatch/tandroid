// default package

import android.content.Context;
import android.util.Log;
import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class ue4 {
    public static ue4 e;
    public boolean a = false;
    public boolean b = true;
    public boolean c = false;
    public Object d;

    public ue4(Context context) {
        this.d = context;
    }

    public static ue4 c() {
        ue4 ue4Var = e;
        if (ue4Var != null) {
            return ue4Var;
        }
        ue4 ue4Var2 = new ue4();
        e = ue4Var2;
        return ue4Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ve4 a() {
        boolean z;
        toe toeVar = new toe();
        boolean z2 = this.c;
        toeVar.a = z2 ? 1 : 0;
        boolean z3 = this.a;
        toeVar.b = z3 ? 1 : 0;
        boolean z4 = false;
        toeVar.c = 0;
        toeVar.d = false;
        toeVar.e = this.b;
        toeVar.f = -1.0f;
        if (z2 == 2 || z3 != 2) {
            z = true;
        } else {
            Log.e("FaceDetector", "Contour is not supported for non-SELFIE mode.");
            z = false;
        }
        if (toeVar.b == 2 && toeVar.c == 1) {
            Log.e("FaceDetector", "Classification is not supported with contour.");
        } else {
            z4 = z;
        }
        if (z4) {
            return new ve4(new p1e((Context) this.d, toeVar));
        }
        nn6.k("Invalid build options");
        return null;
    }

    public final kjd b(String str) {
        d();
        kjd kjdVar = (kjd) ((HashMap) this.d).get(str);
        if (kjdVar == null) {
            return null;
        }
        kjdVar.a = Math.max(kjdVar.a, System.currentTimeMillis());
        e();
        return kjdVar;
    }

    public final void d() {
        if (this.a || this.b) {
            return;
        }
        this.b = true;
        if (((HashMap) this.d) == null) {
            this.d = new HashMap();
        }
        Utilities.e.b(new hjd(this, (byte) 1));
    }

    public final void e() {
        byte b = 0;
        cm.r(new hjd(this, b));
        if (this.c) {
            return;
        }
        hjd hjdVar = new hjd(this, b);
        boolean z = g31.a;
        cm.g3(hjdVar, 1000L);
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
