// default package

import android.content.Context;
import android.util.Log;
import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class qf4 {
    public static qf4 e;
    public boolean a = false;
    public boolean b = true;
    public boolean c = false;
    public Object d;

    public qf4(Context context) {
        this.d = context;
    }

    public static qf4 c() {
        qf4 qf4Var = e;
        if (qf4Var != null) {
            return qf4Var;
        }
        qf4 qf4Var2 = new qf4();
        e = qf4Var2;
        return qf4Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final rf4 a() {
        boolean z;
        a9g a9gVar = new a9g();
        boolean z2 = this.c;
        a9gVar.a = z2 ? 1 : 0;
        boolean z3 = this.a;
        a9gVar.b = z3 ? 1 : 0;
        boolean z4 = false;
        a9gVar.c = 0;
        a9gVar.d = false;
        a9gVar.e = this.b;
        a9gVar.f = -1.0f;
        if (z2 == 2 || z3 != 2) {
            z = true;
        } else {
            Log.e("FaceDetector", "Contour is not supported for non-SELFIE mode.");
            z = false;
        }
        if (a9gVar.b == 2 && a9gVar.c == 1) {
            Log.e("FaceDetector", "Classification is not supported with contour.");
        } else {
            z4 = z;
        }
        if (z4) {
            return new rf4(new vlf((Context) this.d, a9gVar));
        }
        no6.j("Invalid build options");
        return null;
    }

    public final p3f b(String str) {
        d();
        p3f p3fVar = (p3f) ((HashMap) this.d).get(str);
        if (p3fVar == null) {
            return null;
        }
        p3fVar.a = Math.max(p3fVar.a, System.currentTimeMillis());
        e();
        return p3fVar;
    }

    public final void d() {
        if (this.a || this.b) {
            return;
        }
        this.b = true;
        if (((HashMap) this.d) == null) {
            this.d = new HashMap();
        }
        Utilities.e.b(new m3f(this, (byte) 1));
    }

    public final void e() {
        byte b = 0;
        an.r(new m3f(this, b));
        if (this.c) {
            return;
        }
        m3f m3fVar = new m3f(this, b);
        boolean z = z31.a;
        an.i3(m3fVar, 1000L);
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
