// default package

import android.content.Context;
import android.util.Log;
import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class q94 {
    public static q94 e;
    public boolean a = false;
    public boolean b = true;
    public boolean c = false;
    public Object d;

    public q94(Context context) {
        this.d = context;
    }

    public static q94 c() {
        q94 q94Var = e;
        if (q94Var != null) {
            return q94Var;
        }
        q94 q94Var2 = new q94();
        e = q94Var2;
        return q94Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final r94 a() {
        boolean z;
        b9e b9eVar = new b9e();
        boolean z2 = this.c;
        b9eVar.a = z2 ? 1 : 0;
        boolean z3 = this.a;
        b9eVar.b = z3 ? 1 : 0;
        boolean z4 = false;
        b9eVar.c = 0;
        b9eVar.d = false;
        b9eVar.e = this.b;
        b9eVar.f = -1.0f;
        if (z2 == 2 || z3 != 2) {
            z = true;
        } else {
            Log.e("FaceDetector", "Contour is not supported for non-SELFIE mode.");
            z = false;
        }
        if (b9eVar.b == 2 && b9eVar.c == 1) {
            Log.e("FaceDetector", "Classification is not supported with contour.");
        } else {
            z4 = z;
        }
        if (z4) {
            return new r94(new uld((Context) this.d, b9eVar));
        }
        ue6.j("Invalid build options");
        return null;
    }

    public final o3d b(String str) {
        d();
        o3d o3dVar = (o3d) ((HashMap) this.d).get(str);
        if (o3dVar == null) {
            return null;
        }
        o3dVar.a = Math.max(o3dVar.a, System.currentTimeMillis());
        e();
        return o3dVar;
    }

    public final void d() {
        if (this.a || this.b) {
            return;
        }
        this.b = true;
        if (((HashMap) this.d) == null) {
            this.d = new HashMap();
        }
        Utilities.e.c(new l3d(this, (byte) 1));
    }

    public final void e() {
        byte b = 0;
        gl.r(new l3d(this, b));
        if (this.c) {
            return;
        }
        l3d l3dVar = new l3d(this, b);
        boolean z = r11.a;
        gl.e3(l3dVar, 1000L);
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
