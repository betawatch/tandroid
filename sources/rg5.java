// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rg5 implements kyc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ f81 b;
    public final /* synthetic */ f81 c;
    public final /* synthetic */ xy7 d;
    public final /* synthetic */ h8c e;
    public final /* synthetic */ bh5 f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ rg5(f81 f81Var, f81 f81Var2, fh5 fh5Var, bh5 bh5Var, xy7 xy7Var, h8c h8cVar, qn4 qn4Var) {
        this.b = f81Var;
        this.c = f81Var2;
        this.g = fh5Var;
        this.f = bh5Var;
        this.d = xy7Var;
        this.e = h8cVar;
        this.h = qn4Var;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = false;
        Object obj2 = this.h;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                fh5 fh5Var = (fh5) obj3;
                qn4 qn4Var = (qn4) obj2;
                Boolean bool = (Boolean) obj;
                f81 f81Var = this.b;
                f81Var.setEnabled(false);
                f81 f81Var2 = this.c;
                f81Var2.setEnabled(false);
                (bool.booleanValue() ? f81Var2 : f81Var).setLoading(true);
                boolean booleanValue = bool.booleanValue();
                xy7 xy7Var = this.d;
                h8c h8cVar = this.e;
                bh5 bh5Var = this.f;
                fh5Var.e(bh5Var, booleanValue, new tg5(f81Var, f81Var2, xy7Var, h8cVar, qn4Var, bh5Var));
                break;
            default:
                boolean[] zArr = (boolean[]) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                String str = (String) obj;
                f81 f81Var3 = this.b;
                f81Var3.setLoading(false);
                f81 f81Var4 = this.c;
                f81Var4.setLoading(false);
                xy7 xy7Var2 = this.d;
                if (str != null) {
                    if (!zArr[0]) {
                        d61.d0(str, xy7Var2.H, this.e);
                        bh5 bh5Var2 = this.f;
                        f81Var3.setEnabled(!bh5Var2.n && zArr2[0]);
                        if (!bh5Var2.n && !bh5Var2.o) {
                            z = true;
                        }
                        f81Var4.setEnabled(z);
                        break;
                    } else {
                        d61.c0(str);
                        break;
                    }
                } else {
                    xy7Var2.dismiss();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ rg5(f81 f81Var, f81 f81Var2, xy7 xy7Var, boolean[] zArr, h8c h8cVar, bh5 bh5Var, boolean[] zArr2) {
        this.b = f81Var;
        this.c = f81Var2;
        this.d = xy7Var;
        this.g = zArr;
        this.e = h8cVar;
        this.f = bh5Var;
        this.h = zArr2;
    }
}
