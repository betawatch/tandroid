// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kad implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f71 b;
    public final /* synthetic */ jz0 c;
    public final /* synthetic */ f6c d;

    public /* synthetic */ kad(f71 f71Var, jz0 jz0Var, f6c f6cVar, byte b) {
        this.a = b;
        this.b = f71Var;
        this.c = jz0Var;
        this.d = f6cVar;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        f6c f6cVar = this.d;
        jz0 jz0Var = this.c;
        f71 f71Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                f71Var.setLoading(false);
                if (!TextUtils.isEmpty(str)) {
                    new d51(jz0Var.H, f6cVar).f0(str, false);
                    break;
                } else {
                    jz0Var.dismiss();
                    break;
                }
            default:
                f71Var.setLoading(false);
                if (str == null) {
                    jz0Var.dismiss();
                    break;
                } else {
                    new d51(jz0Var.H, f6cVar).f0(str, false);
                    break;
                }
        }
    }
}
