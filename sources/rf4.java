// default package

import android.content.Context;
import android.util.Log;
import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class rf4 {
    public static rf4 e;
    public boolean a = false;
    public boolean b = true;
    public boolean c = false;
    public Object d;

    public rf4(Context context) {
        this.d = context;
    }

    public static rf4 c() {
        rf4 rf4Var = e;
        if (rf4Var != null) {
            return rf4Var;
        }
        rf4 rf4Var2 = new rf4();
        e = rf4Var2;
        return rf4Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final sf4 a() {
        boolean z;
        oag oagVar = new oag();
        boolean z2 = this.c;
        oagVar.a = z2 ? 1 : 0;
        boolean z3 = this.a;
        oagVar.b = z3 ? 1 : 0;
        boolean z4 = false;
        oagVar.c = 0;
        oagVar.d = false;
        oagVar.e = this.b;
        oagVar.f = -1.0f;
        if (z2 == 2 || z3 != 2) {
            z = true;
        } else {
            Log.e("FaceDetector", "Contour is not supported for non-SELFIE mode.");
            z = false;
        }
        if (oagVar.b == 2 && oagVar.c == 1) {
            Log.e("FaceDetector", "Classification is not supported with contour.");
        } else {
            z4 = z;
        }
        if (z4) {
            return new sf4(new knf((Context) this.d, oagVar));
        }
        po6.j("Invalid build options");
        return null;
    }

    public final e5f b(String str) {
        d();
        e5f e5fVar = (e5f) ((HashMap) this.d).get(str);
        if (e5fVar == null) {
            return null;
        }
        e5fVar.a = Math.max(e5fVar.a, System.currentTimeMillis());
        e();
        return e5fVar;
    }

    public final void d() {
        if (this.a || this.b) {
            return;
        }
        this.b = true;
        if (((HashMap) this.d) == null) {
            this.d = new HashMap();
        }
        Utilities.e.b(new b5f(this, (byte) 1));
    }

    public final void e() {
        byte b = 0;
        an.r(new b5f(this, b));
        if (this.c) {
            return;
        }
        b5f b5fVar = new b5f(this, b);
        boolean z = a41.a;
        an.i3(b5fVar, 1000L);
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
