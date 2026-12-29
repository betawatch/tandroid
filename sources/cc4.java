// default package

import android.content.Context;
import android.util.Log;
import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class cc4 {
    public static cc4 e;
    public boolean a = false;
    public boolean b = true;
    public boolean c = false;
    public Object d;

    public cc4(Context context) {
        this.d = context;
    }

    public static cc4 c() {
        cc4 cc4Var = e;
        if (cc4Var != null) {
            return cc4Var;
        }
        cc4 cc4Var2 = new cc4();
        e = cc4Var2;
        return cc4Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final dc4 a() {
        boolean z;
        q4h q4hVar = new q4h();
        boolean z2 = this.c;
        q4hVar.a = z2 ? 1 : 0;
        boolean z3 = this.a;
        q4hVar.b = z3 ? 1 : 0;
        boolean z4 = false;
        q4hVar.c = 0;
        q4hVar.d = false;
        q4hVar.e = this.b;
        q4hVar.f = -1.0f;
        if (z2 == 2 || z3 != 2) {
            z = true;
        } else {
            Log.e("FaceDetector", "Contour is not supported for non-SELFIE mode.");
            z = false;
        }
        if (q4hVar.b == 2 && q4hVar.c == 1) {
            Log.e("FaceDetector", "Classification is not supported with contour.");
        } else {
            z4 = z;
        }
        if (z4) {
            return new dc4(new mhg((Context) this.d, q4hVar));
        }
        ej6.j("Invalid build options");
        return null;
    }

    public final kzf b(String str) {
        d();
        kzf kzfVar = (kzf) ((HashMap) this.d).get(str);
        if (kzfVar == null) {
            return null;
        }
        kzfVar.a = Math.max(kzfVar.a, System.currentTimeMillis());
        e();
        return kzfVar;
    }

    public final void d() {
        if (this.a || this.b) {
            return;
        }
        this.b = true;
        if (((HashMap) this.d) == null) {
            this.d = new HashMap();
        }
        Utilities.e.b(new hzf(this, (byte) 1));
    }

    public final void e() {
        byte b = 0;
        nm.r(new hzf(this, b));
        if (this.c) {
            return;
        }
        hzf hzfVar = new hzf(this, b);
        boolean z = z21.a;
        nm.i3(hzfVar, 1000L);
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
