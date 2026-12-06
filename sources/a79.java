// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class a79 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i79 b;
    public final /* synthetic */ String c;

    public /* synthetic */ a79(i79 i79Var, String str, byte b) {
        this.a = b;
        this.b = i79Var;
        this.c = str;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        i79 i79Var = this.b;
        t59 t59Var = (t59) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(i79Var.d, str)) {
                    boolean z = i79Var.u0 == null;
                    i79Var.u0 = t59Var;
                    if (!i79Var.w0) {
                        if (!z) {
                            i79Var.i1(t59Var);
                            break;
                        } else {
                            i79Var.t0.a(t59Var);
                            i79Var.invalidate();
                            break;
                        }
                    }
                }
                break;
            default:
                if (TextUtils.equals(i79Var.e, str)) {
                    i79Var.v0 = t59Var;
                    if (i79Var.w0 && i79Var.x0 && i79Var.B0) {
                        i79Var.B0 = false;
                        i79Var.A0 = System.currentTimeMillis() + 60000;
                        i79Var.C2 = -1;
                    }
                    if (i79Var.w0) {
                        i79Var.i1(t59Var);
                        break;
                    }
                }
                break;
        }
    }
}
