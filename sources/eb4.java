// default package

import android.content.Context;
import android.util.Log;
import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class eb4 {
    public static eb4 e;
    public boolean a = false;
    public boolean b = true;
    public boolean c = false;
    public Object d;

    public eb4(Context context) {
        this.d = context;
    }

    public static eb4 c() {
        eb4 eb4Var = e;
        if (eb4Var != null) {
            return eb4Var;
        }
        eb4 eb4Var2 = new eb4();
        e = eb4Var2;
        return eb4Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final fb4 a() {
        boolean z;
        zde zdeVar = new zde();
        boolean z2 = this.c;
        zdeVar.a = z2 ? 1 : 0;
        boolean z3 = this.a;
        zdeVar.b = z3 ? 1 : 0;
        boolean z4 = false;
        zdeVar.c = 0;
        zdeVar.d = false;
        zdeVar.e = this.b;
        zdeVar.f = -1.0f;
        if (z2 == 2 || z3 != 2) {
            z = true;
        } else {
            Log.e("FaceDetector", "Contour is not supported for non-SELFIE mode.");
            z = false;
        }
        if (zdeVar.b == 2 && zdeVar.c == 1) {
            Log.e("FaceDetector", "Classification is not supported with contour.");
        } else {
            z4 = z;
        }
        if (z4) {
            return new fb4(new tqd((Context) this.d, zdeVar));
        }
        ei6.j("Invalid build options");
        return null;
    }

    public final q8d b(String str) {
        d();
        q8d q8dVar = (q8d) ((HashMap) this.d).get(str);
        if (q8dVar == null) {
            return null;
        }
        q8dVar.a = Math.max(q8dVar.a, System.currentTimeMillis());
        e();
        return q8dVar;
    }

    public final void d() {
        if (this.a || this.b) {
            return;
        }
        this.b = true;
        if (((HashMap) this.d) == null) {
            this.d = new HashMap();
        }
        Utilities.e.b(new n8d(this, (byte) 1));
    }

    public final void e() {
        byte b = 0;
        bm.r(new n8d(this, b));
        if (this.c) {
            return;
        }
        n8d n8dVar = new n8d(this, b);
        boolean z = o21.a;
        bm.g3(n8dVar, 1000L);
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
