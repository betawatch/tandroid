// default package

import android.content.Context;
import android.util.Log;
import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class ba4 {
    public static ba4 e;
    public boolean a = false;
    public boolean b = true;
    public boolean c = false;
    public Object d;

    public ba4(Context context) {
        this.d = context;
    }

    public static ba4 c() {
        ba4 ba4Var = e;
        if (ba4Var != null) {
            return ba4Var;
        }
        ba4 ba4Var2 = new ba4();
        e = ba4Var2;
        return ba4Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ca4 a() {
        boolean z;
        ech echVar = new ech();
        boolean z2 = this.c;
        echVar.a = z2 ? 1 : 0;
        boolean z3 = this.a;
        echVar.b = z3 ? 1 : 0;
        boolean z4 = false;
        echVar.c = 0;
        echVar.d = false;
        echVar.e = this.b;
        echVar.f = -1.0f;
        if (z2 == 2 || z3 != 2) {
            z = true;
        } else {
            Log.e("FaceDetector", "Contour is not supported for non-SELFIE mode.");
            z = false;
        }
        if (echVar.b == 2 && echVar.c == 1) {
            Log.e("FaceDetector", "Classification is not supported with contour.");
        } else {
            z4 = z;
        }
        if (z4) {
            return new ca4(new bpg((Context) this.d, echVar));
        }
        qf6.j("Invalid build options");
        return null;
    }

    public final d7g b(String str) {
        d();
        d7g d7gVar = (d7g) ((HashMap) this.d).get(str);
        if (d7gVar == null) {
            return null;
        }
        d7gVar.a = Math.max(d7gVar.a, System.currentTimeMillis());
        e();
        return d7gVar;
    }

    public final void d() {
        if (this.a || this.b) {
            return;
        }
        this.b = true;
        if (((HashMap) this.d) == null) {
            this.d = new HashMap();
        }
        Utilities.e.b(new a7g(this, (byte) 1));
    }

    public final void e() {
        byte b = 0;
        pm.r(new a7g(this, b));
        if (this.c) {
            return;
        }
        a7g a7gVar = new a7g(this, b);
        boolean z = n21.a;
        pm.i3(a7gVar, 1000L);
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
