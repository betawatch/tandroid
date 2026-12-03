// default package

import android.content.Context;
import android.util.Log;
import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
        bae baeVar = new bae();
        boolean z2 = this.c;
        baeVar.a = z2 ? 1 : 0;
        boolean z3 = this.a;
        baeVar.b = z3 ? 1 : 0;
        boolean z4 = false;
        baeVar.c = 0;
        baeVar.d = false;
        baeVar.e = this.b;
        baeVar.f = -1.0f;
        if (z2 == 2 || z3 != 2) {
            z = true;
        } else {
            Log.e("FaceDetector", "Contour is not supported for non-SELFIE mode.");
            z = false;
        }
        if (baeVar.b == 2 && baeVar.c == 1) {
            Log.e("FaceDetector", "Classification is not supported with contour.");
        } else {
            z4 = z;
        }
        if (z4) {
            return new la4(new vmd((Context) this.d, baeVar));
        }
        of6.i("Invalid build options");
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
        Utilities.e.c(new l4d(this, (byte) 1));
    }

    public final void e() {
        byte b = 0;
        ol.r(new l4d(this, b));
        if (this.c) {
            return;
        }
        l4d l4dVar = new l4d(this, b);
        boolean z = d21.a;
        ol.e3(l4dVar, 1000L);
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
