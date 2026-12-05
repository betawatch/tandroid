// default package

import android.content.Context;
import android.util.Log;
import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class ja4 {
    public static ja4 e;
    public boolean a = false;
    public boolean b = true;
    public boolean c = false;
    public Object d;

    public ja4(Context context) {
        this.d = context;
    }

    public static ja4 c() {
        ja4 ja4Var = e;
        if (ja4Var != null) {
            return ja4Var;
        }
        ja4 ja4Var2 = new ja4();
        e = ja4Var2;
        return ja4Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ka4 a() {
        boolean z;
        qbe qbeVar = new qbe();
        boolean z2 = this.c;
        qbeVar.a = z2 ? 1 : 0;
        boolean z3 = this.a;
        qbeVar.b = z3 ? 1 : 0;
        boolean z4 = false;
        qbeVar.c = 0;
        qbeVar.d = false;
        qbeVar.e = this.b;
        qbeVar.f = -1.0f;
        if (z2 == 2 || z3 != 2) {
            z = true;
        } else {
            Log.e("FaceDetector", "Contour is not supported for non-SELFIE mode.");
            z = false;
        }
        if (qbeVar.b == 2 && qbeVar.c == 1) {
            Log.e("FaceDetector", "Classification is not supported with contour.");
        } else {
            z4 = z;
        }
        if (z4) {
            return new ka4(new kod((Context) this.d, qbeVar));
        }
        zf6.i("Invalid build options");
        return null;
    }

    public final d6d b(String str) {
        d();
        d6d d6dVar = (d6d) ((HashMap) this.d).get(str);
        if (d6dVar == null) {
            return null;
        }
        d6dVar.a = Math.max(d6dVar.a, System.currentTimeMillis());
        e();
        return d6dVar;
    }

    public final void d() {
        if (this.a || this.b) {
            return;
        }
        this.b = true;
        if (((HashMap) this.d) == null) {
            this.d = new HashMap();
        }
        Utilities.e.b(new a6d(this, (byte) 1));
    }

    public final void e() {
        byte b = 0;
        pl.r(new a6d(this, b));
        if (this.c) {
            return;
        }
        a6d a6dVar = new a6d(this, b);
        boolean z = e21.a;
        pl.f3(a6dVar, 1000L);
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
