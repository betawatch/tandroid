// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class n19 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v19 b;
    public final /* synthetic */ String c;

    public /* synthetic */ n19(v19 v19Var, String str, byte b) {
        this.a = b;
        this.b = v19Var;
        this.c = str;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        v19 v19Var = this.b;
        h09 h09Var = (h09) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(v19Var.d, str)) {
                    boolean z = v19Var.x0 == null;
                    v19Var.x0 = h09Var;
                    if (!v19Var.z0) {
                        if (!z) {
                            v19Var.i1(h09Var);
                            break;
                        } else {
                            v19Var.w0.a(h09Var);
                            v19Var.invalidate();
                            break;
                        }
                    }
                }
                break;
            default:
                if (TextUtils.equals(v19Var.e, str)) {
                    v19Var.y0 = h09Var;
                    if (v19Var.z0 && v19Var.A0 && v19Var.E0) {
                        v19Var.E0 = false;
                        v19Var.D0 = System.currentTimeMillis() + 60000;
                        v19Var.K2 = -1;
                    }
                    if (v19Var.z0) {
                        v19Var.i1(h09Var);
                        break;
                    }
                }
                break;
        }
    }
}
