// default package

import android.content.Context;
import android.util.Log;
import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class j84 {
    public static j84 e;
    public boolean a = false;
    public boolean b = true;
    public boolean c = false;
    public Object d;

    public j84(Context context) {
        this.d = context;
    }

    public static j84 c() {
        j84 j84Var = e;
        if (j84Var != null) {
            return j84Var;
        }
        j84 j84Var2 = new j84();
        e = j84Var2;
        return j84Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final k84 a() {
        boolean z;
        xbh xbhVar = new xbh();
        boolean z2 = this.c;
        xbhVar.a = z2 ? 1 : 0;
        boolean z3 = this.a;
        xbhVar.b = z3 ? 1 : 0;
        boolean z4 = false;
        xbhVar.c = 0;
        xbhVar.d = false;
        xbhVar.e = this.b;
        xbhVar.f = -1.0f;
        if (z2 == 2 || z3 != 2) {
            z = true;
        } else {
            Log.e("FaceDetector", "Contour is not supported for non-SELFIE mode.");
            z = false;
        }
        if (xbhVar.b == 2 && xbhVar.c == 1) {
            Log.e("FaceDetector", "Classification is not supported with contour.");
        } else {
            z4 = z;
        }
        if (z4) {
            return new k84(new wog((Context) this.d, xbhVar));
        }
        ld6.l("Invalid build options");
        return null;
    }

    public final y6g b(String str) {
        d();
        y6g y6gVar = (y6g) ((HashMap) this.d).get(str);
        if (y6gVar == null) {
            return null;
        }
        y6gVar.a = Math.max(y6gVar.a, System.currentTimeMillis());
        e();
        return y6gVar;
    }

    public final void d() {
        if (this.a || this.b) {
            return;
        }
        this.b = true;
        if (((HashMap) this.d) == null) {
            this.d = new HashMap();
        }
        Utilities.e.b(new v6g(this, (byte) 1));
    }

    public final void e() {
        byte b = 0;
        pm.r(new v6g(this, b));
        if (this.c) {
            return;
        }
        v6g v6gVar = new v6g(this, b);
        boolean z = i21.a;
        pm.i3(v6gVar, 1000L);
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
