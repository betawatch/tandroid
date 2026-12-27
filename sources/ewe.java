// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ewe implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z71 b;
    public final /* synthetic */ d01 c;
    public final /* synthetic */ krd d;

    public /* synthetic */ ewe(z71 z71Var, d01 d01Var, krd krdVar, byte b) {
        this.a = b;
        this.b = z71Var;
        this.c = d01Var;
        this.d = krdVar;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        krd krdVar = this.d;
        d01 d01Var = this.c;
        z71 z71Var = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                z71Var.setLoading(false);
                if (!TextUtils.isEmpty(str)) {
                    new x51(d01Var.H, krdVar).f0(str, false);
                    break;
                } else {
                    d01Var.dismiss();
                    break;
                }
            default:
                z71Var.setLoading(false);
                if (str == null) {
                    d01Var.dismiss();
                    break;
                } else {
                    new x51(d01Var.H, krdVar).f0(str, false);
                    break;
                }
        }
    }
}
