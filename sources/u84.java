// default package

import android.content.Context;
import android.util.Log;
import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class u84 {
    public static u84 e;
    public boolean a = false;
    public boolean b = true;
    public boolean c = false;
    public Object d;

    public u84(Context context) {
        this.d = context;
    }

    public static u84 c() {
        u84 u84Var = e;
        if (u84Var != null) {
            return u84Var;
        }
        u84 u84Var2 = new u84();
        e = u84Var2;
        return u84Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final v84 a() {
        boolean z;
        y7e y7eVar = new y7e();
        boolean z2 = this.c;
        y7eVar.a = z2 ? 1 : 0;
        boolean z3 = this.a;
        y7eVar.b = z3 ? 1 : 0;
        boolean z4 = false;
        y7eVar.c = 0;
        y7eVar.d = false;
        y7eVar.e = this.b;
        y7eVar.f = -1.0f;
        if (z2 == 2 || z3 != 2) {
            z = true;
        } else {
            Log.e("FaceDetector", "Contour is not supported for non-SELFIE mode.");
            z = false;
        }
        if (y7eVar.b == 2 && y7eVar.c == 1) {
            Log.e("FaceDetector", "Classification is not supported with contour.");
        } else {
            z4 = z;
        }
        if (z4) {
            return new v84(new rkd((Context) this.d, y7eVar));
        }
        wd6.i("Invalid build options");
        return null;
    }

    public final l2d b(String str) {
        d();
        l2d l2dVar = (l2d) ((HashMap) this.d).get(str);
        if (l2dVar == null) {
            return null;
        }
        l2dVar.a = Math.max(l2dVar.a, System.currentTimeMillis());
        e();
        return l2dVar;
    }

    public final void d() {
        if (this.a || this.b) {
            return;
        }
        this.b = true;
        if (((HashMap) this.d) == null) {
            this.d = new HashMap();
        }
        Utilities.e.c(new i2d(this, (byte) 1));
    }

    public final void e() {
        byte b = 0;
        hl.r(new i2d(this, b));
        if (this.c) {
            return;
        }
        i2d i2dVar = new i2d(this, b);
        boolean z = g11.a;
        hl.e3(i2dVar, 1000L);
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
