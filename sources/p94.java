// default package

import android.content.Context;
import android.util.Log;
import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class p94 {
    public static p94 e;
    public boolean a = false;
    public boolean b = true;
    public boolean c = false;
    public Object d;

    public p94(Context context) {
        this.d = context;
    }

    public static p94 c() {
        p94 p94Var = e;
        if (p94Var != null) {
            return p94Var;
        }
        p94 p94Var2 = new p94();
        e = p94Var2;
        return p94Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final q94 a() {
        boolean z;
        c9e c9eVar = new c9e();
        boolean z2 = this.c;
        c9eVar.a = z2 ? 1 : 0;
        boolean z3 = this.a;
        c9eVar.b = z3 ? 1 : 0;
        boolean z4 = false;
        c9eVar.c = 0;
        c9eVar.d = false;
        c9eVar.e = this.b;
        c9eVar.f = -1.0f;
        if (z2 == 2 || z3 != 2) {
            z = true;
        } else {
            Log.e("FaceDetector", "Contour is not supported for non-SELFIE mode.");
            z = false;
        }
        if (c9eVar.b == 2 && c9eVar.c == 1) {
            Log.e("FaceDetector", "Classification is not supported with contour.");
        } else {
            z4 = z;
        }
        if (z4) {
            return new q94(new vld((Context) this.d, c9eVar));
        }
        te6.i("Invalid build options");
        return null;
    }

    public final p3d b(String str) {
        d();
        p3d p3dVar = (p3d) ((HashMap) this.d).get(str);
        if (p3dVar == null) {
            return null;
        }
        p3dVar.a = Math.max(p3dVar.a, System.currentTimeMillis());
        e();
        return p3dVar;
    }

    public final void d() {
        if (this.a || this.b) {
            return;
        }
        this.b = true;
        if (((HashMap) this.d) == null) {
            this.d = new HashMap();
        }
        Utilities.e.c(new m3d(this, (byte) 1));
    }

    public final void e() {
        byte b = 0;
        gl.r(new m3d(this, b));
        if (this.c) {
            return;
        }
        m3d m3dVar = new m3d(this, b);
        boolean z = r11.a;
        gl.e3(m3dVar, 1000L);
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
