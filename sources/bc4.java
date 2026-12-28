// default package

import android.content.Context;
import android.util.Log;
import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class bc4 {
    public static bc4 e;
    public boolean a = false;
    public boolean b = true;
    public boolean c = false;
    public Object d;

    public bc4(Context context) {
        this.d = context;
    }

    public static bc4 c() {
        bc4 bc4Var = e;
        if (bc4Var != null) {
            return bc4Var;
        }
        bc4 bc4Var2 = new bc4();
        e = bc4Var2;
        return bc4Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final cc4 a() {
        boolean z;
        w0h w0hVar = new w0h();
        boolean z2 = this.c;
        w0hVar.a = z2 ? 1 : 0;
        boolean z3 = this.a;
        w0hVar.b = z3 ? 1 : 0;
        boolean z4 = false;
        w0hVar.c = 0;
        w0hVar.d = false;
        w0hVar.e = this.b;
        w0hVar.f = -1.0f;
        if (z2 == 2 || z3 != 2) {
            z = true;
        } else {
            Log.e("FaceDetector", "Contour is not supported for non-SELFIE mode.");
            z = false;
        }
        if (w0hVar.b == 2 && w0hVar.c == 1) {
            Log.e("FaceDetector", "Classification is not supported with contour.");
        } else {
            z4 = z;
        }
        if (z4) {
            return new cc4(new sdg((Context) this.d, w0hVar));
        }
        ji6.l("Invalid build options");
        return null;
    }

    public final ovf b(String str) {
        d();
        ovf ovfVar = (ovf) ((HashMap) this.d).get(str);
        if (ovfVar == null) {
            return null;
        }
        ovfVar.a = Math.max(ovfVar.a, System.currentTimeMillis());
        e();
        return ovfVar;
    }

    public final void d() {
        if (this.a || this.b) {
            return;
        }
        this.b = true;
        if (((HashMap) this.d) == null) {
            this.d = new HashMap();
        }
        Utilities.e.b(new lvf(this, (byte) 1));
    }

    public final void e() {
        byte b = 0;
        nm.r(new lvf(this, b));
        if (this.c) {
            return;
        }
        lvf lvfVar = new lvf(this, b);
        boolean z = y21.a;
        nm.i3(lvfVar, 1000L);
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
